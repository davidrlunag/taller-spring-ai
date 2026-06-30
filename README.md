# Spring AI Travel Advisor - Router por Dificultad

Proyecto minimo para un taller de Spring Boot y Spring AI. Esta rama muestra como Spring Boot puede decidir que proveedor usar segun la dificultad de la pregunta: OpenAI para preguntas simples o medias, Anthropic para preguntas complejas.

## Ramas sugeridas para el taller

- `codex/base-spring-boot`: proyecto base generado con Spring Boot.
- `codex/anthropic-basic-llm`: llamada minima al LLM.
- `codex/model-router-difficulty`: router que elige OpenAI o Anthropic segun dificultad.
- `codex/anthropic-rag-simple`: Anthropic + documentos locales.
- `codex/anthropic-rag-external-api`: Anthropic + API externo de conocimiento.
- `codex/anthropic-tool-calling`: Anthropic decide que tools consultar.
- `codex/anthropic-response-evaluation`: evaluacion deterministica y evaluacion LLM opcional.

## Ejecutar

Configura las llaves que tengas disponibles:

```powershell
$env:ANTHROPIC_BASE_URL="http://localhost:8082"
$env:ANTHROPIC_API_KEY="freecc"
$env:ANTHROPIC_MODEL="claude-haiku-4-5"

$env:OPENAI_API_KEY="tu_openai_api_key"
$env:OPENAI_MODEL="gpt-4.1-mini"
```

Si no tienes OpenAI configurado, el router igual clasifica la pregunta, pero hace fallback a Anthropic cuando la ruta elegida era OpenAI.

Si Maven falla con `PKIX path building failed` al descargar dependencias, en Windows puedes ejecutar antes:

```powershell
$env:JAVA_TOOL_OPTIONS="-Djavax.net.ssl.trustStoreType=Windows-ROOT"
```

Arranca la aplicacion:

```powershell
.\mvnw.cmd spring-boot:run
```

Pregunta simple, normalmente selecciona OpenAI:

```powershell
curl -X POST http://localhost:8080/api/chat `
  -H "Content-Type: application/json" `
  -d "{\"question\":\"Que es Spring AI?\"}"
```

Pregunta compleja, normalmente selecciona Anthropic:

```powershell
curl -X POST http://localhost:8080/api/chat `
  -H "Content-Type: application/json" `
  -d "{\"question\":\"Analiza la arquitectura de una aplicacion Spring Boot que decide entre dos proveedores LLM, explica pros y contras y riesgos operativos.\"}"
```

La respuesta incluye la decision del router:

```json
{
  "provider": "anthropic",
  "selectedProvider": "anthropic",
  "difficulty": "HARD",
  "routingReason": "Pregunta compleja: se envia a Anthropic para razonamiento mas cuidadoso.",
  "fallbackReason": "",
  "question": "...",
  "answer": "..."
}
```
