package com.mx.ordenaris_risk_engine.service;

import com.mx.ordenaris_risk_engine.dto.EvaluacionRiesgoDTO;
import com.mx.ordenaris_risk_engine.dto.SolicitudDTO;

public interface MotorRiesgoService {

	public EvaluacionRiesgoDTO evaluar(SolicitudDTO dto);
}
