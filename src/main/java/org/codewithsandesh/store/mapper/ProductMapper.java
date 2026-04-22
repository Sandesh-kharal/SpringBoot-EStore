package org.codewithsandesh.store.mapper;


import org.codewithsandesh.store.dto.ProductDto;
import org.codewithsandesh.store.entities.Products;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mapping(target="categoryId", source = "category.id")
    ProductDto toDto(Products products);



}
