package org.example.springdemo.service.Impl;

import lombok.RequiredArgsConstructor;
import org.example.springdemo.entity.Passport;
import org.example.springdemo.repository.PassportRepository;
import org.example.springdemo.service.PassportService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PassportServiceImpl implements PassportService {

    private final PassportRepository passportRepository;
    @Override
    public Passport addPassport(Passport passport) {
        return passportRepository.save(passport);
    }

    @Override
    public Passport getPassportById(int id) {
        return passportRepository.findById(id).orElse(null);
    }
}
