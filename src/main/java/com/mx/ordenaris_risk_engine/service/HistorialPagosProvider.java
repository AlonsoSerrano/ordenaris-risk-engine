package com.mx.ordenaris_risk_engine.service;

import com.mx.ordenaris_risk_engine.dto.HistorialPagosDTO;

public interface HistorialPagosProvider {

	HistorialPagosDTO obtener(String empresaId);
}
