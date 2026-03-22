package com.mx.ordenaris_risk_engine.service;

import com.mx.ordenaris_risk_engine.dto.DatosContablesDTO;

public interface DatosContablesProvider {

	DatosContablesDTO obtener(String empresaId);
}
