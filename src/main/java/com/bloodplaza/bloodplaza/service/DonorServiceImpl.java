package com.bloodplaza.bloodplaza.service;

import com.bloodplaza.bloodplaza.model.Donor;
import com.bloodplaza.bloodplaza.repository.DonorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class DonorServiceImpl implements DonorService {

    @Autowired
    private DonorRepository donorRepository;

    @Override
    public Donor saveDonor(Donor donor) {
        return donorRepository.save(donor);
    }

    @Override
    public Optional<Donor> validateLogin(String username, String password) {
        Optional<Donor> donorOpt = donorRepository.findByUsername(username);
        if (donorOpt.isPresent() && donorOpt.get().getPassword().equals(password)) {
            return donorOpt;
        }
        return Optional.empty();
    }
}
