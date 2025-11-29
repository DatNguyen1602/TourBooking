package com.example.tourapp.controller;

import com.example.tourapp.dto.TourRequestDTO;
import com.example.tourapp.dto.TourResponseDTO;
import com.example.tourapp.service.TourService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tours")
@RequiredArgsConstructor
public class TourController {

    private final TourService svc;

    @PostMapping
    public ResponseEntity<TourResponseDTO> create(@Valid @RequestBody TourRequestDTO dto) {
        return ResponseEntity.ok(svc.create(dto));
    }

    @GetMapping
    public ResponseEntity<List<TourResponseDTO>> list() {
        return ResponseEntity.ok(svc.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TourResponseDTO> get(@PathVariable Long id) {
        return ResponseEntity.ok(svc.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TourResponseDTO> update(@PathVariable Long id, @Valid @RequestBody TourRequestDTO dto) {
        return ResponseEntity.ok(svc.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        svc.delete(id);
        return ResponseEntity.noContent().build();
    }
}
