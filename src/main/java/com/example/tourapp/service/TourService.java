package com.example.tourapp.service;

import com.example.tourapp.dto.TourRequestDTO;
import com.example.tourapp.dto.TourResponseDTO;

import java.util.List;

public interface TourService {
    TourResponseDTO create(TourRequestDTO dto);
    TourResponseDTO getById(Long id);
    List<TourResponseDTO> findAll();
    TourResponseDTO update(Long id, TourRequestDTO dto);
    void delete(Long id);
}
