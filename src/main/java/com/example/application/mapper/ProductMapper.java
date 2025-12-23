package com.example.application.mapper;


import com.example.application.dto.ProductRequest;
import com.example.application.dto.ProductResponse;
import com.example.domain.Product.Product;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ProductMapper{

    Product toEntity(ProductRequest req);

    ProductResponse toDto(Product entity);
}
