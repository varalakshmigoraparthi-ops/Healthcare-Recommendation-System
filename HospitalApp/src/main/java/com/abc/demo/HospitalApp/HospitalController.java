package com.abc.demo.HospitalApp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.abc.demo.HospitalApp.Entity.HospitalEntity;
import com.abc.demo.HospitalApp.Service.HospitalService;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/hospital")
public class HospitalController {

    @Autowired
    private HospitalService service;

    @PostMapping("/create")
    public HospitalEntity createHospital(
            @RequestBody HospitalEntity hospital) {

        return service.createHospital(hospital);
    }

    @GetMapping("/all")
    public List<HospitalEntity> getAllHospitals() {

        return service.getAllHospitals();
    }

    @GetMapping("/{id}")
    public HospitalEntity getHospitalById(
            @PathVariable int id) {

        return service.getHospitalById(id);
    }

    @PutMapping("/{id}")
    public HospitalEntity updateHospital(
            @PathVariable int id,
            @RequestBody HospitalEntity hospital) {

        return service.updateHospital(id, hospital);
    }

    @DeleteMapping("/{id}")
    public String deleteHospital(
            @PathVariable int id) {

        return service.deleteHospital(id);
    }
    @GetMapping("/location/{location}")
    public List<HospitalEntity> getHospitalsByLocation(
            @PathVariable("location") String location) {

        return service.getHospitalsByLocation(location);
    }
}