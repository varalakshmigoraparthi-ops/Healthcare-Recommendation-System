package com.abc.demo.DoctorApp.Service;

import java.util.List;
import java.util.ArrayList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.abc.demo.DoctorApp.Entity.DoctorEntity;
import com.abc.demo.DoctorApp.Repository.DoctorRepository;
import com.abc.demo.DoctorApp.dto.DoctorResponseDTO;
import com.abc.demo.DoctorApp.dto.HospitalDTO;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private RestTemplate restTemplate;

    public DoctorEntity saveDoctor(DoctorEntity doctor) {
        return doctorRepository.save(doctor);
    }

    public List<DoctorEntity> getAllDoctors() {
        return doctorRepository.findAll();
    }

    public DoctorEntity getDoctorById(int id) {
        return doctorRepository.findById(id).orElse(null);
    }

    public String deleteDoctor(int id) {
        doctorRepository.deleteById(id);
        return "Doctor Deleted Successfully";
    }

    public DoctorEntity updateDoctor(int id, DoctorEntity updatedDoctor) {

        DoctorEntity doctor = doctorRepository.findById(id).orElse(null);

        if (doctor != null) {
            doctor.setDoctorName(updatedDoctor.getDoctorName());
            doctor.setDoctorAge(updatedDoctor.getDoctorAge());
            doctor.setDoctorSpeciality(updatedDoctor.getDoctorSpeciality());
            doctor.setHospitalId(updatedDoctor.getHospitalId());

            return doctorRepository.save(doctor);
        }

        return null;
    }

    public DoctorResponseDTO getDoctor(int id) {

        DoctorEntity doctor =
                doctorRepository.findById(id).orElse(null);

        if (doctor == null) {
            return null;
        }

        HospitalDTO hospital =
                restTemplate.getForObject(
                        "http://localhost:8081/hospital/" + doctor.getHospitalId(),
                        HospitalDTO.class);

        DoctorResponseDTO dto = new DoctorResponseDTO();

        dto.setDoctorId(doctor.getDoctorId());
        dto.setDoctorName(doctor.getDoctorName());
        dto.setDoctorAge(doctor.getDoctorAge());
        dto.setDoctorSpeciality(doctor.getDoctorSpeciality());

        dto.setHospitalId(hospital.getHospitalId());
        dto.setHospitalName(hospital.getHospitalName());
        dto.setHospitalLocation(hospital.getHospitalLocation());

        return dto;
    }
    
    public List<DoctorResponseDTO> getDoctorsBySpeciality(String speciality) {

        List<DoctorEntity> doctors =
                doctorRepository.findByDoctorSpeciality(speciality);

        List<DoctorResponseDTO> responseList = new ArrayList<>();

        for (DoctorEntity doctor : doctors) {

            HospitalDTO hospital =
                    restTemplate.getForObject(
                            "http://localhost:8081/hospital/"
                                    + doctor.getHospitalId(),
                            HospitalDTO.class);

            DoctorResponseDTO dto = new DoctorResponseDTO();

            dto.setDoctorId(doctor.getDoctorId());
            dto.setDoctorName(doctor.getDoctorName());
            dto.setDoctorAge(doctor.getDoctorAge());
            dto.setDoctorSpeciality(doctor.getDoctorSpeciality());
            dto.setExperience(doctor.getExperience());
            dto.setRating(doctor.getRating());
            dto.setHospitalId(hospital.getHospitalId());
            dto.setHospitalName(hospital.getHospitalName());
            dto.setHospitalLocation(hospital.getHospitalLocation());

            responseList.add(dto);
        }

        return responseList;
    }
}