package com.djg.service;

import com.djg.feignclients.ApiFeignClient;
import com.djg.response.AddressResponse;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.djg.entity.Student;
import com.djg.repository.StudentRepository;
import com.djg.request.CreateStudentRequest;
import com.djg.response.StudentResponse;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class StudentService {

	@Autowired
	StudentRepository studentRepository;

    @Autowired
    WebClient webClient;

	@Autowired
	CommonService commonService;

	Logger logger = org.slf4j.LoggerFactory.getLogger(StudentService.class);

	public StudentResponse createStudent(CreateStudentRequest createStudentRequest) {

		Student student = new Student();
		student.setFirstName(createStudentRequest.getFirstName());
		student.setLastName(createStudentRequest.getLastName());
		student.setEmail(createStudentRequest.getEmail());
		student.setAddressId(createStudentRequest.getAddressId());
		
		student = studentRepository.save(student);

        StudentResponse studentResponse = new StudentResponse(student);

        studentResponse.setAddressResponse(commonService.addressResponse(student.getAddressId()));

		return studentResponse;
	}
	
	public StudentResponse getById (long id) {
        Student student = studentRepository.findById(id).get();
        StudentResponse studentResponse = new StudentResponse(student);
        studentResponse.setAddressResponse(commonService.addressResponse(student.getAddressId()));

		return studentResponse;
	}


}