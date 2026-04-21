package com.dv.biere.service;

import com.dv.biere.dto.FabricantDto;
import com.dv.biere.mapper.FabricantMapper;
import com.dv.biere.repository.FabricantRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service

public class FabricantService {


    private final FabricantRepository fabricantRepository;

    public FabricantService(FabricantRepository fabricantRepository) {
        this.fabricantRepository = fabricantRepository;
    }

    public List<FabricantDto> getAllFabricants() {
        return fabricantRepository.findAll()
                .stream()
                .map(FabricantMapper::toDto)
                .collect(Collectors.toList());
    }
}
