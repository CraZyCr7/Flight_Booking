package com.abc.travels.flightbooking.model;

public class Passenger {

    private String name;
    private int age;
    private String gender;
    private String contactNumber;
    private String email;

    // GETTERS & SETTERS
    public String getName() {
        return name;
    }

    public void setName(String name) {   // <-- REQUIRED
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {        // <-- REQUIRED
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }


    @Override
    public String toString() {
        return name + " (" + age + ", " + gender + ", " + contactNumber + ", " + email + ")";
    }

}
