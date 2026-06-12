# Diseño y Documentación de una API de Gestión de Productos

Una empresa de comercio electrónico necesita una API para gestionar su catálogo de productos. La API debe permitir la creación, lectura, actualización y eliminación de productos. Cada producto tiene un nombre, precio, stock y categoría. La API debe documentarse utilizando Swagger/OpenAPI para definir endpoints, modelos de datos y ejemplos de solicitud/respuesta.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Diseño de APIs |
| **Nivel** | junior-l2 |
| **Tipo** | mixed |
| **Tiempo estimado** | 4-5 horas |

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

### Fase 1: Definición de la API

**Objetivo:** Definir los endpoints necesarios para gestionar los productos.

**Tiempo estimado:** 1 hora

**Instrucciones:**

- Identifica los endpoints necesarios para crear, leer, actualizar y eliminar productos.
- Define los modelos de datos para los productos, incluyendo atributos como nombre, precio, stock y categoría.
- Considera las validaciones necesarias para los atributos de los productos (por ejemplo, no permitir nombres duplicados o precios negativos).

**Entregable:** Definición de los endpoints y modelos de datos en Swagger/OpenAPI.

<details>
<summary>Pistas de conocimiento</summary>

- Piensa en los verbos HTTP adecuados para cada operación (POST, GET, PUT, DELETE).
- Reflexiona sobre las validaciones que deben aplicarse a los datos de entrada.

</details>

### Fase 2: Documentación de la API

**Objetivo:** Documentar la API utilizando Swagger/OpenAPI.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Documenta cada endpoint definido en la fase anterior, incluyendo los modelos de datos y ejemplos de solicitud/respuesta.
- Asegúrate de que la documentación sea clara y concisa, y que incluya todos los detalles necesarios para que un desarrollador pueda utilizar la API sin problemas.

**Entregable:** Documentación completa de la API en Swagger/OpenAPI.

<details>
<summary>Pistas de conocimiento</summary>

- Utiliza ejemplos de solicitud/respuesta para ilustrar el uso de cada endpoint.
- Asegúrate de que la documentación incluya todos los detalles necesarios para que un desarrollador pueda utilizar la API sin problemas.

</details>

### Fase 3: Prueba y Validación

**Objetivo:** Probar y validar la API para asegurar que cumple con los requisitos.

**Tiempo estimado:** 1 hora

**Instrucciones:**

- Crea pruebas para validar que la API funciona según lo esperado.
- Asegúrate de que la API maneja correctamente los casos de error y las validaciones definidas en la fase 1.

**Entregable:** Pruebas que validen el funcionamiento de la API y su manejo de errores y validaciones.

<details>
<summary>Pistas de conocimiento</summary>

- Piensa en los diferentes escenarios que podrías encontrar al utilizar la API (por ejemplo, productos con nombres duplicados o precios negativos).
- Asegúrate de que la API maneja correctamente estos escenarios.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué es un endpoint en el contexto de una API?
- **paraQueSirve**: ¿Para qué sirve documentar una API utilizando Swagger/OpenAPI?
- **comoSeUsa**: ¿Cómo se utiliza Swagger/OpenAPI para definir modelos de datos y ejemplos de solicitud/respuesta?
- **erroresComunes**: ¿Qué errores comunes pueden ocurrir al diseñar y documentar una API?
- **queDecisionesImplica**: ¿Qué decisiones implica el diseño y la documentación de una API?

## Criterios de Evaluacion

- Definición clara de endpoints y modelos de datos.
- Documentación completa y concisa utilizando Swagger/OpenAPI.
- Pruebas que validen el funcionamiento de la API y su manejo de errores y validaciones.

---

*Reto generado automaticamente por Challenge Generator - Pragma*
