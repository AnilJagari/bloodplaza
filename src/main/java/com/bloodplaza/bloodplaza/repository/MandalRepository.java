package com.bloodplaza.bloodplaza.repository;

import com.bloodplaza.bloodplaza.model.Mandal;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MandalRepository extends JpaRepository<Mandal, Long> {
    List<Mandal> findByDistrictId(Long districtId);
}
