package com.example.miniprojectss13.mapper;

import com.example.miniprojectss13.dto.customer.CustomerRequest;
import com.example.miniprojectss13.dto.customer.CustomerResponse;
import com.example.miniprojectss13.entity.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    CustomerResponse toResponse(Customer customer);

    @Mapping(target = "id", ignore = true)
    Customer toEntity(CustomerRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntity(CustomerRequest request, @org.mapstruct.MappingTarget Customer customer);
}