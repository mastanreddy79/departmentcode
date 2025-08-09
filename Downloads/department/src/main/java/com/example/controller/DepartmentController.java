package com.example.controller;

import com.example.model.Department;
import com.example.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dept")
public class DepartmentController
{

    @Autowired
    DepartmentService departmentService;

    @GetMapping("/message")
    public String getMessage(){

        return "Hello World!";
    }

    @GetMapping("/deptDetails")
    public ResponseEntity<List<Department>> getFindAll()
    {
       List<Department>  deptDetails = departmentService.departmentList();
       return ResponseEntity.ok(deptDetails);

    }

    @PostMapping("/saveDetails")
    public ResponseEntity<Department> getSaveDetails(@RequestBody Department deptDetails)
    {

        Department dept = departmentService.saveDepartmentDetails(deptDetails);
        return new ResponseEntity<>(dept,HttpStatus.CREATED);
    }

    @GetMapping("/dept/{id}")
    public ResponseEntity<Department> deptFindById(@PathVariable Long id)
    {
        Department department = departmentService.findByDepartmentId(id);
        return ResponseEntity.ok(department);

    }

    @PutMapping("/updateDetails/{id}")
    public ResponseEntity<Department> updateDepartmentDetails(@RequestBody Department updateDetails,@PathVariable Long id)
    {

        Department dept = departmentService.updateDepartmentDetails(updateDetails,id);
        return ResponseEntity.ok(dept);
    }

    @DeleteMapping("/{id}")
    public String  deleteDeptDetails(@PathVariable Long id)
    {

       departmentService.deleteDepartment(id);
       return "record deleted";
    }
}
