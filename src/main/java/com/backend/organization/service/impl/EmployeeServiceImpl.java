package com.backend.organization.service.impl;

import com.backend.common.exception.ResourceNotFoundException;
import com.backend.iam.entity.Role;
import com.backend.iam.entity.User;
import com.backend.iam.entity.UserRole;
import com.backend.iam.entity.UserRoleId;
import com.backend.iam.enums.RoleCode;
import com.backend.iam.repository.RoleRepository;
import com.backend.iam.repository.UserRepository;
import com.backend.organization.dto.request.AssignBranchRequest;
import com.backend.organization.dto.request.CreateEmployeeRequest;
import com.backend.organization.dto.response.BranchAssignmentResponse;
import com.backend.organization.dto.response.EmployeeResponse;
import com.backend.organization.entity.BankBranch;
import com.backend.organization.entity.Employee;
import com.backend.organization.entity.StaffBranchAssignment;
import com.backend.organization.mapper.EmployeeMapper;
import com.backend.organization.repository.BankBranchRepository;
import com.backend.organization.repository.EmployeeRepository;
import com.backend.organization.repository.StaffBranchAssignmentRepository;
import com.backend.organization.service.EmployeeService;
import com.sun.jdi.request.DuplicateRequestException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final StaffBranchAssignmentRepository staffBranchAssignmentRepository;
    private final BankBranchRepository bankBranchRepository;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmployeeMapper employeeMapper;

    @Override
    @Transactional
    public EmployeeResponse onBoardEmployee(CreateEmployeeRequest request) {
        if(request.roleCode() == RoleCode.ROLE_CUSTOMER){
            throw new IllegalArgumentException("Staff cannot be onboared with ROLE_CUSTOMER");
        }

        String normalizedEmail = request.email().trim().toLowerCase();
        String normalizedEmpNumber = request.employeeNumber().trim().toUpperCase();

        if(userRepository.existsByEmail(normalizedEmail)){
            throw new DuplicateRequestException("Email already registered" + normalizedEmail);
        }
        if(employeeRepository.existsByEmployeeNumber(normalizedEmpNumber)){
            throw new DuplicateRequestException("Employee number already exists" + normalizedEmpNumber);
        }
        BankBranch branch = bankBranchRepository.findById(request.branchId())
                .orElseThrow(() -> new ResourceNotFoundException("Branch not found with id: " + request.branchId()));
        Role staffRole = roleRepository.findByRoleCode(request.roleCode().name()).orElseThrow(() -> new ResourceNotFoundException("Role not found: "+ request.roleCode()));

        User user = User.builder()
                .email(normalizedEmail)
                .passwordHash(passwordEncoder.encode(request.password()))
                .status("ACTIVE")
                .build();
        User savedUser = userRepository.save(user);

        UserRole userRole = UserRole.builder()
                .id(new UserRoleId(savedUser.getUserId(), staffRole.getRoleId()))
                .user(savedUser)
                .role(staffRole)
                .assignedAt(Instant.now())
                .build();

        savedUser.getUserRoles().add(userRole);
        userRepository.save(savedUser);

        Instant now = Instant.now();

        Employee employee = Employee.builder()
                .user(savedUser)
                .employeeNumber(normalizedEmpNumber)
                .firstName(request.firstName().trim())
                .lastName(request.lastName().trim())
                .jobTitle(request.jobTitle().trim())
                .phoneNumber(request.phoneNumber())
                .employmentStatus("ACTIVE")
                .hiredAt(request.hiredAt() != null ? request.hiredAt() : now)
                .build();

        Employee savedEmployee = employeeRepository.save(employee);

        StaffBranchAssignment primaryAssignment = StaffBranchAssignment.builder()
                .employee(savedEmployee)
                .branch(branch)
                .primary(true)
                .assignedFrom(now)
                .build();

        StaffBranchAssignment savedAssignment = staffBranchAssignmentRepository.save(primaryAssignment);

        return employeeMapper.toResponse(savedEmployee, List.of(savedAssignment));
    }

    @Override
    @Transactional
    public BranchAssignmentResponse assignBranch(Long employeeId, AssignBranchRequest request) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + employeeId));

        BankBranch bankBranch = bankBranchRepository.findById(request.branchId())
                .orElseThrow(() -> new ResourceNotFoundException("Branch not found with Id: " + request.branchId()));

        Instant now = Instant.now();

        // If assigning a new primary branch, close out the previous active branch
        if(request.primary()){
            staffBranchAssignmentRepository.findByEmployeeEmployeeIdAndPrimaryTrueAndAssignedUntilIsNull(employeeId)
                    .ifPresent(existing-> {
                        existing.setPrimary(false);
                        existing.setAssignedUntil(now);
                        staffBranchAssignmentRepository.save(existing);
                    });
        }

        StaffBranchAssignment assignment = StaffBranchAssignment.builder()
                .employee(employee)
                .branch(bankBranch)
                .primary(request.primary())
                .assignedFrom(now)
                .build();

        return employeeMapper.toAssignmentResponse(staffBranchAssignmentRepository.save(assignment));
    }

    @Override
    public List<EmployeeResponse> getAllEmployee() {
        return employeeRepository.findAll().stream()
                .map(emp -> employeeMapper.toResponse(emp, staffBranchAssignmentRepository.findByEmployeeEmployeeId(emp.getEmployeeId()))).toList();
    }

    @Override
    public EmployeeResponse getEmployeeById(Long employeeId) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + employeeId));
        List<StaffBranchAssignment> assignments = staffBranchAssignmentRepository.findByEmployeeEmployeeId(employeeId);
        return employeeMapper.toResponse(employee,assignments);
    }
}
