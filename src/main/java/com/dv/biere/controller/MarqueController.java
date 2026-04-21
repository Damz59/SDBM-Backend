package com.dv.biere.controller;

import com.dv.biere.dto.MarqueDto;
import com.dv.biere.service.MarqueService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/marque")
public class MarqueController {

    private final MarqueService marqueService;

    public MarqueController(MarqueService marqueService) {
        this.marqueService = marqueService;
    }

    // Endpoint pour obtenir toutes les marques
    @GetMapping("/all")
    public ResponseEntity<List<MarqueDto>> obtenirToutesLesMarques() {
        List<MarqueDto> listMarques = marqueService.getAllMarques();
        return ResponseEntity.ok(listMarques);
    }

    // Endpoint pour créer une nouvelle marque
    @PostMapping("/ajouter")
    public ResponseEntity<?> creerMarque(@RequestBody MarqueDto marqueDto) {
        MarqueDto CreatedMarque = marqueService.createMarque(marqueDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(CreatedMarque);
    }
}
