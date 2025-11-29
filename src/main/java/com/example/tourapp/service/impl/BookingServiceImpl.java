package com.example.tourapp.service.impl;

import com.example.tourapp.config.ResourceNotFoundException;
import com.example.tourapp.dto.BookingRequestDTO;
import com.example.tourapp.dto.BookingResponseDTO;
import com.example.tourapp.entity.Booking;
import com.example.tourapp.entity.Tour;
import com.example.tourapp.entity.User;
import com.example.tourapp.mapper.BookingMapper;
import com.example.tourapp.repository.BookingRepository;
import com.example.tourapp.repository.TourRepository;
import com.example.tourapp.repository.UserRepository;
import com.example.tourapp.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final BookingMapper mapper;

    @Override
    public BookingResponseDTO create(BookingRequestDTO request) {
        Booking booking = mapper.toEntity(request);
        booking.setBookingDate(LocalDateTime.now());
        return mapper.toResponse(bookingRepository.save(booking));
    }

    @Override
    public BookingResponseDTO update(Long id, BookingRequestDTO request) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found"));

        booking.setStartDate(request.getStartDate());
        booking.setTotalPrice(request.getTotalPrice());
        booking.setBookingStatus(request.getBookingStatus());
        booking.setPaymentStatus(request.getPaymentStatus());

        return mapper.toResponse(bookingRepository.save(booking));
    }

    @Override
    public void delete(Long id) {
        bookingRepository.deleteById(id);
    }

    @Override
    public BookingResponseDTO getById(Long id) {
        return mapper.toResponse(
                bookingRepository.findById(id)
                        .orElseThrow(() -> new ResourceNotFoundException("Booking not found"))
        );
    }

    @Override
    public List<BookingResponseDTO> getAll() {
        return mapper.toListResponse(bookingRepository.findAll());
    }
}

