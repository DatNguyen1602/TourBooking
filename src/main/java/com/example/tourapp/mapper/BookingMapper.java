package com.example.tourapp.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.example.tourapp.entity.Booking;
import com.example.tourapp.dto.BookingRequestDTO;
import com.example.tourapp.dto.BookingResponseDTO;
import java.util.List;

@Mapper(componentModel = "spring", uses = {UserMapper.class, TourMapper.class})
public interface BookingMapper {
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "tour", ignore = true)
    Booking toEntity(BookingRequestDTO dto);

    BookingResponseDTO toResponse(Booking booking);

    List<BookingResponseDTO> toListResponse(List<Booking> entities);
}

