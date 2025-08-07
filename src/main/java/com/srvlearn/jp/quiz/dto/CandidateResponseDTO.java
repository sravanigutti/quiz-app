package com.srvlearn.jp.quiz.dto;

public class CandidateResponseDTO {

    private String id;
    private String firstName;
    private String lastName;
    private String gender;
    private String city;
    private String phonenumber;
    private String candidatenumber;

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getCity() {
        return city;
    }
    public void setCity(String city) {
        this.city = city;
    }

    public String getPhoneNumber() {
        return phonenumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phonenumber = phoneNumber;
    }
    public String getCandidateNumber() {
        return candidatenumber;
    }
    public void setCandidateNumber(String candidateNumber) {
        this.candidatenumber = candidateNumber;
    }


}
