package com.mx.ordenaris_risk_engine.enumeration;

public enum NivelRiesgo {
	BAJO, MEDIO, ALTO, RECHAZADO;

	public NivelRiesgo subir() {
		return switch (this) {
		case BAJO -> MEDIO;
		case MEDIO -> ALTO;
		case ALTO -> RECHAZADO;
		default -> RECHAZADO;
		};
	}

	public NivelRiesgo bajar() {
		return switch (this) {
		case ALTO -> MEDIO;
		case MEDIO -> BAJO;
		default -> this;
		};
	}
}
