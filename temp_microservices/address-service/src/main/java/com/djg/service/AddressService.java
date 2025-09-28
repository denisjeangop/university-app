package com.djg.service;

import com.djg.entity.Address;
import com.djg.repository.AddressRepository;
import com.djg.request.CreateAddressRequest;
import com.djg.response.AddressResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AddressService {

    @Autowired
    AddressRepository  addressRepository;


    public AddressResponse createAddress(CreateAddressRequest createAddressRequest){
        try {
            Address address = new Address();
            address.setCity(createAddressRequest.getCity());
            address.setStreet(createAddressRequest.getStreet());

            address = addressRepository.save(address);

            return new AddressResponse(address);
        } catch (Exception e){
            throw new RuntimeException("Se ha producido un error al crear la dirección: " + e.getMessage());
        }

    }

    public AddressResponse getById(long id) {
        Address address = addressRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No se ha encontrado la dirección con ID: " + id));

        return new AddressResponse(address);
    }


}
