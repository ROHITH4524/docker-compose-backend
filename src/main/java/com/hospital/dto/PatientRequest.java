package com.hospital.dto;

import java.time.LocalDate;

public class PatientRequest {
    private String name;
    private Integer age;
    private String gender;
    private String disease;
    private String doctor;
    private LocalDate date;
    
    // Constructors
    public PatientRequest() {}
    
    public PatientRequest(String name, Integer age, String gender, String disease, String doctor, LocalDate date) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.disease = disease;
        this.doctor = doctor;
        this.date = date;
    }
    
    // Getters and Setters
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public Integer getAge() {
        return age;
    }
    
    public void setAge(Integer age) {
        this.age = age;
    }
    
    public String getGender() {
        return gender;
    }
    
    public void setGender(String gender) {
        this.gender = gender;
    }
    
    public String getDisease() {
        return disease;
    }
    
    public void setDisease(String disease) {
        this.disease = disease;
    }
    
    public String getDoctor() {
        return doctor;
    }
    
    public void setDoctor(String doctor) {
        this.doctor = doctor;
    }
    
    public LocalDate getDate() {
        return date;
    }
    
    public void setDate(LocalDate date) {
        this.date = date;
    }
}
