package com.backend.organization.repository;

import com.backend.organization.entity.StaffBranchAssignment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StaffBranchAssignmentRepository extends JpaRepository<StaffBranchAssignment, Long> {

    List<StaffBranchAssignment> findByEmployeeEmployeeId(Long employeeId);

    Optional<StaffBranchAssignment> findByEmployeeEmployeeIdAndPrimaryTrueAndAssignedUntilIsNull(Long employeeId);

    List<StaffBranchAssignment> findByBranchBranchIdAndAssignedUntilIsNull(Long branchId);
}