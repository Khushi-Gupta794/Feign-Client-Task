package com.example.sms2;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import org.apache.logging.log4j.util.Lazy;

import java.util.List;

@Entity
@Table(name = "student")  //parent
public class StudentEntity {
    //use column for names or else java tasks attribute name for column name by default
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Stud_id;
    private String stud_name;


    private  String email;

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public DepartmentEntity getDepartment() {
        return department;
    }

    public void setDepartment(DepartmentEntity department) {
        this.department = department;
    }

    @Transient
    private int age;



    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email=email;
    }

    public String getStud_name() {
        return stud_name;
    }

    public void setStud_name(String stud_name) {
        this.stud_name = stud_name;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public Long getPhnNum() {
        return phnNum;
    }

    public void setPhnNum(Long phnNum) {
        this.phnNum = phnNum;
    }

    public Long getStud_id() {
        return Stud_id;
    }

    public void setStud_id(Long stud_id) {
        Stud_id = stud_id;
    }

    private Long phnNum;
    private int rollNo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "depart_id")
    private DepartmentEntity department;




}

