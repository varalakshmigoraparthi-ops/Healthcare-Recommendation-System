package com.abc.demo.DoctorApp.Entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
@Entity
@Table(name="doctor")
public class DoctorEntity {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private int doctorId;
	    private String doctorName;
	    private int doctorAge;
	    private String doctorSpeciality;
	    private int hospitalId;
	    public DoctorEntity() {}
	    public int getDoctorId() {
	        return doctorId;
	    }
	    public void setDoctorId(int doctorId) {
	        this.doctorId = doctorId;
	    }
	    public String getDoctorName() {
	        return doctorName;
	    }
	    public void setDoctorName(String doctorName) {
	        this.doctorName = doctorName;
	    }
	    public int getDoctorAge() {
	        return doctorAge;
	    }
	    public void setDoctorAge(int doctorAge) {
	        this.doctorAge = doctorAge;
	    }
	    public String getDoctorSpeciality() {
	        return doctorSpeciality;
	    }
	    public void setDoctorSpeciality(String doctorSpeciality) {
	        this.doctorSpeciality = doctorSpeciality;
	    }
	    public int getHospitalId() {
	        return hospitalId;
	    }
	    public void setHospitalId(int hospitalId) {
	        this.hospitalId = hospitalId;
	    }
	    @Column(name = "doctor_experience")
	    private int experience;

	    private double rating;
		public int getExperience() {
			return experience;
		}
		public void setExperience(int experience) {
			this.experience = experience;
		}
		public double getRating() {
			return rating;
		}
		public void setRating(double rating) {
			this.rating = rating;
		}
	    
	}