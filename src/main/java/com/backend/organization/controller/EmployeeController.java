package com.backend.organization.controller;

import com.backend.common.response.ApiResponse;
import com.backend.organization.dto.request.AssignBranchRequest;
import com.backend.organization.dto.request.CreateEmployeeRequest;
import com.backend.organization.dto.response.BranchAssignmentResponse;
import com.backend.organization.dto.response.EmployeeResponse;
import com.backend.organization.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<EmployeeResponse>> onboardEmployee(@Valid @RequestBody CreateEmployeeRequest request){
        EmployeeResponse employeeResponse = employeeService.onBoardEmployee(request);
        ApiResponse<EmployeeResponse> response = new ApiResponse<>(
                true,
                "Employee Created Successfully",
                employeeResponse
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/{employeeId}/assignments")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<BranchAssignmentResponse>> assignBranch(
            @PathVariable Long employeeId,
            @Valid @RequestBody AssignBranchRequest request
            ){
        BranchAssignmentResponse branchAssignmentResponse = employeeService.assignBranch(employeeId,request);

        ApiResponse<BranchAssignmentResponse> response = new ApiResponse<>(
                true,
                "Branch assigned to employee",
                branchAssignmentResponse
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<List<EmployeeResponse>>> getAllEmployee(){
        List<EmployeeResponse> employeeResponses = employeeService.getAllEmployee();

        ApiResponse<List<EmployeeResponse>> response = new ApiResponse<>(
                true,
                "Employee Retrieved Successfully",
                employeeResponses
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{employeeId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'TELLER')")
    public ResponseEntity<ApiResponse<EmployeeResponse>> getEmployeeById(@PathVariable Long employeeId){
        EmployeeResponse employeeResponse = employeeService.getEmployeeById(employeeId);

        ApiResponse<EmployeeResponse> response = new ApiResponse<>(
                true,
                "Employee Retrieved Successfully",
                employeeResponse
        );

        return ResponseEntity.ok(response);
    }
}
