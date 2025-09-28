package com.djg.request;

public class CreateAddressRequest {

    private String city;
    private String street;

    // Constructor sin argumentos
    public CreateAddressRequest() {}

    // Getters y Setters
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getStreet() { return street; }
    public void setStreet(String street) { this.street = street; }
}
