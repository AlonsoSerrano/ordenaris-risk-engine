package com.mx.ordenaris_risk_engine.dto;

import java.math.BigDecimal;

import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
public class DatosContablesDTO {

	BigDecimal ventasPromedioMensual;
	BigDecimal pasivos;
	BigDecimal activos;
	int antiguedadMeses;
}
