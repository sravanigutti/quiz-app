package com.srvlearn.jp.quiz.models;

import org.hibernate.annotations.ColumnDefault;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "candidates")
public class Candidates {
    
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private String id;
 @Column(name = "first_name")
 private String firstName;
 @Column(name = "last_name")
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
    @Column(name = "phone_number")
    public String getPhoneNumber() {
        return phonenumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phonenumber = phoneNumber;
    }
    @Column(name = "candidate_number")
    public String getCandidateNumber() {
        return candidatenumber;
    }

    public void setCandidateNumber(String candidateNumber) {
        this.candidatenumber = candidateNumber;
    }   
}