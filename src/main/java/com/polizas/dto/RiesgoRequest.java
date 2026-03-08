package com.polizas.dto;

import lombok.Data;

@Data
public class RiesgoRequest {
    private String asegurado;
    private String beneficiario;
    private String inmuebleDireccion;
}
