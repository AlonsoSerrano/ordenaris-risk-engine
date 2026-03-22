package com.mx.ordenaris_rik_engine.reglas;

import com.mx.ordenaris_risk_engine.dto.ContextRiesgoDTO;

public interface ReglaRiesgo {
	public void evaluar(ContextRiesgoDTO contextDto);
}
