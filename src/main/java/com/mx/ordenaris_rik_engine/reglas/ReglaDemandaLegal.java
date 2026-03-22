package com.mx.ordenaris_rik_engine.reglas;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import com.mx.ordenaris_risk_engine.dto.ContextRiesgoDTO;
import com.mx.ordenaris_risk_engine.enumeration.NivelRiesgo;

@Component
@Order(4)
public class ReglaDemandaLegal implements ReglaRiesgo {

	@Override
	public void evaluar(ContextRiesgoDTO contextDto) {

		if (contextDto.getLegal().isTieneJuicioMercantil()) {

			contextDto.setRiesgo(NivelRiesgo.ALTO);
			contextDto.agregarRegla("Juicio mercantil en curso → riesgo ALTO");
		}

	}

}
