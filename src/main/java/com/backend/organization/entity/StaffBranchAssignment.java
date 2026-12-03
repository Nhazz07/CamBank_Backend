package com.backend.organization.entity;

import com.backend.common.entity.CreatableEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.Objects;

@Entity
@Table(name = "staff_branch_assignments")
@Getter
@Setter
@Builder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class StaffBranchAssignment extends CreatableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "assignment_id")
    private Long assignmentId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "branch_id", nullable = false)
    private BankBranch branch;

    @Builder.Default
    @Column(name = "is_primary", nullable = false)
    private boolean primary = false;

    @Column(name = "assigned_from", nullable = false)
    private Instant assignedFrom;

    @Column(name = "assigned_until")
    private Instant assignedUntil;

    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(!(o instanceof StaffBranchAssignment that)) return false;
        return assignmentId != null && Objects.equals(assignmentId, that.assignmentId);
    }

    @Override
    public int hashCode(){
        return getClass().hashCode();
    }
}
