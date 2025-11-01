package com.bloodplaza.bloodplaza.controller.admin;

import com.bloodplaza.bloodplaza.model.District;
import com.bloodplaza.bloodplaza.model.Mandal;
import com.bloodplaza.bloodplaza.model.State;
import com.bloodplaza.bloodplaza.repository.DistrictRepository;
import com.bloodplaza.bloodplaza.repository.MandalRepository;
import com.bloodplaza.bloodplaza.repository.StateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/api")
@CrossOrigin(origins = "*")  // Important if browser blocks fetch requests
public class LocationController {

    @Autowired
    private StateRepository stateRepository;

    @Autowired
    private DistrictRepository districtRepository;

    @Autowired
    private MandalRepository mandalRepository;

    @GetMapping("/states")
    public List<State> getStates() {
        return stateRepository.findAll();
    }

    @GetMapping("/districts/{stateId}")
    public List<District> getDistricts(@PathVariable Long stateId) {
        return districtRepository.findByStateId(stateId);
    }

    @GetMapping("/mandals/{districtId}")
    public List<Mandal> getMandals(@PathVariable Long districtId) {
        return mandalRepository.findByDistrictId(districtId);
    }
}
