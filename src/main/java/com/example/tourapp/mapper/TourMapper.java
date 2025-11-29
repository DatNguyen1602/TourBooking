package com.example.tourapp.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.example.tourapp.entity.Tour;
import com.example.tourapp.dto.TourRequestDTO;
import com.example.tourapp.dto.TourResponseDTO;

@Mapper(componentModel = "spring")
public interface TourMapper {
    @Mapping(target = "partner", ignore = true) // set partner in service
    Tour toEntity(TourRequestDTO dto);

    TourResponseDTO toResponse(Tour tour);
}

