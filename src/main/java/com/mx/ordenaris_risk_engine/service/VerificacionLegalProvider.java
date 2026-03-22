package com.mx.ordenaris_risk_engine.service;

import com.mx.ordenaris_risk_engine.dto.VerificacionLegalDTO;

public interface VerificacionLegalProvider {

	VerificacionLegalDTO obtener (String empresaId);
}
