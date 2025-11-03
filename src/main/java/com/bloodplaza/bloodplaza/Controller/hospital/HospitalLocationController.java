package com.bloodplaza.bloodplaza.controller.hospital;

import com.bloodplaza.bloodplaza.model.State;
import com.bloodplaza.bloodplaza.model.District;
import com.bloodplaza.bloodplaza.model.Mandal;
import com.bloodplaza.bloodplaza.repository.StateRepository;
import com.bloodplaza.bloodplaza.repository.DistrictRepository;
import com.bloodplaza.bloodplaza.repository.MandalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/hospital/api")
public class HospitalLocationController {

    @Autowired
    private StateRepository stateRepo;

    @Autowired
    private DistrictRepository districtRepo;

    @Autowired
    private MandalRepository mandalRepo;

    // ✅ Get all States
    @GetMapping("/states")
    public List<State> getStates() {
        return stateRepo.findAll();
    }

    // ✅ Get all Districts for a given State
    @GetMapping("/districts/{stateId}")
    public List<District> getDistricts(@PathVariable Long stateId) {
        return districtRepo.findByStateId(stateId);
    }

    // ✅ Get all Mandals for a given District
    @GetMapping("/mandals/{districtId}")
    public List<Mandal> getMandals(@PathVariable Long districtId) {
        return mandalRepo.findByDistrictId(districtId);
    }
}
