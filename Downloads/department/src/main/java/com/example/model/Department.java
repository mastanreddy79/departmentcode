package com.example.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name="Department")
public class Department
{

    @Id
    //@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long deptId;

    public Long getDeptId() {
        return deptId;
    }

    public String getDeptName() {
        return deptName;
    }

    public String getDeptBranch() {
        return deptBranch;
    }

    private String deptName;
    private String deptBranch;

    public void setDeptBranch(String deptBranch) {
        this.deptBranch = deptBranch;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public void setDeptId(Long deptId) {
        this.deptId = deptId;
    }
}


