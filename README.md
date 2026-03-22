       Motor de Evaluación de Riesgo

-Descripción
  Este proyecto implementa un motor de evaluación de riesgo crediticio basado en reglas de negocio.
  El sistema analiza una solicitud y determina un nivel de riesgo junto con las reglas aplicadas.

-Flujo de ejecución
  Se recibe la solicitud (POST /evaluar)
  Se consultan los providers
  Se construye el contexto
  Se ejecutan las reglas en orden (@Order)
  Se calcula el nivel de riesgo final
  Se devuelve el resultado

-Estructura de la solicitud
  El motor recibe un DTO con los siguientes campos:
  {
    "empresaId": "string",
    "montoSolicitado": number,
    "productoFinanciero": "LINEA_OPERATIVA | CREDITO_REVOLVENTE | ARRENDAMIENTO_FINANCIERO",
    "fechaSolicitud": "yyyy-MM-dd"
  }
-Endpoint
  POST /api/ordenarisRisk/evaluar

-Body
  {
    "empresaId": "2",
    "montoSolicitado": 10000,
    "productoFinanciero": "LINEA_OPERATIVA",
    "fechaSolicitud": "2026-03-21"
  }
