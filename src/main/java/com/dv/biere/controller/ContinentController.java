package com.dv.biere.controller;

import com.dv.biere.dto.ContinentDto;
import com.dv.biere.service.ContinentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/continent")

public class ContinentController {

    private final ContinentService continentService;

    public ContinentController(ContinentService continentService) {
        this.continentService = continentService;
    }

    @GetMapping("/all")
    public ResponseEntity<List<ContinentDto>> obtenirTousLesContinents() {
        List<ContinentDto> listContinent = continentService.getAllContinents();
        return ResponseEntity.ok(listContinent);
    }
}
