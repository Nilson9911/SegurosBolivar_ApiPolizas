package com.polizas.service;

import com.polizas.dto.RiesgoRequest;
import com.polizas.entity.Poliza;
import com.polizas.entity.Poliza.TipoPoliza;
import com.polizas.entity.Riesgo;
import com.polizas.entity.Riesgo.EstadoRiesgo;
import com.polizas.repository.PolizaRepository;
import com.polizas.repository.RiesgoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;

@Service
public class RiesgoService {
    
    private static final Logger log = LoggerFactory.getLogger(RiesgoService.class);
    
    @Autowired
    private RiesgoRepository riesgoRepository;
    
    @Autowired
    private PolizaRepository polizaRepository;
    
    @Autowired
    private CoreMockService coreMockService;
    
    public List<Riesgo> listarRiesgosPorPoliza(Long polizaId) {
        return riesgoRepository.findByPolizaId(polizaId);
    }
    
    @Transactional
    public Riesgo agregarRiesgo(Long polizaId, RiesgoRequest request) {
        Poliza poliza = polizaRepository.findById(polizaId)
            .orElseThrow(() -> new RuntimeException("Póliza no encontrada"));
        if (poliza.getTipo() != TipoPoliza.COLECTIVA) {
            throw new RuntimeException("Solo las pólizas colectivas pueden agregar riesgos");
        }
        
        Riesgo riesgo = new Riesgo();
        riesgo.setPoliza(poliza);
        riesgo.setAsegurado(request.getAsegurado());
        riesgo.setBeneficiario(request.getBeneficiario());
        riesgo.setInmuebleDireccion(request.getInmuebleDireccion());
        riesgo.setEstado(EstadoRiesgo.ACTIVO);
        riesgo.setFechaInicio(LocalDate.now());
        
        Riesgo riesgoGuardado = riesgoRepository.save(riesgo);
        coreMockService.notificarEvento("AGREGAR_RIESGO", polizaId);
        
        log.info("Riesgo agregado a póliza {}", polizaId);
        return riesgoGuardado;
    }
    
    @Transactional
    public void cancelarRiesgo(Long riesgoId) {
        Riesgo riesgo = riesgoRepository.findById(riesgoId)
            .orElseThrow(() -> new RuntimeException("Riesgo no encontrado"));
        
        riesgo.setEstado(EstadoRiesgo.CANCELADO);
        riesgo.setFechaCancelacion(LocalDate.now());
        
        riesgoRepository.save(riesgo);
        coreMockService.notificarEvento("CANCELACION_RIESGO", riesgo.getPoliza().getId());
        
        log.info("Riesgo {} cancelado", riesgoId);
    }
}
