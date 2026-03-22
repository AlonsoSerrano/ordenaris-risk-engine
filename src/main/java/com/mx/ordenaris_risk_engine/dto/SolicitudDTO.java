package com.mx.ordenaris_risk_engine.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import com.mx.ordenaris_risk_engine.enumeration.ProductoFinanciero;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SolicitudDTO {

	private String empresaId; 
	private BigDecimal montoSolicitado; 
	private ProductoFinanciero productoFinanciero;
	private LocalDate fechaSolicitud;
	

}

