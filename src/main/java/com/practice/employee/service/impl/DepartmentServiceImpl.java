package com.practice.employee.service.impl;

import com.practice.employee.dto.DepartmentDTO;
import com.practice.employee.entity.Department;
import com.practice.employee.exception.DepartmentAlreadyExistsException;
import com.practice.employee.exception.DepartmentNotFoundException;
import com.practice.employee.repository.DepartmentRepository;
import com.practice.employee.service.DepartmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import static com.practice.employee.utils.DepartmentMapper.MAPPER;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentServiceImpl(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    @Override
    public DepartmentDTO addDepartment(DepartmentDTO departmentDTO) {
        Optional<Department> existingDepartment = departmentRepository.findByDepartmentName(departmentDTO.departmentName());

        if(existingDepartment.isPresent()){
            throw new DepartmentAlreadyExistsException("Department Already Exists");
        }
        Department savedDepartment = departmentRepository.save(MAPPER.departmentDTOToDepartment(departmentDTO));
        return MAPPER.departmentToDepartmentDTO(savedDepartment);
    }

    public DepartmentDTO getDepartment(String departmentName) {
        Department department = departmentRepository.findByDepartmentName(departmentName)
                .orElseThrow(() -> new DepartmentNotFoundException("Department Not Found"));
        return MAPPER.departmentToDepartmentDTO(department);
    }

    @Override
    public List<DepartmentDTO> getAllDepartments() {
        List<Department> departmentList = departmentRepository.findAll();
        return departmentList.stream().map(MAPPER::departmentToDepartmentDTO).toList();
    }

    @Override
    public DepartmentDTO updateDepartment(DepartmentDTO departmentDTO, String departmentName) {
        Department existingDepartment = departmentRepository.findByDepartmentName(departmentName)
                .orElseThrow(() -> new DepartmentNotFoundException("Department Not Found"));

        existingDepartment.setDepartmentName(departmentDTO.departmentName());
        existingDepartment.setDepartmentDescription(departmentDTO.departmentDescription());
        Department department = departmentRepository.save(existingDepartment);
        return MAPPER.departmentToDepartmentDTO(department);
    }

    @Override
    public String deleteDepartment(String departmentName) {
        Department department = departmentRepository.findByDepartmentName(departmentName)
                .orElseThrow(() -> new DepartmentNotFoundException("Department Not Found"));
        departmentRepository.delete(department);
        return "Department Deleted Successfully";
    }
}
