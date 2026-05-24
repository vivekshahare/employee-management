package com.practice.employee.service;

import com.practice.employee.dto.DepartmentDTO;

import java.util.List;

public interface DepartmentService {
    DepartmentDTO addDepartment(DepartmentDTO departmentDTO);
    DepartmentDTO getDepartment(String departmentName);
    List<DepartmentDTO> getAllDepartments();
    DepartmentDTO updateDepartment(DepartmentDTO departmentDTO, String departmentName);
    String deleteDepartment(String departmentName);
}
