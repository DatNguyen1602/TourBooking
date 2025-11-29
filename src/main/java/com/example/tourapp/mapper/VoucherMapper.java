package com.example.tourapp.mapper;

import com.example.tourapp.dto.VoucherRequestDTO;
import org.mapstruct.Mapper;
import com.example.tourapp.entity.Voucher;
import com.example.tourapp.dto.VoucherResponseDTO;

import java.util.List;

@Mapper(componentModel = "spring")
public interface VoucherMapper {
    Voucher toEntity(VoucherRequestDTO request);

    VoucherResponseDTO toResponse(Voucher voucher);

    List<VoucherResponseDTO> toListResponse(List<Voucher> entities);
}
