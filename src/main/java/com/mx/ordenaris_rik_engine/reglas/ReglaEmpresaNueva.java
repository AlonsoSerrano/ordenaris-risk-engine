package com.mx.ordenaris_rik_engine.reglas;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import com.mx.ordenaris_risk_engine.dto.ContextRiesgoDTO;
import com.mx.ordenaris_risk_engine.enumeration.NivelRiesgo;

@Component
@Order(3)
public class ReglaEmpresaNueva implements ReglaRiesgo{


	@Override
	public void evaluar(ContextRiesgoDTO contextDto) {
        int antiguedad = contextDto.getDatos().getAntiguedadMeses();

        if (antiguedad < 18) {

            if (contextDto.getRiesgo() == NivelRiesgo.BAJO) {
            	contextDto.setRiesgo(NivelRiesgo.MEDIO);
            }

            contextDto.agregarRegla("Empresa < 18 meses → riesgo mínimo MEDIO");
        }
		
	}

}
