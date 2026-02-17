package com.example.database.model;

public class Student {

    int id;
    String name;
    String majorSubject;

    public Student(){}

    public Student(int id, String name, String majorSubject) {
        this.id = id;
        this.name = name;
        this.majorSubject = majorSubject;
    }

    public int getId()
    {
        return id;
    }

    public void setId(int id) {

        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {

        this.name = name;
    }

    public String getMajorSubject() {
        return majorSubject;
    }

    public void setMajorSubject(String majorSubject) {

        this.majorSubject = majorSubject;
    }
}
