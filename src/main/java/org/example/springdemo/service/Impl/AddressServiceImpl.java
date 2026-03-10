package org.example.springdemo.service.Impl;

import lombok.RequiredArgsConstructor;
import org.example.springdemo.entity.Address;
import org.example.springdemo.entity.Employee;
import org.example.springdemo.repository.AddressRepository;
import org.example.springdemo.repository.EmployeeRepository;
import org.example.springdemo.service.AddressService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AddressServiceImpl implements AddressService {

    private final AddressRepository addressRepository;

    // 2. Inject Repository instead of Service to break the cycle
    private final EmployeeRepository employeeRepository;

    @Override
    public Address createAddress(Address address) {
        return addressRepository.save(address);
    }

    @Override
    public Address assignEmployeeToAddress(Integer addressId, Integer employeeId) {
        Address address = findAddressById(addressId);

        // 3. Use repository directly
        Employee employee = employeeRepository.findById(employeeId).orElse(null);

        if (address != null && employee != null) {
            address.setEmployee(employee);
            return addressRepository.save(address);
        }
        return null;
    }

    @Override
    public Address findAddressById(Integer addressId) {
        return addressRepository.findById(addressId).orElse(null);
    }

    @Override
    public String deleteAddress(Integer id) {
        Address address = addressRepository.findById(id).orElse(null);
        if (address != null) {
            if (address.getEmployee() != null) {
                address.getEmployee().getAddresses().remove(address);
            }
            addressRepository.delete(address);
            return "Address Deleted";
        }
        return "Address Not Found";
    }
}