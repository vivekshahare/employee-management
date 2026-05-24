package com.practice.employee.controller;

import com.practice.employee.dto.DepartmentDTO;
import com.practice.employee.service.DepartmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @PostMapping("create")
    public ResponseEntity<DepartmentDTO> addDepartment(@RequestBody DepartmentDTO departmentDTO){
        return new ResponseEntity<>(departmentService.addDepartment(departmentDTO), HttpStatus.CREATED);
    }

    @GetMapping("{departmentName}")
    public ResponseEntity<DepartmentDTO> findDepartment(@PathVariable String departmentName){
        return new ResponseEntity<>(departmentService.getDepartment(departmentName), HttpStatus.OK);
    }

    @GetMapping()
    public ResponseEntity<List<DepartmentDTO>> getAllDepartments(){
        return new ResponseEntity<>(departmentService.getAllDepartments(), HttpStatus.OK);
    }

    @PutMapping("{departmentName}/update")
    public ResponseEntity<DepartmentDTO> updateDepartment(@RequestBody DepartmentDTO departmentDTO,
                                                          @PathVariable String departmentName){
        return ResponseEntity.ok(departmentService.updateDepartment(departmentDTO, departmentName));
    }

    @DeleteMapping("{departmentName}/delete")
    public ResponseEntity<String> deleteDepartment(@PathVariable String departmentName){
        String message = departmentService.deleteDepartment(departmentName);
        return ResponseEntity.ok(message);
    }
}
