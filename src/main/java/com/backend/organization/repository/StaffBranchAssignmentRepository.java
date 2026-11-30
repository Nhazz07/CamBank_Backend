package com.backend.organization.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StaffBranchAssignmentRepository extends JpaRepository<com.backend.organization.entity.StaffBranchAssignment, Long> {
    List<StaffBranchAssignmentRepository> findByEmployeeEmployeeId(Long employeeId);
    Optional<StaffBranchAssignmentRepository> findByEmployeeEmployeeIdAndPrimaryTrueAndAssignedUnitIsNull(Long employeeId);
}
