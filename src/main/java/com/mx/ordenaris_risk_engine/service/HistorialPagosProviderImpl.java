package com.mx.ordenaris_risk_engine.service;

import org.springframework.stereotype.Service;

import com.mx.ordenaris_risk_engine.dto.HistorialPagosDTO;

@Service
public class HistorialPagosProviderImpl implements HistorialPagosProvider {

	@Override
	public HistorialPagosDTO obtener(String empresaId) {
		HistorialPagosDTO historial = new HistorialPagosDTO();
		historial.setTieneDeudaMayor90Dias(false);
		historial.setPagosUltimos12MesesEnTiempo(true);
		historial.setRefinanciamientos(true);
		
		return historial;
	}

}
