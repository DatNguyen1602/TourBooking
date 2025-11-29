package com.example.tourapp.controller;

import com.example.tourapp.dto.VoucherRequestDTO;
import com.example.tourapp.dto.VoucherResponseDTO;
import com.example.tourapp.service.VoucherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/vouchers")
@RequiredArgsConstructor
public class VoucherController {

    private final VoucherService service;

    @PostMapping
    public VoucherResponseDTO create(@Valid @RequestBody VoucherRequestDTO request) {
        return service.create(request);
    }

    @PutMapping("/{id}")
    public VoucherResponseDTO update(@PathVariable Long id, @Valid @RequestBody VoucherRequestDTO request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @GetMapping("/{id}")
    public VoucherResponseDTO getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping
    public List<VoucherResponseDTO> getAll() {
        return service.getAll();
    }
}
