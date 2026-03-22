package com.mx.ordenaris_rik_engine.reglas;



import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import com.mx.ordenaris_risk_engine.dto.ContextRiesgoDTO;
import com.mx.ordenaris_risk_engine.enumeration.NivelRiesgo;

@Component
@Order(1)
public class ReglaDeudaActiva implements ReglaRiesgo {

    @Override
    public void evaluar(ContextRiesgoDTO ctx) {

        if (ctx.getHistorial().isTieneDeudaMayor90Dias()) {
            ctx.setRiesgo(NivelRiesgo.RECHAZADO);
            ctx.agregarRegla("Deuda > 90 días → RECHAZADO");
        }
    }

}
