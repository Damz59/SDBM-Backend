package com.dv.biere.controller;

import com.dv.biere.dto.TypeBiereDto;
import com.dv.biere.service.TypeBiereService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/typeBiere")

public class TypeBiereController {

    private final TypeBiereService typeBiereService;

    public TypeBiereController(TypeBiereService typeBiereService) {
        this.typeBiereService = typeBiereService;
    }

    @GetMapping("/all")
    public ResponseEntity<?> obtenirTousLesTypesDeBiere() {
        List<TypeBiereDto> listTypeBiere = typeBiereService.getAllTypebieres();
        return ResponseEntity.ok(listTypeBiere);
    }
}
