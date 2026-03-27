package com.example.pricetrackerservice.mapper;


import com.example.pricetrackerservice.dto.AlertRequest;
import com.example.pricetrackerservice.dto.AlertResponse;
import com.example.pricetrackerservice.model.Alert;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AlertMapper {

    @Mapping(target = "user", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    Alert toEntity(AlertRequest alertRequest);

    AlertResponse toResponse(Alert alert);

}
