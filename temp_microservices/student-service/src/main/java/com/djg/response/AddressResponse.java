package com.djg.response;

public class AddressResponse {

    private Long addressId;
    private String city;
    private String street;

    public AddressResponse() {}

    public AddressResponse(Long addressId, String street, String city) {
        this.addressId = addressId;
        this.street = street;
        this.city = city;
    }

    // Getters y Setters
    public Long getAddressId() { return addressId; }
    public void setAddressId(Long addressId) { this.addressId = addressId; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getStreet() { return street; }
    public void setStreet(String street) { this.street = street; }
}