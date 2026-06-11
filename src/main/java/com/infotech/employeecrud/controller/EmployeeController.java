package com.infotech.employeecrud.controller;

import com.infotech.employeecrud.dto.EmployeeRequestDTO;
import com.infotech.employeecrud.dto.EmployeeResponseDTO;
import com.infotech.employeecrud.entity.Employee;
import com.infotech.employeecrud.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/employees")

public class EmployeeController {
    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<EmployeeResponseDTO> create(@Valid @RequestBody EmployeeRequestDTO request) {

        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));

    }

    @GetMapping("{id}")
    public ResponseEntity<EmployeeResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }
@PutMapping("/id")
public ResponseEntity<EmployeeResponseDTO> update(@PathVariable Long id,
                                                  @Valid @RequestBody EmployeeRequestDTO request) {

        return ResponseEntity.ok(service.update(id, request));
}

@DeleteMapping("{id}")
public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
}


}
