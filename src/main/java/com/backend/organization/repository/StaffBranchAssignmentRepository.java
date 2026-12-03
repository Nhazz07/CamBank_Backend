package com.backend.organization.repository;

import com.backend.organization.entity.StaffBranchAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StaffBranchAssignmentRepository extends JpaRepository<StaffBranchAssignment, Long> {

    List<StaffBranchAssignment> findByEmployeeEmployeeId(Long employeeId);

    Optional<StaffBranchAssignment> findByEmployeeEmployeeIdAndPrimaryTrueAndAssignedUntilIsNull(Long employeeId);
}