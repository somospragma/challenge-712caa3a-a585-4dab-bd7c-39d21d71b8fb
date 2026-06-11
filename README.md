# Implementación de un Sistema de Procesamiento de Eventos Reactivo

En el contexto de una plataforma de procesamiento de pagos en una institución financiera, debes implementar un sistema que maneje flujos de eventos provenientes de múltiples orígenes (por ejemplo, solicitudes de pago, confirmaciones de pago, notificaciones de fraude). El sistema debe ser resiliente, escalable y confiable, asegurando que los eventos se procesen de manera eficiente y sin pérdida de datos.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Programación Reactiva |
| **Nivel** | junior-l1 |
| **Tipo** | practical |
| **Tiempo estimado** | 8 horas |

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Obtener el proyecto base funcional enviando el Código Base a un asistente de IA, que lo analizará, corregirá errores y generará un ZIP listo para usar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Asegúrate de tener instalado para ejecutar el proyecto: Un IDE o editor de código.
- Copia todo el contenido del campo **Código Base** de este reto — incluyendo el texto de instrucciones que aparece al inicio.
- Abre un asistente de IA (Claude en claude.ai, ChatGPT o Gemini — se recomienda Claude), pega el contenido copiado en el chat y envíalo.
- El asistente analizará los archivos, corregirá errores y generará un archivo ZIP descargable. Descárgalo y extráelo en la carpeta donde quieras trabajar.
- Verifica que el proyecto arranca sin errores.

**Entregable:** El proyecto compila/arranca sin errores.

<details>
<summary>Pistas de conocimiento</summary>

- Copia el Código Base completo incluyendo el texto de instrucciones al inicio — esas instrucciones le indican al asistente exactamente qué hacer con los archivos.
- Si el asistente no genera el ZIP automáticamente al terminar el análisis, escríbele: "genera el ZIP ahora".
- Si el proyecto tiene errores al arrancar, comparte el mensaje de error con el mismo asistente para que lo corrija.

</details>

### Fase 1: Exploración del Dominio y Definición de Requisitos

**Objetivo:** Identificar los orígenes de eventos, los tipos de eventos y las reglas de procesamiento.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Enumera los posibles orígenes de eventos en el dominio de procesamiento de pagos.
- Define los tipos de eventos que pueden ocurrir y las reglas para procesarlos.
- Identifica las propiedades operativas críticas, como latencia, consistencia y escalabilidad.

**Entregable:** Documento de requisitos que describe los orígenes de eventos, tipos de eventos y reglas de procesamiento.

<details>
<summary>Pistas de conocimiento</summary>

- Considera la cardinalidad de los eventos y las dependencias entre ellos.
- Piensa en los modos de falla y cómo el sistema debe manejarlos.

</details>

### Fase 2: Implementación de la Capa de Ingesta de Eventos

**Objetivo:** Crear una capa que reciba y valide los eventos provenientes de los orígenes identificados.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Implementa una capa que reciba eventos de los orígenes identificados.
- Valida los eventos recibidos según las reglas definidas en la fase anterior.
- Asegura que la capa sea resiliente a errores y pueda manejar backpressure.

**Entregable:** Capa de ingesta de eventos que recibe, valida y maneja eventos de manera resiliente.

<details>
<summary>Pistas de conocimiento</summary>

- Utiliza operadores de Project Reactor para manejar flujos de eventos.
- Considera el uso de buffers y estrategias de backpressure.

</details>

### Fase 3: Implementación de la Capa de Procesamiento de Eventos

**Objetivo:** Crear una capa que procese los eventos validados y genere las respuestas apropiadas.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Implementa una capa que procese los eventos validados por la capa de ingesta.
- Genera las respuestas apropiadas según las reglas de procesamiento definidas.
- Asegura que la capa sea escalable y confiable.

**Entregable:** Capa de procesamiento de eventos que procesa eventos validados y genera respuestas.

<details>
<summary>Pistas de conocimiento</summary>

- Utiliza patrones de diseño reactivos para asegurar la escalabilidad y confiabilidad.
- Considera el uso de operadores avanzados de Project Reactor para optimizar el procesamiento.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué es la programación reactiva y por qué es importante en el contexto de procesamiento de eventos?
- **paraQueSirve**: ¿Para qué sirve la capa de ingesta de eventos en el sistema reactivo?
- **comoSeUsa**: ¿Cómo se usan los operadores de Project Reactor para manejar flujos de eventos?
- **erroresComunes**: ¿Cuáles son los errores comunes al implementar un sistema reactivo y cómo se pueden evitar?
- **queDecisionesImplica**: ¿Qué decisiones implica el diseño de un sistema reactivo en términos de resiliencia, escalabilidad y confiabilidad?

## Criterios de Evaluacion

- Identificación correcta de los orígenes y tipos de eventos.
- Implementación de una capa de ingesta resiliente y capaz de manejar backpressure.
- Implementación de una capa de procesamiento escalable y confiable.
- Uso adecuado de operadores de Project Reactor para manejar flujos de eventos.
- Consideración de errores comunes y estrategias para evitarlos.

---

*Reto generado automaticamente por Challenge Generator - Pragma*
