package com.polizas.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class CoreMockService {
    
    private static final Logger log = LoggerFactory.getLogger(CoreMockService.class);
    
    public void notificarEvento(String evento, Long polizaId) {
        log.info("=== CORE MOCK ===");
        log.info("Evento: {}", evento);
        log.info("Póliza ID: {}", polizaId);
        log.info("Timestamp: {}", java.time.LocalDateTime.now());
        log.info("Estado: Operación registrada exitosamente");
        log.info("================");
    }
}
