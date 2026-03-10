package org.example.springdemo.service;

import org.example.springdemo.entity.Passport;

public interface PassportService {
    Passport addPassport(Passport passport);
    Passport getPassportById(int id);
}
