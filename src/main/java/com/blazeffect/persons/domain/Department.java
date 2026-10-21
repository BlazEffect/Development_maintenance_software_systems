package com.blazeffect.persons.domain;

public class Department {
    private Long id;
    private String name;
    private String shortName;
    private String head;
    private String phone;
    private Long idFaculty;
    private Faculty faculty;

    public Department() {
    }

    public Department(String name, String shortName, String head, String phone, Faculty faculty) {
        this.name = name;
        this.shortName = shortName;
        this.head = head;
        this.phone = phone;
        this.faculty = faculty;
    }

    public Department(String name, String shortName, String head, String phone,
                      Long idFaculty, Faculty faculty) {
        this.name = name;
        this.shortName = shortName;
        this.head = head;
        this.phone = phone;
        this.idFaculty = idFaculty;
        this.faculty = faculty;
    }

    public Department(Long id, String name, String shortName, String head, String phone,
                      Long idFaculty, Faculty faculty) {
        this.id = id;
        this.name = name;
        this.shortName = shortName;
        this.head = head;
        this.phone = phone;
        this.idFaculty = idFaculty;
        this.faculty = faculty;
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

    public String getHead() {
        return head;
    }

    public void setHead(String head) {
        this.head = head;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Long getIdFaculty() {
        return idFaculty;
    }

    public void setIdFaculty(Long idFaculty) {
        this.idFaculty = idFaculty;
    }

    public Faculty getFaculty() {
        return faculty;
    }

    public void setFaculty(Faculty faculty) {
        this.faculty = faculty;
    }

    @Override
    public String toString() {
        return "Department {" +
                "Id = " + id +
                ", Name = " + name +
                ", ShortName = " + shortName +
                ", Head = " + head +
                ", Phone = " + phone +
                ", Faculty = " + (faculty != null ? faculty.getName() : null) +
                "}";
    }
}
