package com.backend.organization.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StaffBranchAssignment extends JpaRepository<com.backend.organization.entity.StaffBranchAssignment, Long> {
    List<StaffBranchAssignment> findByEmployeeEmployeeId(Long employeeId);
    Optional<StaffBranchAssignment> findByEmployeeEmployeeIdAndPrimaryTrueAndAssignedUnitIsNull(Long employeeId);
}
