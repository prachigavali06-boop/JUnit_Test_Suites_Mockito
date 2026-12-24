package com.example.JUnit_Test_Suites_Mockito;

public class Student {
    private String name;
    private int rollNo;
    private String departmetn;

    public Student(String name, int rollNo, String departmetn) {
        this.name = name;
        this.rollNo = rollNo;
        this.departmetn = departmetn;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getDepartmetn() {
        return departmetn;
    }

    public void setDepartmetn(String departmetn) {
        this.departmetn = departmetn;
    }
}
