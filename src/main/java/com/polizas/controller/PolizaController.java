package com.polizas.controller;

import com.polizas.entity.Poliza;
import com.polizas.service.PolizaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/polizas")
public class PolizaController {
    
    @Autowired
    private PolizaService polizaService;
    
    @GetMapping
    public ResponseEntity<List<Poliza>> listarPolizas(
            @RequestParam(required = false) String tipo,
            @RequestParam(required = false) String estado,
            @RequestHeader("x-api-key") String apiKey) {
        
        validarApiKey(apiKey);
        return ResponseEntity.ok(polizaService.listarPolizas(tipo, estado));
    }
    
    @PostMapping("/{id}/renovar")
    public ResponseEntity<Poliza> renovarPoliza(
            @PathVariable Long id,
            @RequestBody Map<String, BigDecimal> body,
            @RequestHeader("x-api-key") String apiKey) {
        
        validarApiKey(apiKey);
        BigDecimal ipc = body.get("ipc");
        return ResponseEntity.ok(polizaService.renovarPoliza(id, ipc));
    }
    
    @PostMapping("/{id}/cancelar")
    public ResponseEntity<Map<String, String>> cancelarPoliza(
            @PathVariable Long id,
            @RequestHeader("x-api-key") String apiKey) {
        
        validarApiKey(apiKey);
        polizaService.cancelarPoliza(id);
        return ResponseEntity.ok(Map.of("mensaje", "Póliza cancelada exitosamente"));
    }
    
    private void validarApiKey(String apiKey) {
        if (!"123456".equals(apiKey)) {
            throw new RuntimeException("API Key inválida");
        }
    }
}
