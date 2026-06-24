package com.abc.demo.HospitalApp.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.abc.demo.HospitalApp.Entity.HospitalEntity;
import com.abc.demo.HospitalApp.Repository.HospitalRepository;

@Service
public class HospitalService {

    @Autowired
    private HospitalRepository repository;

    public HospitalEntity createHospital(HospitalEntity hospital) {
        return repository.save(hospital);
    }

    public List<HospitalEntity> getAllHospitals() {
        return repository.findAll();
    }

    public HospitalEntity getHospitalById(int id) {
        return repository.findById(id).orElse(null);
    }

    public String deleteHospital(int id) {
        repository.deleteById(id);
        return "Hospital Deleted Successfully";
    }

    public HospitalEntity updateHospital(int id, HospitalEntity hospital) {

        HospitalEntity oldHospital =
                repository.findById(id).orElse(null);

        oldHospital.setHospitalName(hospital.getHospitalName());
        oldHospital.setHospitalLocation(hospital.getHospitalLocation());

        return repository.save(oldHospital);
    }
    public List<HospitalEntity> getHospitalsByLocation(String location) {
        return repository.findByHospitalLocation(location);
    }
}