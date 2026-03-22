package com.mx.ordenaris_rik_engine.reglas;

import java.math.BigDecimal;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import com.mx.ordenaris_risk_engine.dto.ContextRiesgoDTO;
import com.mx.ordenaris_risk_engine.enumeration.NivelRiesgo;

@Component
@Order(2)
public class ReglaMontoVentas  implements ReglaRiesgo{

	@Override
	public void evaluar(ContextRiesgoDTO contextDto) {
	       if (contextDto.getSolicitud().getMontoSolicitado()
	                .compareTo(contextDto.getDatos().getVentasPromedioMensual().multiply(new BigDecimal("8"))) > 0) {

	    	   contextDto.setRiesgo(NivelRiesgo.ALTO);
	    	   contextDto.agregarRegla("Monto > 8x ventas → ALTO");
	        }
		
	}

}
