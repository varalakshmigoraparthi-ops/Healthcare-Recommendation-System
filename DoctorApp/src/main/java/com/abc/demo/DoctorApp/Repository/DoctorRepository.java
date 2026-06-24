package com.abc.demo.DoctorApp.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.abc.demo.DoctorApp.Entity.DoctorEntity;

public interface DoctorRepository extends JpaRepository<DoctorEntity, Integer> {

    List<DoctorEntity> findByDoctorSpeciality(String doctorSpeciality);
}