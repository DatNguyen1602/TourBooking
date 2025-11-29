package com.example.tourapp.service;

import com.example.tourapp.dto.VoucherRequestDTO;
import com.example.tourapp.dto.VoucherResponseDTO;

import java.util.List;

public interface VoucherService {
    VoucherResponseDTO create(VoucherRequestDTO request);
    VoucherResponseDTO update(Long id, VoucherRequestDTO request);
    void delete(Long id);
    VoucherResponseDTO getById(Long id);
    List<VoucherResponseDTO> getAll();
}
