package com.mx.ordenaris_risk_engine.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;


import com.mx.ordenaris_rik_engine.reglas.ReglaRiesgo;
import com.mx.ordenaris_risk_engine.dto.ContextRiesgoDTO;
import com.mx.ordenaris_risk_engine.dto.EvaluacionRiesgoDTO;
import com.mx.ordenaris_risk_engine.dto.SolicitudDTO;
import com.mx.ordenaris_risk_engine.enumeration.NivelRiesgo;

@Service
public class MotorRiesgoServiceImpl implements MotorRiesgoService {

    private final DatosContablesProvider datosContables;
    private final HistorialPagosProvider historialPagos;
    private final VerificacionLegalProvider verificacionLegal;
	  private final List<ReglaRiesgo> reglas;
    
    public MotorRiesgoServiceImpl(
            DatosContablesProvider datosContables,
            HistorialPagosProvider historialPagos,
            VerificacionLegalProvider verificacionLegal,
            List<ReglaRiesgo> reglas) {

        this.datosContables = datosContables;
        this.historialPagos = historialPagos;
        this.verificacionLegal = verificacionLegal;
        this.reglas = reglas;
    }


	 

	
	@Override
	public EvaluacionRiesgoDTO evaluar(SolicitudDTO dto) {
	       ContextRiesgoDTO ctx = ContextRiesgoDTO.builder()
	                .solicitud(dto)
	                .datos(datosContables.obtener(dto.getEmpresaId()))
	                .historial(historialPagos.obtener(dto.getEmpresaId()))
	                .legal(verificacionLegal.obtener(dto.getEmpresaId()))
	                .riesgo(NivelRiesgo.BAJO)
	                .reglasEvaluadas(new ArrayList<>())
	                .build();

	        for (ReglaRiesgo regla : reglas) {

	            regla.evaluar(ctx);

	            if (ctx.getRiesgo() == NivelRiesgo.RECHAZADO) {
	                break; 
	            }
	        }

	        return EvaluacionRiesgoDTO.builder()
	                .nivelRiesgo(ctx.getRiesgo())
	                .reglasEvaluadas(ctx.getReglasEvaluadas())
	                .motivoFinal("Evaluación basada en reglas")
	                .build();
	}

}
