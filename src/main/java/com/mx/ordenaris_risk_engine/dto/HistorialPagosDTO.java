package com.mx.ordenaris_risk_engine.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class HistorialPagosDTO {
	boolean tieneDeudaMayor90Dias;
	boolean pagosUltimos12MesesEnTiempo;
	boolean refinanciamientos;
}
