#!/bin/bash

BOLD='\033[1;32m'
BLUE='\033[1;34m'
NC='\033[0m'

echo -e "${BLUE}======================================================${NC}"
echo -e "${BOLD}  INICIANDO TEST DE INTEGRACIÓN END-TO-END (GATEWAY) ${NC}"
echo -e "${BLUE}======================================================${NC}"

# 1. Probar enrutamiento al Microservicio de Inteligencia Artificial (Spring AI)
echo -e "\n${BOLD}[1/3] Solicitando desglose predictivo al Cerebro de IA (Puerto 8083)...${NC}"
curl -X POST http://localhost:8080/api/intelligence/analyze \
  -H "Content-Type: application/json" \
  -D - \
  -d '{"projectDescription": "Necesito un sistema de gestion escolar para educacion preescolar basado en la NEM"}'

echo -e "\n\n${BLUE}------------------------------------------------------${NC}"

# 2. Inyectar una tarea en el Motor de Ejecución (Kafka Producer)
echo -e "\n${BOLD}[2/3] Publicando nueva tarea en el Motor de Ejecución (Generando Evento Kafka)...${NC}"
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -D - \
  -d '{"id": 101, "projectId": 33, "title": "Diseñar plano de Campos Formativos", "status": "PENDING"}'

echo -e "\n\n${BLUE}------------------------------------------------------${NC}"

# 3. Consultar las métricas reactivas (Kafka Consumer)
echo -e "\n${BOLD}[3/3] Consultando el Consumidor Analítico para verificar telemetría en tiempo real...${NC}"
curl -X GET http://localhost:8080/api/analytics/projects \
  -H "Content-Type: application/json" \
  -D -

echo -e "\n\n${BLUE}======================================================${NC}"
echo -e "${BOLD}             TEST DE ARQUITECTURA FINALIZADO          ${NC}"
echo -e "${BLUE}======================================================${NC}"
