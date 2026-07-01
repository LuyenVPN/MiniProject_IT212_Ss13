package com.example.miniprojectss13.service;

import com.example.miniprojectss13.common.api.PageResponse;
import com.example.miniprojectss13.dto.customer.CustomerRequest;
import com.example.miniprojectss13.dto.customer.CustomerResponse;

public interface CustomerService {
    CustomerResponse create(CustomerRequest request);

    CustomerResponse update(Long id, CustomerRequest request);

    CustomerResponse getById(Long id);

    PageResponse<CustomerResponse> list(int page, int size, String keyword);

    void delete(Long id);
}