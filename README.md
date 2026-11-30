# CS-Gestor-Inventario

Clase GestorInventario con pruebas unitarias en JUnit 5.

## Ejecutar las pruebas

```bash
mvn test
```

## Cambios en la lógica de negocio

Las pruebas revelaron 4 defectos en GestorInventario, que se corrigieron así:

### calcularPrecioFinal

El porcentaje de descuento no se validaba: un descuento negativo aumentaba el
precio y uno mayor a 100% daba un precio negativo. Ahora lanza una excepción:

```java
if (porcentajeDescuento < 0 || porcentajeDescuento > 100) {
    throw new IllegalArgumentException("El descuento debe estar entre 0 y 100");
}
```

### hayStockSuficiente

Si la cantidad solicitada era exactamente igual al stock, devolvía false.
Se cambió la comparación de > a >=

```java
return stockActual >= cantidadSolicitada;
```

### generarCodigoLote

Un número de lote cero o negativo generaba códigos inválidos como ROPA--5.
Ahora devuelve null, igual que con una categoría inválida:

```java
if (categoria == null || categoria.isBlank() || numero <= 0) {
    return null;
}
```