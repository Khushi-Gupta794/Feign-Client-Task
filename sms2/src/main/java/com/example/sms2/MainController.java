package com.example.sms2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class MainController {

    private final MainService mainService;
    public MainController(MainService mainService){
        this.mainService=mainService;
    }

   //student and department part
    @PostMapping("/students")
    public StudentEntity createStudent(@RequestBody StudentEntity student) {
        return mainService.createStu(student);
    }

    @GetMapping("/students")
    public List<StudentEntity> getAllStudents() {
        return mainService.getAllStudents();
    }

    @GetMapping("/students/{id}")
    public StudentEntity getStudent(@PathVariable Long id) {
        return  mainService.getStuById(id);
    }

    @PutMapping("/students/{id}")
    public StudentEntity updateStudent(@PathVariable Long id,
                                 @RequestBody StudentEntity student) {
        return mainService.updateStudent(id, student);
    }

    @DeleteMapping("/students/{id}")
    public void deleteStudent(@PathVariable Long id) {
        mainService.deleteStudent(id);
    }


    //department part
    @PostMapping("/departments")
    public DepartmentEntity createDepartment(@RequestBody DepartmentEntity dept) {
        return mainService.createDepart(dept);
    }

    @GetMapping("/departments")
    public List<DepartmentEntity> getAllDepartments() {
        return mainService.getAllDepartment();
    }

    @GetMapping("/departments/{depart_id}")
    public DepartmentEntity getDepartment(@PathVariable Long depart_id) {
        return  mainService.getDepartById(depart_id);
    }

    @PutMapping("/departments/{id}")
    public DepartmentEntity updateDepartment(@PathVariable Long id,
                                       @RequestBody DepartmentEntity dept) {
        return mainService.updateDepart(id, dept);
    }

    @DeleteMapping("/departments/{id}")
    public void deleteDepartment(@PathVariable Long id) {
        mainService.deleteByDepartId(id);
    }


}
