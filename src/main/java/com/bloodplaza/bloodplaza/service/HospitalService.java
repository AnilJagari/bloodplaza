package com.bloodplaza.bloodplaza.service;

import com.bloodplaza.bloodplaza.model.Hospital;

import java.util.Optional;

public interface HospitalService {
    Hospital saveHospital(Hospital hospital);
    Optional<Hospital> validateLogin(String username, String password);
}
