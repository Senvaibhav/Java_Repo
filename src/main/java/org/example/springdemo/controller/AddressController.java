package org.example.springdemo.controller;

import lombok.RequiredArgsConstructor;
import org.example.springdemo.dto.ResponseStructure;
import org.example.springdemo.entity.Address;
import org.example.springdemo.service.AddressService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class AddressController {

    private final AddressService addressService;

    @PostMapping("/address")
    public ResponseEntity<ResponseStructure<Address>> createAddress(@RequestBody Address address) {
        Address savedAddress = addressService.createAddress(address);

        ResponseStructure<Address> structure = new ResponseStructure<>();
        structure.setStatusCode(HttpStatus.CREATED.value());
        structure.setMessage("Address Created Successfully");
        structure.setData(savedAddress);

        return new ResponseEntity<>(structure, HttpStatus.CREATED);
    }


    @PutMapping("/address/assign")
    public ResponseEntity<ResponseStructure<Address>> assignEmployeeToAddress(
            @RequestParam Integer addressId,
            @RequestParam Integer employeeId) {

        Address updatedAddress = addressService.assignEmployeeToAddress(addressId, employeeId);

        ResponseStructure<Address> structure = new ResponseStructure<>();

        if(updatedAddress != null) {
            structure.setStatusCode(HttpStatus.OK.value());
            structure.setMessage("Employee Assigned to Address Successfully");
            structure.setData(updatedAddress);
            return new ResponseEntity<>(structure, HttpStatus.OK);
        } else {
            structure.setStatusCode(HttpStatus.BAD_REQUEST.value());
            structure.setMessage("Failed: Check if Address ID and Employee ID exist");
            structure.setData(null);
            return new ResponseEntity<>(structure, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/address/{id}")
    public ResponseEntity<ResponseStructure<Address>> getAddress(@PathVariable Integer id) {
        Address address = addressService.findAddressById(id);
        ResponseStructure<Address> structure = new ResponseStructure<>();
        if(address != null){
            structure.setStatusCode(HttpStatus.OK.value());
            structure.setMessage("Address Found");
            structure.setData(address);
            return new ResponseEntity<>(structure, HttpStatus.OK);
        }
        structure.setStatusCode(HttpStatus.NOT_FOUND.value());
        structure.setMessage("Address Not Found");
        return new ResponseEntity<>(structure, HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/address/{id}")
    public ResponseEntity<ResponseStructure<String>> deleteAddress(@PathVariable Integer id) {
        String result = addressService.deleteAddress(id);
        ResponseStructure<String> structure = new ResponseStructure<>();
        structure.setStatusCode(HttpStatus.OK.value());
        structure.setMessage(result);
        structure.setData(result);
        return new ResponseEntity<>(structure, HttpStatus.OK);
    }
}