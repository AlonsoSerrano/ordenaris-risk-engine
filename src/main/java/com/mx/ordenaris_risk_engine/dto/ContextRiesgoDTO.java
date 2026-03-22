package com.mx.ordenaris_risk_engine.dto;

import java.util.ArrayList;
import java.util.List;

import com.mx.ordenaris_risk_engine.enumeration.NivelRiesgo;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ContextRiesgoDTO {

	private SolicitudDTO solicitud;
	private DatosContablesDTO datos;
	private HistorialPagosDTO historial;
	private VerificacionLegalDTO legal;
	private NivelRiesgo riesgo;
	
	private List<String> reglasEvaluadas;

	public void agregarRegla(String regla) {
		if (reglasEvaluadas == null) {
			reglasEvaluadas = new ArrayList<>();
		}
		reglasEvaluadas.add(regla);
	}
}
