package com.example.tourapp.service.impl;

import com.example.tourapp.config.ResourceNotFoundException;
import com.example.tourapp.dto.TourRequestDTO;
import com.example.tourapp.dto.TourResponseDTO;
import com.example.tourapp.entity.Partner;
import com.example.tourapp.entity.Tour;
import com.example.tourapp.mapper.TourMapper;
import com.example.tourapp.repository.PartnerRepository;
import com.example.tourapp.repository.TourRepository;
import com.example.tourapp.service.TourService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TourServiceImpl implements TourService {

    private final TourRepository tourRepository;
    private final PartnerRepository partnerRepository;
    private final TourMapper mapper;

    @Override
    public TourResponseDTO create(TourRequestDTO dto) {
        Partner p = partnerRepository.findById(dto.getPartnerId())
                .orElseThrow(() -> new ResourceNotFoundException("Partner not found"));
        Tour t = mapper.toEntity(dto);
        t.setPartner(p);
        tourRepository.save(t);
        return mapper.toResponse(t);
    }

    @Override
    public TourResponseDTO getById(Long id) {
        return tourRepository.findById(id).map(mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Tour not found: " + id));
    }

    @Override
    public List<TourResponseDTO> findAll() {
        return tourRepository.findAll().stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override
    public TourResponseDTO update(Long id, TourRequestDTO dto) {
        Tour t = tourRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Tour not found: " + id));
        // update fields
        t.setTourName(dto.getTourName());
        t.setLocation(dto.getLocation());
        t.setType(dto.getType());
        t.setDescription(dto.getDescription());
        t.setPrice(dto.getPrice());
        t.setDurationDays(dto.getDurationDays());
        t.setStartDate(dto.getStartDate());
        t.setEndDate(dto.getEndDate());
        t.setMaxPeople(dto.getMaxPeople());
        tourRepository.save(t);
        return mapper.toResponse(t);
    }

    @Override
    public void delete(Long id) {
        Tour t = tourRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Tour not found: " + id));
        tourRepository.delete(t);
    }
}
