package com.bloodplaza.bloodplaza.service;

import com.bloodplaza.bloodplaza.model.Hospital;
import com.bloodplaza.bloodplaza.repository.HospitalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class HospitalServiceImpl implements HospitalService {

    @Autowired
    private HospitalRepository hospitalRepository;

    @Override
    public Hospital saveHospital(Hospital hospital) {
        return hospitalRepository.save(hospital);
    }

    @Override
    public Optional<Hospital> validateLogin(String username, String password) {
        Optional<Hospital> hospitalOpt = hospitalRepository.findByUsername(username);
        if (hospitalOpt.isPresent() && hospitalOpt.get().getPassword().equals(password)) {
            return hospitalOpt;
        }
        return Optional.empty();
    }
}
