package com.mx.ordenaris_risk_engine.dto;

import java.util.List;

import com.mx.ordenaris_risk_engine.enumeration.NivelRiesgo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EvaluacionRiesgoDTO {
	private NivelRiesgo nivelRiesgo;
    private List<String> reglasEvaluadas;
    private String motivoFinal;
}
