package com.example.tourapp.service;

import com.example.tourapp.dto.ReviewRequestDTO;
import com.example.tourapp.dto.ReviewResponseDTO;

import java.util.List;

public interface ReviewService {
    ReviewResponseDTO create(ReviewRequestDTO request);
    ReviewResponseDTO update(Long id, ReviewRequestDTO request);
    void delete(Long id);
    ReviewResponseDTO getById(Long id);
    List<ReviewResponseDTO> getAll();
}
