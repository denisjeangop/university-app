package com.djg.service;

import com.djg.feignclients.ApiFeignClient;
import com.djg.response.AddressResponse;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CommonService {

    Logger logger = org.slf4j.LoggerFactory.getLogger(CommonService.class);

    @Autowired
    ApiFeignClient apiFeignClient;


	@CircuitBreaker(name = "addressService", fallbackMethod = "addressResponseFallback")
    public AddressResponse addressResponse (long addressId){
        return apiFeignClient.getById(addressId);
    }

	 public AddressResponse addressResponseFallback (long addressId, Throwable throwable){
        logger.error("Fallback executed for addressResponse method");
		 return new AddressResponse();
	 }

}