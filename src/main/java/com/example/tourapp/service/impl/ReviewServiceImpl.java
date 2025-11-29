package com.example.tourapp.service.impl;

import com.example.tourapp.config.ResourceNotFoundException;
import com.example.tourapp.dto.ReviewRequestDTO;
import com.example.tourapp.dto.ReviewResponseDTO;
import com.example.tourapp.entity.Booking;
import com.example.tourapp.entity.Review;
import com.example.tourapp.entity.User;
import com.example.tourapp.mapper.ReviewMapper;
import com.example.tourapp.repository.ReviewRepository;
import com.example.tourapp.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final ReviewMapper mapper;

    @Override
    public ReviewResponseDTO create(ReviewRequestDTO request) {
        Review review = mapper.toEntity(request);
        review.setCreatedAt(LocalDateTime.now());
        return mapper.toResponse(reviewRepository.save(review));
    }

    @Override
    public ReviewResponseDTO update(Long id, ReviewRequestDTO request) {
        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Review not found"));

        review.setRating(request.getRating());
        review.setComment(request.getComment());

        return mapper.toResponse(reviewRepository.save(review));
    }

    @Override
    public void delete(Long id) {
        reviewRepository.deleteById(id);
    }

    @Override
    public ReviewResponseDTO getById(Long id) {
        return mapper.toResponse(
                reviewRepository.findById(id)
                        .orElseThrow(() -> new ResourceNotFoundException("Review not found"))
        );
    }

    @Override
    public List<ReviewResponseDTO> getAll() {
        return mapper.toListResponse(reviewRepository.findAll());
    }
}
