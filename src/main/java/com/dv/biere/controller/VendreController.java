package com.dv.biere.controller;

import com.dv.biere.dto.VendreDto;
import com.dv.biere.service.VendreService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/vendre")
public class VendreController {

    private final VendreService vendreService;

    public VendreController(VendreService vendreService) {
        this.vendreService = vendreService;
    }

    @GetMapping("/all")
    public ResponseEntity<List<VendreDto>> obtenirToutesLesVentes() {
        // Appel du service pour récupérer les ventes
        List<VendreDto> listVentes = vendreService.getAllVentes();
        return ResponseEntity.ok(listVentes);
    }
}
