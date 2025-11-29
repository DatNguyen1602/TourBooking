package com.example.tourapp.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.example.tourapp.entity.Review;
import com.example.tourapp.dto.ReviewRequestDTO;
import com.example.tourapp.dto.ReviewResponseDTO;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ReviewMapper {
    @Mapping(target = "booking", ignore = true)
    @Mapping(target = "user", ignore = true)
    Review toEntity(ReviewRequestDTO dto);

    ReviewResponseDTO toResponse(Review r);

    List<ReviewResponseDTO> toListResponse(List<Review> entities);
}
