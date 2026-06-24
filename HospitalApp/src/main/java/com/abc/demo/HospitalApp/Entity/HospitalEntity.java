package com.abc.demo.HospitalApp.Entity;

import jakarta.persistence.*;

@Entity
@Table(name="hospital")
public class HospitalEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int hospitalId;

    private String hospitalName;
    private String hospitalLocation;

    public HospitalEntity() {
    }

    public HospitalEntity(int hospitalId, String hospitalName, String hospitalLocation) {
        this.hospitalId = hospitalId;
        this.hospitalName = hospitalName;
        this.hospitalLocation = hospitalLocation;
    }

    public int getHospitalId() {
        return hospitalId;
    }

    public void setHospitalId(int hospitalId) {
        this.hospitalId = hospitalId;
    }

    public String getHospitalName() {
        return hospitalName;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    public String getHospitalLocation() {
        return hospitalLocation;
    }

    public void setHospitalLocation(String hospitalLocation) {
        this.hospitalLocation = hospitalLocation;
    }
}