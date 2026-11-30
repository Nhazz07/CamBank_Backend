package com.backend.organization.service;

import com.backend.organization.dto.request.CreateBranchRequest;
import com.backend.organization.dto.response.BranchResponse;

import java.util.List;

public interface BranchService {

    BranchResponse createBranch(CreateBranchRequest request);

    List<BranchResponse> getAllBranch();

    BranchResponse getBranchById(Long branchId);
}
