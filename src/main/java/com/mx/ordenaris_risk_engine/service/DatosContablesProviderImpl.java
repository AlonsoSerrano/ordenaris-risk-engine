package com.mx.ordenaris_risk_engine.service;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;

import com.mx.ordenaris_risk_engine.dto.DatosContablesDTO;

@Service
public class DatosContablesProviderImpl implements DatosContablesProvider {

	@Override
	public DatosContablesDTO obtener(String empresaId) {
		DatosContablesDTO d = new DatosContablesDTO();
		d.setVentasPromedioMensual(new BigDecimal("10000"));
		d.setAntiguedadMeses(12);
		return d;
	}

}
