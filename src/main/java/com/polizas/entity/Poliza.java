package com.polizas.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class Poliza {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Enumerated(EnumType.STRING)
    private TipoPoliza tipo;
    
    @Enumerated(EnumType.STRING)
    private EstadoPoliza estado;
    
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private Integer vigenciaMeses;
    
    private BigDecimal canonMensual;
    private BigDecimal primaTotal;
    private BigDecimal ipcAplicado;
    
    @OneToMany(mappedBy = "poliza", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Riesgo> riesgos = new ArrayList<>();
    
    public enum TipoPoliza {
        INDIVIDUAL, COLECTIVA
    }
    
    public enum EstadoPoliza {
        ACTIVA, RENOVADA, CANCELADA
    }
}
