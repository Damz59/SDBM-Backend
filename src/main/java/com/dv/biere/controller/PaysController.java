package com.dv.biere.controller;

import com.dv.biere.dto.PaysDto;
import com.dv.biere.service.ContinentService;
import com.dv.biere.service.PaysService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/pays")
public class PaysController {

    private final PaysService paysService;

    public PaysController(ContinentService continentService, PaysService paysService) {
        this.paysService = paysService;
    }

    @GetMapping("/all")
    public ResponseEntity<List<PaysDto>> obtenirTousLesPays() {
        List<PaysDto> listePays = paysService.getAllPays();
        return ResponseEntity.ok(listePays);
    }
}
