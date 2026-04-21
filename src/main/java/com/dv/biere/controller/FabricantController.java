package com.dv.biere.controller;

import com.dv.biere.dto.FabricantDto;
import com.dv.biere.service.FabricantService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/fabricant")

public class FabricantController {

    private final FabricantService fabricantService;

    public FabricantController(FabricantService fabricantService) {
        this.fabricantService = fabricantService;
    }

    @GetMapping("/all")
    public ResponseEntity<?> obtenirToutesLesFabriques() {
        List<FabricantDto> listFabricant = fabricantService.getAllFabricants();
        return ResponseEntity.ok(listFabricant);
    }
}
