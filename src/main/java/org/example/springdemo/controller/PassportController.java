package org.example.springdemo.controller;

import lombok.RequiredArgsConstructor;
import org.example.springdemo.dto.ResponseStructure;
import org.example.springdemo.entity.Passport;
import org.example.springdemo.service.PassportService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class PassportController {

    private final PassportService passportService;

    @PostMapping("/passport")
    public ResponseEntity<ResponseStructure<Passport>> addPassport(@RequestBody Passport passport) {
        Passport savedPassport = passportService.addPassport(passport);

        ResponseStructure<Passport> structure = new ResponseStructure<>();
        structure.setStatusCode(HttpStatus.CREATED.value());
        structure.setMessage("Passport Created Successfully");
        structure.setData(savedPassport);

        return new ResponseEntity<>(structure, HttpStatus.CREATED);
    }
}