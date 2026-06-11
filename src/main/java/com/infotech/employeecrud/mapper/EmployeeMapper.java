package com.infotech.employeecrud.mapper;

import com.infotech.employeecrud.dto.EmployeeRequestDTO;
import com.infotech.employeecrud.dto.EmployeeResponseDTO;
import com.infotech.employeecrud.entity.Employee;

public class EmployeeMapper {

    public static Employee toEntity(EmployeeRequestDTO dto) {
            return Employee.builder()
                    .firstName(dto.firstName())
                    .lastName(dto.lastName())
                    .email(dto.email())
                    .department(dto.department())
                    .salary(dto.salary())
                    .build();
        }

        public static EmployeeResponseDTO toResponse(Employee entity) {
            return new EmployeeResponseDTO(
                    entity.getId(),
                    entity.getFirstName(),
                    entity.getLastName(),
                    entity.getEmail(),
                    entity.getDepartment(),
                    entity.getSalary()
            );
        }
    }


