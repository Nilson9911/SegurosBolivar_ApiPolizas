package com.polizas.controller;

import com.polizas.dto.RiesgoRequest;
import com.polizas.entity.Riesgo;
import com.polizas.service.RiesgoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class RiesgoController {
    
    @Autowired
    private RiesgoService riesgoService;
    
    @GetMapping("/polizas/{id}/riesgos")
    public ResponseEntity<List<Riesgo>> listarRiesgos(
            @PathVariable Long id,
            @RequestHeader("x-api-key") String apiKey) {
        
        validarApiKey(apiKey);
        return ResponseEntity.ok(riesgoService.listarRiesgosPorPoliza(id));
    }
    
    @PostMapping("/polizas/{id}/riesgos")
    public ResponseEntity<Riesgo> agregarRiesgo(
            @PathVariable Long id,
            @RequestBody RiesgoRequest request,
            @RequestHeader("x-api-key") String apiKey) {
        
        validarApiKey(apiKey);
        return ResponseEntity.ok(riesgoService.agregarRiesgo(id, request));
    }
    
    @PostMapping("/riesgos/{id}/cancelar")
    public ResponseEntity<Map<String, String>> cancelarRiesgo(
            @PathVariable Long id,
            @RequestHeader("x-api-key") String apiKey) {
        
        validarApiKey(apiKey);
        riesgoService.cancelarRiesgo(id);
        return ResponseEntity.ok(Map.of("mensaje", "Riesgo cancelado exitosamente"));
    }
    
    private void validarApiKey(String apiKey) {
        if (!"123456".equals(apiKey)) {
            throw new RuntimeException("API Key inválida");
        }
    }
}
