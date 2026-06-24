package com.abc.demo.DoctorApp.Controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;
import com.abc.demo.DoctorApp.Entity.DoctorEntity;
import com.abc.demo.DoctorApp.Service.DoctorService;
import com.abc.demo.DoctorApp.dto.DoctorResponseDTO;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/doctor")
public class DoctorController {

    @Autowired
    private DoctorService service;

    @PostMapping("/create")
    public DoctorEntity create(@RequestBody DoctorEntity doctor) {
        return service.saveDoctor(doctor);
    }

    @GetMapping("/all")
    public List<DoctorEntity> getAllDoctors() {
        return service.getAllDoctors();
    }

    @GetMapping("/{id}")
    public DoctorResponseDTO getDoctor(@PathVariable("id") int id) {
        return service.getDoctor(id);
    }

    @PutMapping("/{id}")
    public DoctorEntity updateDoctor(@PathVariable("id") int id,
                                     @RequestBody DoctorEntity doctor) {
        return service.updateDoctor(id, doctor);
    }

    @DeleteMapping("/{id}")
    public String deleteDoctor(@PathVariable("id") int id) {
        return service.deleteDoctor(id);
    }
    @GetMapping("/speciality/{speciality}")
    public List<DoctorResponseDTO> getDoctorsBySpeciality(
            @PathVariable("speciality") String speciality) {

        return service.getDoctorsBySpeciality(speciality);
    }
}