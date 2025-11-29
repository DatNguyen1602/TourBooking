package com.example.tourapp.service.impl;

import com.example.tourapp.config.ResourceNotFoundException;
import com.example.tourapp.dto.VoucherRequestDTO;
import com.example.tourapp.dto.VoucherResponseDTO;
import com.example.tourapp.entity.Voucher;
import com.example.tourapp.mapper.VoucherMapper;
import com.example.tourapp.repository.VoucherRepository;
import com.example.tourapp.service.VoucherService;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VoucherServiceImpl implements VoucherService {

    private final VoucherRepository repository;
    private final VoucherMapper mapper;

    @Override
    public VoucherResponseDTO create(VoucherRequestDTO request) {
        Voucher entity = mapper.toEntity(request);
        entity.setCreatedAt(LocalDateTime.now());
        return mapper.toResponse(repository.save(entity));
    }

    @Override
    public VoucherResponseDTO update(Long id, VoucherRequestDTO request) {
        Voucher v = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Voucher not found"));

        v.setCode(request.getCode());
        v.setDescription(request.getDescription());
        v.setDiscountPercent(request.getDiscountPercent());
        v.setMinAmount(request.getMinAmount());
        v.setMaxDiscount(request.getMaxDiscount());
        v.setExpiryDate(request.getExpiryDate());

        return mapper.toResponse(repository.save(v));
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public VoucherResponseDTO getById(Long id) {
        return mapper.toResponse(
                repository.findById(id)
                        .orElseThrow(() -> new ResourceNotFoundException("Voucher not found"))
        );
    }

    @Override
    public List<VoucherResponseDTO> getAll() {
        return mapper.toListResponse(repository.findAll());
    }
}
