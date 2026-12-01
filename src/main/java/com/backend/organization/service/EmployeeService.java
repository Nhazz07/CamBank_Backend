package com.backend.organization.service;

import com.backend.organization.dto.request.AssignBranchRequest;
import com.backend.organization.dto.request.CreateEmployeeRequest;
import com.backend.organization.dto.response.BranchAssignmentResponse;
import com.backend.organization.dto.response.EmployeeResponse;

import java.util.List;

public interface EmployeeService {

    EmployeeResponse onBoardEmployee(CreateEmployeeRequest request);
    BranchAssignmentResponse assignBranch(Long employeeId, AssignBranchRequest request);
    List<EmployeeResponse> getAllEmployee();
    EmployeeResponse getEmployeeById(Long employeeId);

}
