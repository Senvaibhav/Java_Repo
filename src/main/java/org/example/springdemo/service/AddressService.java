package org.example.springdemo.service;

import org.example.springdemo.entity.Address;

public interface AddressService {
    public Address findAddressById(Integer addressId);
    Address createAddress(Address address);

    Address assignEmployeeToAddress(Integer addressId, Integer employeeId);

    String deleteAddress(Integer id);
}
