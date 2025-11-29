package com.example.tourapp.controller;

import com.example.tourapp.dto.ReviewRequestDTO;
import com.example.tourapp.dto.ReviewResponseDTO;
import com.example.tourapp.service.ReviewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService service;

    @PostMapping
    public ReviewResponseDTO create(@Valid @RequestBody ReviewRequestDTO request) {
        return service.create(request);
    }

    @PutMapping("/{id}")
    public ReviewResponseDTO update(@PathVariable Long id, @Valid @RequestBody ReviewRequestDTO request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @GetMapping("/{id}")
    public ReviewResponseDTO getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping
    public List<ReviewResponseDTO> getAll() {
        return service.getAll();
    }
}

