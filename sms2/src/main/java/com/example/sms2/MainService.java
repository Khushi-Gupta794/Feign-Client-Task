package com.example.sms2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MainService {
     private final StudentRepo studentRepo;

     private final DepartRepo departRepo;

   public MainService(StudentRepo studentRepo,DepartRepo departRepo){
       this.departRepo = departRepo;
       this.studentRepo= studentRepo;
   }

    //student part
    public StudentEntity createStu(StudentEntity stud){
        // stud.setStud_name(stud.getStud_name());
        // stud.setEmail(stud.getEmail());
        //stud.setPhnNum(stud.getPhnNum());  directly use save
        return studentRepo.save(stud);
    }

    public List<StudentEntity> getAllStudents(){
        return studentRepo.findAll();
    }

    public StudentEntity getStuById(Long Stud_id) {
        return studentRepo.findById(Stud_id).orElseThrow(() -> new RuntimeException("Student not found"));
    }// ide suggest singletonlist as now iam working on list not optional because orElseThrow only works with optional

    public StudentEntity updateStudent(Long id, StudentEntity newStud) {
        StudentEntity stud = (StudentEntity) getStuById(id);
        stud.setStud_name(newStud.getStud_name());
        stud.setEmail(newStud.getEmail());
        stud.setPhnNum(newStud.getPhnNum());
        return studentRepo.save(stud);
    }

    public void deleteStudent(Long id) {
        studentRepo.deleteById(id);
    }

    //department
    public DepartmentEntity createDepart(DepartmentEntity dept){
        dept.setDepart_name(dept.getDepart_name());
        return  departRepo.save(dept);
    }

    public List<DepartmentEntity> getAllDepartment(){
        return departRepo.findAll();
    }

    public DepartmentEntity getDepartById(Long depart_id){
        return departRepo.findById(depart_id).orElseThrow(() -> new RuntimeException("Student not found"));
    }

    public DepartmentEntity updateDepart(Long depart_id, DepartmentEntity newDept){
        DepartmentEntity dept= (DepartmentEntity) getDepartById(depart_id);
        dept.setDepart_name(dept.getDepart_name());
        return departRepo.save(dept);
    }

    public void deleteByDepartId(Long depart_id){
        departRepo.deleteById(depart_id);
    }






}
