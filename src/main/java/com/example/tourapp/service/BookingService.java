package com.example.tourapp.service;

import com.example.tourapp.dto.BookingRequestDTO;
import com.example.tourapp.dto.BookingResponseDTO;

import java.util.List;

public interface BookingService {

    BookingResponseDTO create(BookingRequestDTO request);

    BookingResponseDTO update(Long id, BookingRequestDTO request);

    void delete(Long id);

    BookingResponseDTO getById(Long id);

    List<BookingResponseDTO> getAll();
}
