# API de Gestión de Pólizas

API REST para la gestión de pólizas.

## Estructura del Proyecto

src/
|---main/
│   |--- java/com/polizas/
│   │   |--- controller/           # Controladores REST
│   │   |--- service/              # Lógica de negocio
│   │   |--- repository/           # Acceso a datos
│   │   |--- entity/               # Entidades JPA
│   │   |--- dto/                  # Objetos de transferencia
│   │   |--- exception/            # Manejo de excepciones
│   |--- resources/
│       |--- application.properties
│       |--- data.sql              # Datos de prueba

### Pasos

1. Clonar el repositorio: 
https://github.com/Nilson9911/SegurosBolivar_ApiPolizas.git

2. Compilar el proyecto

3. Ejecutar la aplicación

4. La API estará disponible en: `http://localhost:8080`
5. La colección Postman puede importarse desde el siguiente enlace: https://www.postman.com/ngp-051721/segurosbolivar-prueba/collection/31188339-4fba9b89-c169-4f38-a3c2-8dc0730b138d/?action=share&creator=31188339

## Endpoints Disponibles

Todos los endpoints requieren el header: `x-api-key: 123456`

### Esenciales

GET /api/polizas
GET /api/polizas?tipo=INDIVIDUAL
GET /api/polizas?estado=ACTIVA
GET /api/polizas?tipo=COLECTIVA&estado=ACTIVA
GET /api/polizas/{id}/riesgos
POST /api/polizas/{id}/renovar
    **Body:**
        json
        {
          "ipc": 5.5
        }
POST /api/polizas/{id}/cancelar
POST /api/polizas/{id}/riesgos
    **Body:**
        json
        {
          "asegurado": "Nombre del Asegurado",
          "beneficiario": "Nombre del Beneficiario",
          "inmuebleDireccion": "Dirección del inmueble"
        }
POST /api/riesgos/{id}/cancelar

#### Endpoint mock
POST /core-mock/evento
    **Body:**
        json
        {
          "evento": "ACTUALIZACION",
          "polizaId": 555
        }

## Reglas de Negocio Implementadas

1. Una póliza individual solo puede tener 1 riesgo
2. No se puede renovar una póliza cancelada
3. La cancelación de una póliza cancela todos sus riesgos
4. Agregar riesgo exige validación del tipo de póliza (solo COLECTIVA)
5. Todas las operaciones notifican al CORE mock mediante logs

## Datos de Prueba

La aplicación carga automáticamente datos de prueba:

- **Póliza ID 1**: Individual, Activa, con 1 riesgo
- **Póliza ID 2**: Colectiva, Activa, con 2 riesgos
- **Póliza ID 3**: Individual, Cancelada, con 1 riesgo cancelado

## Consola H2

Para ver la base de datos en memoria:

1. Ir a: `http://localhost:8080/h2-console`
2. JDBC URL: `jdbc:h2:mem:polizasdb`
3. Usuario: `sa`
4. Password: (dejar vacío)

## Logs

El sistema registra en logs todas las operaciones importantes:
- Renovaciones de pólizas
- Cancelaciones
- Agregado de riesgos
- Notificaciones al CORE mock

Los logs se muestran en la consola donde se ejecuta la aplicación.

## Seguridad

Implementación básica con API Key en header:
- Header requerido: `x-api-key: 123456`
- Si no se envía o es incorrecta, retorna error 400

## Notas Técnicas

- Base de datos en memoria (H2): los datos se pierden al reiniciar

