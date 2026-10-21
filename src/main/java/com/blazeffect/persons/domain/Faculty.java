package com.blazeffect.persons.domain;

public class Faculty {
    private Long id;
    private String name;
    private String shortName;
    private String dean;
    private String phone;

    public Faculty() {
    }

    public Faculty(String name, String shortName, String dean, String phone) {
        this.name = name;
        this.shortName = shortName;
        this.dean = dean;
        this.phone = phone;
    }

    public Faculty(Long id, String name, String shortName, String dean, String phone) {
        this.id = id;
        this.name = name;
        this.shortName = shortName;
        this.dean = dean;
        this.phone = phone;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getShortName() {
        return shortName;
    }

    public void setShortName(String shortName) {
        this.shortName = shortName;
    }

    public String getDean() {
        return dean;
    }

    public void setDean(String dean) {
        this.dean = dean;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public String toString() {
        return "Faculty {" +
                "Id = " + id +
                ", Name = " + name +
                ", ShortName = " + shortName +
                ", Dean = " + dean +
                ", Phone = " + phone +
                "}";
    }
}
