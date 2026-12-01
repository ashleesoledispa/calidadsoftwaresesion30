
# Order Management System – Aplicación de SOLID

## 1. Información del equipo

- Grupo: 10
- Integrantes:
  - Ashlee Soledispa
  - Roberto Manosalvas

## 2. Objetivo

Mejorar el diseño del proyecto Order Management System mediante
la aplicación de los cinco principios SOLID, conservando su
comportamiento funcional.

## 3. Aplicación de los principios SOLID

| Principio | Violación identificada | Solución implementada | Beneficio obtenido |
|-----------|------------------------|-----------------------|--------------------|
| SRP       | `OrderService` calculaba, cobraba, guardaba, armaba el texto de la factura (`generateInvoice`) y enviaba la notificación (`sendNotification`): varias razones de cambio en una sola clase. | Se extrajeron `InvoiceGenerator` (formato de la factura) y `OrderNotifier` (confirmación al cliente). `OrderService` solo coordina el flujo del pedido. | Cada clase tiene una única razón de cambio; cambiar el formato de factura o el mensaje de confirmación no toca la lógica de procesamiento y se puede probar por separado. |
| OCP       | `DiscountCalculator` usaba una cadena `if/else` por tipo de cliente; cada descuento nuevo obligaba a modificar el método de cálculo. | Interfaz `DiscountPolicy` con `PercentageDiscount` y `NoDiscount`. `DiscountCalculator` asocia cada tipo de cliente a una política registrada (`register`) y usa `NoDiscount` por defecto. Se incorporó **VIP = 20 %** registrando `new PercentageDiscount(20)`, sin modificar `finalAmount()`. | Nuevas políticas (porcentaje, monto fijo, temporada…) se añaden como clases nuevas o registros, sin reabrir la lógica de cálculo ni arriesgar los descuentos existentes. |
| LSP       | `Payment` declaraba "cobrar el importe completo", pero `DeferredPayment` devolvía 0; por eso `OrderService` usaba `instanceof DeferredPayment` para tratarlo de forma especial. | `Payment` pasó a ser una interfaz con un contrato coherente para todas las modalidades: *devuelve lo cobrado inmediatamente, en el rango [0, importe]*. `CreditCardPayment` cobra todo; `DeferredPayment` cobra 0 hoy. Se eliminó el `instanceof`; `OrderService` valida el contrato de forma genérica. | Cualquier modalidad puede sustituir a otra sin casos especiales; agregar una nueva (p. ej. pago parcial) no requiere modificar `OrderService`. |
| ISP       | `NotificationService` obligaba a implementar `sendEmail`, `sendSMS` y `sendPush`; `EmailNotification` lanzaba `UnsupportedOperationException` en dos de ellos. | Se reemplazó por la interfaz específica `EmailSender` (`sendEmail`). `EmailNotification` solo implementa lo que soporta y `OrderNotifier` depende únicamente de `EmailSender`. SMS o Push tendrían sus propias interfaces si se requieren. | Las implementaciones no exponen capacidades falsas (sin excepciones en tiempo de ejecución) y los consumidores dependen solo de lo que usan; facilita dobles de prueba (lambda en `SolidScenariosTest`). |
| DIP       | `OrderService` creaba internamente `MemoryOrderRepository`, `DiscountCalculator` y `EmailNotification` (`new` dentro de la clase): el módulo de alto nivel dependía de detalles concretos. | Interfaz `OrderRepository` (`save`, `find`; `null` si no existe). `MemoryOrderRepository` y el alternativo `ListOrderRepository` la implementan. `OrderService` recibe todas sus dependencias por constructor; `Main` (y las pruebas) son el punto de composición. | Se puede sustituir el almacenamiento sin modificar `OrderService`; demostrado en `SolidScenariosTest`, que ejecuta la misma lógica con ambos repositorios. Mejor testeabilidad y menor acoplamiento. |

## 4. Verificación funcional

| Comprobación | Resultado (PASS / FAIL) |
|--------------|-------------------------|
| Compilación y ejecución | PASS |
| Ocho pruebas de regresión originales | PASS (`OrderManagementTest`: Passed: 8) |
| Descuento VIP del 20 % | PASS (10000 → 8000 centavos) |
| Pago inmediato y diferido | PASS (9500 cobrado / 0 cobrado) |
| Generación de facturas y notificaciones | PASS (mismo formato de factura y mensaje "Order confirmed: …") |
| Funcionamiento con un repositorio alternativo | PASS (`ListOrderRepository`, incluido pedido inexistente → `null`) |

Las comprobaciones adicionales son reproducibles con `test/SolidScenariosTest.java`
(Passed: 23). Ver `GUIA_EJECUCION.md`, sección 4.1.

En `OrderManagementTest` solo se adaptó la inicialización de `OrderService`
al nuevo constructor (DIP); las ocho comprobaciones y sus resultados
esperados no se modificaron.

## 5. Conclusión grupal

La mejora más significativa fue aplicar DIP junto con LSP en `OrderService`.
Antes, la clase creaba sus propias dependencias concretas y preguntaba por el
tipo de pago con `instanceof`. Ahora recibe abstracciones (`OrderRepository`,
`Payment`, `EmailSender` vía `OrderNotifier`) desde el exterior y las trata de
forma uniforme. Esto permitió cambiar el repositorio por `ListOrderRepository`
y probar con dobles sin tocar la lógica de procesamiento, manteniendo
intactos los resultados de las ocho pruebas originales y la salida del programa.

## 6. Instrucciones de ejecución

Consultar el archivo GUIA_EJECUCION.md.

Si la refactorización requiere cambios en los comandos de
compilación o ejecución, actualizar dicho archivo.
