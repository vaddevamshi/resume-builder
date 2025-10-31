package com.resume.builder;

public class ResumeData {
    private String name;
    private String email;
    private String phone;
    private String education;
    private String experience;
    private String skills;

    // ✅ No-argument constructor
    public ResumeData() {
    }

    // ✅ Parameterized constructor (optional)
    public ResumeData(String name, String email, String phone, String education, String experience, String skills) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.education = education;
        this.experience = experience;
        this.skills = skills;
    }

    // ✅ Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEducation() { return education; }
    public void setEducation(String education) { this.education = education; }

    public String getExperience() { return experience; }
    public void setExperience(String experience) { this.experience = experience; }

    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }
}
