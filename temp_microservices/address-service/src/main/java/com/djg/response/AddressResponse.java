package com.djg.response;

import com.djg.entity.Address;

public class AddressResponse {

    private Long addressId;
    private String city;
    private String street;


    public AddressResponse() {}


    public AddressResponse(Address address) {
        if (address != null) {
            this.addressId = address.getId();
            this.city = address.getCity();
            this.street = address.getStreet();
        }
    }


    public static AddressResponse from(Address address) {
        if (address == null) return null;
        return new AddressResponse(address);
    }

    // Getters y Setters
    public Long getAddressId() { return addressId; }
    public void setAddressId(Long addressId) { this.addressId = addressId; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getStreet() { return street; }
    public void setStreet(String street) { this.street = street; }
}
