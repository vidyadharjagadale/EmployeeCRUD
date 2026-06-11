package com.infotech.employeecrud.service;


import com.infotech.employeecrud.customException.ResourceNotFoundException;
import com.infotech.employeecrud.dto.EmployeeRequestDTO;
import com.infotech.employeecrud.dto.EmployeeResponseDTO;
import com.infotech.employeecrud.entity.Employee;
import com.infotech.employeecrud.mapper.EmployeeMapper;
import com.infotech.employeecrud.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final EmployeeRepository employeeRepository;

    public EmployeeResponseDTO create(EmployeeRequestDTO request) {

        if(employeeRepository.existsByEmail(request.email())){
            throw new RuntimeException("Email already exists");
        }
        Employee saved=employeeRepository.save(EmployeeMapper.toEntity(request));
        return EmployeeMapper.toResponse(saved);
    }

    public List<EmployeeResponseDTO> getAll() {

        return employeeRepository
                .findAll()
                .stream()
                .map(EmployeeMapper::toResponse)
                .toList();
    }

    public EmployeeResponseDTO getById(Long id) {
        Employee employee = employeeRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee not found with id: " + id));

        return EmployeeMapper.toResponse(employee);
    }

    public EmployeeResponseDTO update(Long id, EmployeeRequestDTO request) {
        Employee employee=employeeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee not found with id: " + id));
        employee.setFirstName(request.firstName());
        employee.setLastName(request.lastName());
        employee.setEmail(request.email());
        employee.setDepartment(request.department());
        employee.setSalary(request.salary());

        employeeRepository.save(employee);

        return EmployeeMapper.toResponse(employee);
    }

    public void delete(Long id) {
        if(employeeRepository.existsById(id)){
            throw new ResourceNotFoundException("Employee not found with id: " + id);
        }
        employeeRepository.deleteById(id);
    }


}
