package com.bloodplaza.bloodplaza.controller.admin;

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
@RequestMapping("/admin/api")
public class LocationController {

    @Autowired
    private StateRepository stateRepo;

    @Autowired
    private DistrictRepository districtRepo;

    @Autowired
    private MandalRepository mandalRepo;

    @GetMapping("/states")
    public List<State> getStates() {
        return stateRepo.findAll(); // ✅ from existing `state` table
    }

    @GetMapping("/districts/{stateId}")
    public List<District> getDistricts(@PathVariable Long stateId) {
        return districtRepo.findByStateId(stateId); // ✅ from existing `district` table
    }

    @GetMapping("/mandals/{districtId}")
    public List<Mandal> getMandals(@PathVariable Long districtId) {
        return mandalRepo.findByDistrictId(districtId); // ✅ from existing `mandal` table
    }
}
