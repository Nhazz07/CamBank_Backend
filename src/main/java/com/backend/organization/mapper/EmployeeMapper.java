package com.backend.organization.mapper;

import com.backend.organization.dto.response.BranchAssignmentResponse;
import com.backend.organization.dto.response.EmployeeResponse;
import com.backend.organization.entity.Employee;
import com.backend.organization.entity.StaffBranchAssignment;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class EmployeeMapper {

    public BranchAssignmentResponse toAssignmentResponse(StaffBranchAssignment assignment){

        return new BranchAssignmentResponse(
                assignment.getAssignmentId(),
                assignment.getBranch().getBranchId(),
                assignment.getBranch().getBranchCode(),
                assignment.getBranch().getBranchName(),
                assignment.isPrimary(),
                assignment.getAssignedFrom(),
                assignment.getAssignedUntil()
        );
    }

    public EmployeeResponse toResponse(Employee employee, List<StaffBranchAssignment> assignments){

        List<BranchAssignmentResponse> assignmentDtos = assignments.stream()
                .map(this::toAssignmentResponse)
                .toList();

        return new EmployeeResponse(
                employee.getEmployeeId(),
                employee.getUser().getUserId(),
                employee.getUser().getEmail(),
                employee.getEmployeeNumber(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getJobTitle(),
                employee.getPhoneNumber(),
                employee.getEmploymentStatus(),
                employee.getHiredAt(),
                assignmentDtos,
                employee.getCreatedAt(),
                employee.getUpdatedAt()

        );
    }
}
