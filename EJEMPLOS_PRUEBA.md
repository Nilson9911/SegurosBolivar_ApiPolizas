# Ejemplos de Prueba - API Gestión de Pólizas

## Escenarios de Prueba

### 1. Listar todas las pólizas activas

**Resultado esperado:** 2 pólizas (ID 1 y 2)


### 2. Listar solo pólizas colectivas

**Resultado esperado:** 1 póliza (ID 2)


### 3. Ver los riesgos de la póliza colectiva

**Resultado esperado:** 2 riesgos activos

### 4. Agregar un nuevo riesgo a la póliza colectiva

**Resultado esperado:** Riesgo creado exitosamente

### 5. Intentar agregar riesgo a póliza individual (debe fallar)

**Resultado esperado:** Error - "Solo las pólizas colectivas pueden agregar riesgos"


### 6. Renovar una póliza con IPC del 5%

**Resultado esperado:** 
- Canon mensual aumenta de 1,000,000 a 1,050,000
- Prima total se recalcula
- Estado cambia a RENOVADA


### 7. Intentar renovar una póliza cancelada (debe fallar)

**Resultado esperado:** Error - "No se puede renovar una póliza cancelada"


### 8. Cancelar un riesgo específico

**Resultado esperado:** Riesgo cancelado, pero la póliza sigue activa


### 9. Cancelar una póliza completa

**Resultado esperado:** 
- Póliza cancelada
- Todos sus riesgos también se cancelan automáticamente


### 10. Probar sin API Key (debe fallar)

**Resultado esperado:** Error 400 - "API Key inválida"


### 11. Probar el endpoint mock del CORE

**Resultado esperado:** Confirmación en logs y respuesta OK

## Flujo Completo de Prueba

### Escenario: Gestión de póliza colectiva

1. **Crear nueva póliza colectiva** (ver datos de prueba - ID 2)
2. **Listar riesgos iniciales**
3. **Agregar 2 riesgos nuevos**
4. **Verificar que se agregaron**
5. **Cancelar 1 riesgo**
6. **Renovar la póliza con IPC**
7. **Cancelar toda la póliza**
8. **Verificar que todos los riesgos se cancelaron**

---

## Verificar Logs

Después de cada operación, revisar la consola donde corre la aplicación para ver:
- Logs de operaciones
- Notificaciones al CORE mock
- Detalles de las transacciones
