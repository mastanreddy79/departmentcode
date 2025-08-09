package com.example.service;

import com.example.repository.DepartmentRepository;
import com.example.model.Department;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService
{

    @Autowired
    private DepartmentRepository departmentRepository;


    public List<Department> departmentList()
    {
          return departmentRepository.findAll();
    }

    public Department findByDepartmentId(Long deptId)
    {
        return departmentRepository.findById(deptId).get();

    }

    public Department saveDepartmentDetails(Department department)
    {

        return departmentRepository.save(department);

    }

    public Department updateDepartmentDetails(Department updateDepartment, Long id)
    {
        Department dept = departmentRepository.findById(id).get();
        dept.setDeptName(updateDepartment.getDeptName());
        dept.setDeptBranch(updateDepartment.getDeptBranch());
        return departmentRepository.save(dept);
    }

    public void deleteDepartment(Long Id)
    {

        Department dept = departmentRepository.findById(Id).get();
        departmentRepository.delete(dept);
        //departmentRepository.deleteById(Id);
    }
}
