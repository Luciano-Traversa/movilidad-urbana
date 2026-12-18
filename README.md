# Examen Integrador de Programación con Objetos II — Diciembre 2026

---

> [!IMPORTANT]
> 👀 Leer todo antes de comenzar a resolver

## ⚙️ Datos necesarios y obligatorios a completar

> Borrar los datos de ejemplo y poner los datos reales

* **APELLIDO, NOMBRE**: TRAVERSA, LUCIANO
* **COMISIÓN**: 3
* **DNI**: 45542302

> * Cecilia Berdichevsky, matemática y contadora, es considerada la primera programadora argentina: trabajó con Clementina, la primera computadora científica del país, instalada en la UBA.

---

## 📝 Consideraciones Iniciales y Criterio de evaluación

> Se evaluará cada solución prestando especial atención a:

- **Pautas obligatorias** (descritas abajo) correctamente cumplidas.
- **Entendimiento y correcta aplicación de los conceptos vistos en la cursada**: Solo los patrones de diseño vistos (Strategy | Template Method | Singleton), reificación, manejo de excepciones no chequeadas (lanzamiento y captura), test unitarios: **GWT** y **AAA**.
- **Prolijidad y legibilidad** del código presentado.
- Se realizará un control exhaustivo, incluyendo distintas herramientas de análisis estático de código para identificar posibles copias entre las soluciones entregadas, incluyendo el uso de IA.
- La solución debe aplicar patrones de diseño apropiados para la problemática planteada. **El uso inadecuado de patrones descalifica el examen automáticamente**.
- El código entregado debe tener los tests suficientes que garanticen el correcto funcionamiento de la solución propuesta por el alumno (*esperado 75%+*).
- No se aceptan entregas fuera de plazo ni que no estén correctamente subidas al repositorio de Gitea de la materia.
- Las entregas que tengan un solo commit o no reflejen el progreso del proceso de solución serán desaprobadas. **Se recomienda fuertemente realizar commits/push periódicamente y asegurarse de que impactaron correctamente en el repositorio remoto**.

## 📌 Pautas obligatorias para la entrega

> Utilizaremos un sistema de 3 'checkpoints', a saber:

- ⚠️ El código entregado debe compilar obligatoriamente. **Un examen entregado cuyo código no compila queda desaprobado automáticamente**.
- **Checkpoint 1**: Push inicial. Clonar el repositorio remoto, modificar este archivo en la parte superior registrando **APELLIDO, NOMBRE**, **COMISIÓN** y **DNI** con sus datos, y hacer un primer push.
- **Checkpoint 2**: Push antes de realizar el primer test.
- **Checkpoint 3**: Push al final de la entrega, al terminar sus tests.

> [!NOTE]
> *Este es el mínimo requerido, pero puede (y es recomendable) hacer más pushes para estar cubiert@ ante cualquier imprevisto. El último push es el código que se corrige, pero se revisa todo el flujo de trabajo.*

> [!Warning]
> **ESTAS PAUTAS SON OBLIGATORIAS, DE NO CUMPLIRLAS, AUNQUE LA SOLUCIÓN ESTÉ PERFECTA, NO APROBARÁ EL EXAMEN** ‼️

---

# 🚲 Sistema de Alquiler de Movilidad Urbana

Se solicita desarrollar un sistema para gestionar el **alquiler de vehículos de movilidad urbana** de una ciudad. El sistema administra los vehículos que se ofrecen, los usuarios, los medios de pago y el cálculo del importe de cada alquiler.

## 🛴 Vehículos

La ciudad ofrece distintos tipos de vehículo. Cada uno tiene un **código** y una **tarifa por minuto**.

* **Bicicleta Común**: al realizarse un alquiler de este tipo, se calcula el importe correspondiente, se emite un comprobante con el formato «ALQ-BIC-\<n\>», y el alquiler queda asentado en el historial del usuario.
* **Bicicleta Eléctrica**: al realizarse un alquiler de este tipo, se calcula el importe correspondiente, se emite un comprobante con el formato «ALQ-ELE-\<n\>», y el alquiler queda asentado en el historial del usuario. A diferencia de la común, tiene una **batería** y el alquiler la consume. Además de los minutos utilizados, el importe incluye un cargo fijo de desbloqueo de $300.
* **Monopatín Eléctrico**: al realizarse un alquiler de este tipo, se calcula el importe correspondiente, se emite un comprobante con el formato «ALQ-MON-\<n\>», y el alquiler queda asentado en el historial del usuario. También tiene una **batería** y el alquiler la consume. Se factura un mínimo de 10 minutos, aunque el alquiler dure menos. Para este tipo en particular, además, si luego del alquiler la batería queda por debajo del 20 %, el vehículo queda marcado como pendiente de recarga, algo que no ocurre con el resto de los vehículos.

En todos los casos, `<n>` es el número de alquiler de ese vehículo: el primero es 1, el segundo es 2, y así sucesivamente.

La tarifa por minuto de un vehículo no puede ser negativa.

> [!NOTE]
> La ciudad tiene planeado sumar nuevos tipos de vehículo más adelante (por ejemplo, Bicicleta de Carga). Lo que se describe arriba para cada tipo de vehículo existente debería seguir siendo válido para cualquier tipo que se agregue después.

### 🔋 Batería

Los vehículos eléctricos comienzan con la batería completa (100 %). La batería se expresa como un porcentaje y su consumo depende de los minutos efectivamente utilizados:

* **Bicicleta Eléctrica**: consume 1 % por minuto.
* **Monopatín Eléctrico**: consume 2 % por minuto.

Un vehículo eléctrico solo puede alquilarse si su batería disponible alcanza para cubrir el consumo de los minutos solicitados. Alcanza cuando la batería disponible es mayor o igual que el consumo (es válido que el alquiler deje la batería en 0 %).

El personal de la ciudad puede **recargar** un vehículo eléctrico: la batería vuelve al 100 % y, si el vehículo estaba marcado como pendiente de recarga, deja de estarlo.

## 👤 Usuarios y planes

Cada usuario posee un **nombre**, un indicador que determina si es **estudiante**, un **plan** y un **historial de alquileres**.

Los planes disponibles son:

* **Casual**: no tiene descuento.
* **Mensual**: tiene un descuento del 15 % sobre el importe base del alquiler.
* **Estudiantil**: tiene un descuento del 30 % sobre el importe base del alquiler. Este plan es exclusivo para estudiantes: no se le puede asignar a un usuario que no lo sea.

Todo usuario nuevo comienza con el plan Casual.

El plan de un usuario puede cambiar durante la ejecución: un mismo usuario puede pasar, por ejemplo, de Casual a Mensual sin dejar de ser el mismo usuario ni perder su historial. El cambio de plan rige para los alquileres que se realicen de ahí en adelante; los alquileres ya realizados conservan su importe.

El usuario debe poder consultar el **costo total de sus alquileres**, calculado como la suma de los importes de todos los alquileres de su historial. Para un usuario sin alquileres, el costo total es cero.

## 💳 Medios de pago

Al realizar un alquiler se indica el medio de pago con el que se abona. Cada alquiler puede abonarse con un medio distinto. Los medios disponibles son:

* **Efectivo**: no modifica el importe.
* **Tarjeta de crédito**: aplica un recargo del 10 %.
* **Billetera virtual**: aplica un descuento del 5 %.

## 📝 Alquileres

Un alquiler se realiza para un usuario, un vehículo, una cantidad de minutos y un medio de pago.

El alquiler registra:

* usuario;
* vehículo;
* minutos;
* importe total;
* comprobante.

Al realizar el alquiler se consume la batería del vehículo (si corresponde) en la cantidad que corresponda.

El historial de alquileres se conserva asociado al usuario.

Si se solicita el historial de un usuario que no posee alquileres, se debe lanzar una `UsuarioSinAlquileresException`.

El sistema debe permitir consultar la **cantidad total de alquileres realizados** en toda la ciudad.

Si un alquiler no puede realizarse por alguna de las situaciones excepcionales descritas más abajo, el sistema debe quedar exactamente como estaba antes de intentarlo: no se registra nada en el historial del usuario, no se consume batería, no se numera ningún comprobante, no se marca el vehículo y no se cuenta como alquiler realizado.

## 💰 Cálculo del importe

El importe de un alquiler se calcula en el siguiente orden:

1. **Importe base** según el tipo de vehículo:
   * Bicicleta Común: tarifa por minuto × minutos.
   * Bicicleta Eléctrica: tarifa por minuto × minutos + cargo fijo de desbloqueo.
   * Monopatín Eléctrico: tarifa por minuto × minutos facturables (mínimo 10).
2. **Descuento del plan** del usuario, aplicado sobre el importe base.
3. **Ajuste del medio de pago**, aplicado sobre el importe ya descontado.
4. **Importe total**: el importe que corresponde al alquiler.

Los importes se expresan en pesos, pueden tener decimales y no se redondean.

## 📋 Procesamiento de solicitudes

Al cierre de la jornada, el sistema recibe una lista de solicitudes de alquiler (cada una con usuario, vehículo, minutos y medio de pago) y debe procesarlas todas en una sola operación, en el orden en que fueron recibidas.

* Las solicitudes que pueden realizarse quedan registradas como cualquier otro alquiler.
* Las solicitudes que no pueden realizarse por alguna de las situaciones excepcionales descritas más abajo se rechazan, y su rechazo no debe impedir el procesamiento de las solicitudes restantes.
* Al finalizar, el sistema debe informar la cantidad de alquileres realizados y, por cada solicitud rechazada, la solicitud y el motivo del rechazo (el mensaje de la excepción que lo originó).

## ⚠️ Situaciones excepcionales

El sistema debe utilizar excepciones no chequeadas para las siguientes situaciones inválidas:

* **`MinutosInvalidosException`**: al intentar realizar un alquiler con una cantidad de minutos negativa o cero.
* **`TarifaNegativaException`**: al intentar instanciar un vehículo con una tarifa por minuto menor que cero.
* **`UsuarioSinAlquileresException`**: al solicitar el historial de alquileres de un usuario que no posee ninguno.
* **`PlanNoAutorizadoException`**: al intentar asignar el plan Estudiantil a un usuario que no es estudiante. El plan del usuario no cambia.
* **`BateriaInsuficienteException`**: al intentar alquilar un vehículo eléctrico cuya batería disponible no alcanza para cubrir el consumo de los minutos solicitados.

Cada excepción debe informar un mensaje que describa la situación que la originó.

## 🏗️ Restricciones de diseño

* Debe ser posible incorporar nuevos tipos de vehículo sin modificar los existentes.
* Debe ser posible incorporar nuevos planes de usuario sin modificar los existentes.
* Debe ser posible incorporar nuevos medios de pago sin modificar los existentes.
* Debe existir una separación clara entre usuarios, planes, vehículos, medios de pago y alquileres.
