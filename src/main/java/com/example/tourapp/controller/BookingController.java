package com.example.tourapp.controller;

import com.example.tourapp.dto.BookingRequestDTO;
import com.example.tourapp.dto.BookingResponseDTO;
import com.example.tourapp.service.BookingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService service;

    @PostMapping
    public BookingResponseDTO create(@Valid @RequestBody BookingRequestDTO request) {
        return service.create(request);
    }

    @PutMapping("/{id}")
    public BookingResponseDTO update(@PathVariable Long id, @Valid @RequestBody BookingRequestDTO request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @GetMapping("/{id}")
    public BookingResponseDTO getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping
    public List<BookingResponseDTO> getAll() {
        return service.getAll();
    }
}

