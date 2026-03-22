package com.mx.ordenaris_rik_engine.reglas;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.mx.ordenaris_risk_engine.dto.ContextRiesgoDTO;

@Component
@Order(6)
public class ReglaProductoEstricto implements ReglaRiesgo{

	@Override
	public void evaluar(ContextRiesgoDTO contextDto) {
        if (contextDto.getSolicitud().getProductoFinanciero() ==
                SolicitudDTO.ProductoFinanciero.ARRENDAMIENTO_FINANCIERO) {

        	contextDto.setRiesgo(contextDto.getRiesgo().subir());
        	contextDto.agregarRegla("Arrendamiento financiero → sube riesgo");
        }
		
	}

}
