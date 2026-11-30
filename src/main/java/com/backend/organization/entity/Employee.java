package com.backend.organization.entity;

import com.backend.common.entity.AuditableEntity;
import com.backend.iam.entity.User;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.Objects;

@Entity
@Table(name = "employees")
@Getter
@Setter
@Builder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class Employee extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long employeeId;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(name = "first_name", length = 100, nullable = false)
    private String firstName;

    @Column(name = "last_name", length = 100, nullable = false)
    private String lastName;

    @Column(name = "job_title", length = 100, nullable = false)
    private String jobTitle;

    @Column(name = "employee_number", length = 100, nullable = false)
    private String employeeNumber;

    @Column(name = "phone_number", length = 100)
    private String phoneNumber;

    @Builder.Default
    @Column(name = "employment_status", length = 20, nullable = false)
    private String employmentStatus = "ACTIVE";

    @Column(name = "hired_at", nullable = false)
    private Instant hiredAt;

    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(!(o instanceof Employee that)) return false;
        return employeeId != null && Objects.equals(employeeId, that.employeeId);
    }

    @Override
    public int hashCode(){
        return getClass().hashCode();
    }
}
