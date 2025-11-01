package com.bloodplaza.bloodplaza.service;

import com.bloodplaza.bloodplaza.model.Donor;
import java.util.Optional;

public interface DonorService {
    Donor saveDonor(Donor donor);
    Optional<Donor> validateLogin(String username, String password);
}
