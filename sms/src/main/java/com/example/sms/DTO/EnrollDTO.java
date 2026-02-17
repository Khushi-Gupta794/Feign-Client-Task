package com.example.sms.DTO;

public class EnrollDTO {
    private Long id;
    private Long studentId;
    private String courseName;
    private String teacherName;
    private String grade;
    public EnrollDTO(Long id, Long studentId, String courseName, String teacherName, String grade) {
        this.id = id;
        this.studentId = studentId;

        this.courseName = courseName;
        this.teacherName = teacherName;
        this.grade = grade;
    }

    // getters
    public Long getId() { return id; }
    public Long getStudentId() { return studentId; }

    public String getCourseName() { return courseName; }
    public String getTeacherName() { return teacherName; }
    public String getGrade() { return grade; }
}
