package com.polizas.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/core-mock")
public class CoreMockController {
    
    private static final Logger log = LoggerFactory.getLogger(CoreMockController.class);
    
    @PostMapping("/evento")
    public ResponseEntity<Map<String, String>> recibirEvento(@RequestBody Map<String, Object> evento) {
        log.info("=== CORE MOCK - Evento Recibido ===");
        log.info("Evento: {}", evento.get("evento"));
        log.info("Póliza ID: {}", evento.get("polizaId"));
        log.info("Timestamp: {}", java.time.LocalDateTime.now());
        log.info("===================================");
        
        return ResponseEntity.ok(Map.of(
            "status", "OK",
            "mensaje", "Evento registrado en CORE mock"
        ));
    }
}
