package com.mx.ordenaris_risk_engine.service;

import org.springframework.stereotype.Service;

import com.mx.ordenaris_risk_engine.dto.VerificacionLegalDTO;

@Service
public class VerificacionLegalProviderImpl implements VerificacionLegalProvider {

	@Override
	public VerificacionLegalDTO obtener(String empresaId) {
		VerificacionLegalDTO legal = new VerificacionLegalDTO();
		legal.setTieneJuicioMercantil(false);
		return legal;
	}

}
