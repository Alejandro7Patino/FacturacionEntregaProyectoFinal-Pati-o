# Facturación - Entrega Proyecto Final (Patiño)

## Contenido
Proyecto Java Spring Boot con:
- Endpoints para crear `clientes`, `productos` y `comprobantes`.
- Validaciones: cliente existe, producto existe, stock suficiente.
- Reducción de stock al crear comprobante.
- Fecha del comprobante obtenida desde servicio externo (worldclockapi) con fallback a la fecha local.
- Se guarda `precioUnitarioAlVender` en cada línea para que comprobantes antiguos no cambien si cambia el precio.

## Cómo usar
Requisitos:
- JDK 17+
- Maven

1. Clonar / descargar y posicionarse en la carpeta del proyecto.
2. Construir:
   ```
   mvn clean package
   ```
   Esto generará `FacturacionEntregaProyectoFinalPatiño.jar` en `target/`.

3. Ejecutar:
   ```
   java -jar target/FacturacionEntregaProyectoFinalPatiño.jar
   ```
   El servicio escuchará en `http://localhost:8080`.

4. Endpoints principales:
- `POST /api/clientes` -> crear cliente (body JSON con `{"nombre":"..."} `)
- `POST /api/productos` -> crear producto (body JSON con `{"nombre":"Vela","precio":500.0,"stock":10}`)
- `POST /api/comprobantes` -> crear comprobante (usar el formato solicitado en la consigna, ver colección Postman incluida)
- `GET /api/productos/{id}` -> obtener producto

## Postman
La colección `postman_collection.json` está incluida con ejemplos para:
- Crear cliente
- Crear producto
- Crear comprobante (payload requerido)

## Nota sobre el JAR final
El repositorio incluye configuración para que Maven produzca un JAR con el nombre:
`FacturacionEntregaProyectoFinalPatiño.jar` (ver `<finalName>` en `pom.xml`).

## Scripts
- `create_tables.sql` archivo con script de creación de tablas.

