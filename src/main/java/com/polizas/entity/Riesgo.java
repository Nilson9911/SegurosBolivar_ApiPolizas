package com.polizas.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Data
public class Riesgo {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "poliza_id", nullable = false)
    @JsonIgnore
    private Poliza poliza;
    
    private String asegurado;
    private String beneficiario;
    private String inmuebleDireccion;
    
    @Enumerated(EnumType.STRING)
    private EstadoRiesgo estado;
    
    private LocalDate fechaInicio;
    private LocalDate fechaCancelacion;
    
    public enum EstadoRiesgo {
        ACTIVO, CANCELADO
    }
}
