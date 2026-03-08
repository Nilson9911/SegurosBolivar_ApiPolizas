package com.polizas.service;

import com.polizas.entity.Poliza;
import com.polizas.entity.Poliza.EstadoPoliza;
import com.polizas.entity.Poliza.TipoPoliza;
import com.polizas.entity.Riesgo;
import com.polizas.entity.Riesgo.EstadoRiesgo;
import com.polizas.repository.PolizaRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class PolizaService {
    
    private static final Logger log = LoggerFactory.getLogger(PolizaService.class);
    
    @Autowired
    private PolizaRepository polizaRepository;
    
    @Autowired
    private CoreMockService coreMockService;
    
    public List<Poliza> listarPolizas(String tipo, String estado) {
        if (tipo != null && estado != null) {
            return polizaRepository.findByTipoAndEstado(
                TipoPoliza.valueOf(tipo.toUpperCase()), 
                EstadoPoliza.valueOf(estado.toUpperCase())
            );
        } else if (tipo != null) {
            return polizaRepository.findByTipo(TipoPoliza.valueOf(tipo.toUpperCase()));
        } else if (estado != null) {
            return polizaRepository.findByEstado(EstadoPoliza.valueOf(estado.toUpperCase()));
        }
        return polizaRepository.findAll();
    }
    
    public Poliza obtenerPoliza(Long id) {
        return polizaRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Póliza no encontrada"));
    }
    
    @Transactional
    public Poliza renovarPoliza(Long id, BigDecimal ipc) {
        Poliza poliza = obtenerPoliza(id);
        if (poliza.getEstado() == EstadoPoliza.CANCELADA) {
            throw new RuntimeException("No se puede renovar una póliza cancelada");
        }
        BigDecimal nuevoCanon = poliza.getCanonMensual()
            .multiply(BigDecimal.ONE.add(ipc.divide(BigDecimal.valueOf(100))));
        BigDecimal nuevaPrima = nuevoCanon.multiply(BigDecimal.valueOf(poliza.getVigenciaMeses()));
        
        poliza.setCanonMensual(nuevoCanon);
        poliza.setPrimaTotal(nuevaPrima);
        poliza.setIpcAplicado(ipc);
        poliza.setEstado(EstadoPoliza.RENOVADA);
        poliza.setFechaInicio(LocalDate.now());
        poliza.setFechaFin(LocalDate.now().plusMonths(poliza.getVigenciaMeses()));
        Poliza polizaRenovada = polizaRepository.save(poliza);
        coreMockService.notificarEvento("RENOVACION", poliza.getId());
        log.info("Póliza {} renovada con IPC {}%", id, ipc);
        return polizaRenovada;
    }
    
    @Transactional
    public void cancelarPoliza(Long id) {
        Poliza poliza = obtenerPoliza(id);
        poliza.setEstado(EstadoPoliza.CANCELADA);
        for (Riesgo riesgo : poliza.getRiesgos()) {
            riesgo.setEstado(EstadoRiesgo.CANCELADO);
            riesgo.setFechaCancelacion(LocalDate.now());
        }
        polizaRepository.save(poliza);
        coreMockService.notificarEvento("CANCELACION_POLIZA", poliza.getId());
        
        log.info("Póliza {} cancelada junto con {} riesgos", id, poliza.getRiesgos().size());
    }
}
