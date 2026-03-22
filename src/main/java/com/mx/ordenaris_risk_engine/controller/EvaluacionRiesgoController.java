package com.mx.ordenaris_risk_engine.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.ordenaris_risk_engine.dto.EvaluacionRiesgoDTO;
import com.mx.ordenaris_risk_engine.dto.SolicitudDTO;
import com.mx.ordenaris_risk_engine.service.MotorRiesgoService;



@RestController()
@CrossOrigin("*")
@RequestMapping("/api/ordenarisRisk")
public class EvaluacionRiesgoController {

	@Autowired
	MotorRiesgoService motorRiesgoService;
		
	@PostMapping("/evaluar")
	public ResponseEntity<Object> evaluarRiesgo(@RequestBody SolicitudDTO dto) {
	    try {
	        System.out.println("empresa id " + dto.getEmpresaId());

	        EvaluacionRiesgoDTO result = motorRiesgoService.evaluar(dto);

	        return new ResponseEntity<>(result, HttpStatus.OK);

	    } catch (Exception e) {
	        return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
	    }
	}
}
