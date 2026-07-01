package com.example.miniprojectss13.service.impl;

import com.example.miniprojectss13.common.api.PageResponse;
import com.example.miniprojectss13.domain.enums.AccountStatus;
import com.example.miniprojectss13.dto.customer.CustomerRequest;
import com.example.miniprojectss13.dto.customer.CustomerResponse;
import com.example.miniprojectss13.entity.Customer;
import com.example.miniprojectss13.exception.ResourceNotFoundException;
import com.example.miniprojectss13.mapper.CustomerMapper;
import com.example.miniprojectss13.repository.CustomerRepository;
import com.example.miniprojectss13.service.CustomerService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@Service
@Transactional
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    public CustomerServiceImpl(CustomerRepository customerRepository, CustomerMapper customerMapper) {
        this.customerRepository = customerRepository;
        this.customerMapper = customerMapper;
    }

    @Override
    public CustomerResponse create(CustomerRequest request) {
        Customer customer = customerMapper.toEntity(request);
        if (customer.getStatus() == null) {
            customer.setStatus(AccountStatus.ACTIVE);
        }
        return customerMapper.toResponse(customerRepository.save(customer));
    }

    @Override
    public CustomerResponse update(Long id, CustomerRequest request) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found: " + id));
        customerMapper.updateEntity(request, customer);
        if (customer.getStatus() == null) {
            customer.setStatus(AccountStatus.ACTIVE);
        }
        return customerMapper.toResponse(customerRepository.save(customer));
    }

    @Override
    @Transactional(readOnly = true)
    public CustomerResponse getById(Long id) {
        return customerMapper.toResponse(customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found: " + id)));
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<CustomerResponse> list(int page, int size, String keyword) {
        var pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "id"));
        var result = StringUtils.hasText(keyword)
                ? customerRepository.findByFullNameContainingIgnoreCaseOrPhoneContainingIgnoreCaseOrEmailContainingIgnoreCase(keyword, keyword, keyword, pageable).map(customerMapper::toResponse)
                : customerRepository.findAll(pageable).map(customerMapper::toResponse);
        return new PageResponse<>(result.getContent(), result.getNumber(), result.getSize(), result.getTotalElements(), result.getTotalPages());
    }

    @Override
    public void delete(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found: " + id));
        customerRepository.delete(customer);
    }
}