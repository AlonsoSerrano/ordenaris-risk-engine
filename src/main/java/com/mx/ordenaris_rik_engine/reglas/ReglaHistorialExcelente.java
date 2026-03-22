package com.mx.ordenaris_rik_engine.reglas;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import com.mx.ordenaris_risk_engine.dto.ContextRiesgoDTO;

@Component
@Order(5)
public class ReglaHistorialExcelente implements ReglaRiesgo{

	@Override
	public void evaluar(ContextRiesgoDTO contextDto) {
        boolean pagosEnTiempo = contextDto.getHistorial().isPagosUltimos12MesesEnTiempo();
        boolean sinRefinanciamiento = !contextDto.getHistorial().isRefinanciamientos();

        if (pagosEnTiempo && sinRefinanciamiento) {

        	contextDto.setRiesgo(contextDto.getRiesgo().bajar());
        	contextDto.agregarRegla("Historial excelente → baja riesgo");
        }
		
	}

}
