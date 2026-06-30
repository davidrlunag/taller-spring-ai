# Spring AI Travel Advisor - Anthropic Basico

Proyecto minimo para un taller de Spring Boot y Spring AI. Esta rama solo llama al LLM y devuelve la respuesta a una pregunta del usuario: sin RAG, sin APIs externas, sin tool calling y sin mocks.

## Ramas sugeridas para el taller

- `codex/base-spring-boot`: proyecto base generado con Spring Boot.
- `codex/anthropic-chatbot`: chatbot con Anthropic y API de reportes.
- `codex/anthropic-sse-support`: Anthropic consumido como stream/SSE.
- `codex/anthropic-basic-llm`: llamada minima al LLM.
- `codex/anthropic-rag-simple`: Anthropic + documentos locales.
- `codex/anthropic-rag-external-api`: Anthropic + API externo de conocimiento.
- `codex/anthropic-tool-calling`: Anthropic decide que tools consultar.
- `codex/anthropic-response-evaluation`: evaluacion deterministica y evaluacion LLM opcional.

## Ejecutar

Configura Anthropic:

```powershell
$env:ANTHROPIC_BASE_URL="http://localhost:8082"
$env:ANTHROPIC_API_KEY="freecc"
$env:ANTHROPIC_MODEL="claude-haiku-4-5"
```

Si Maven falla con `PKIX path building failed` al descargar dependencias, en Windows puedes ejecutar antes:

```powershell
$env:JAVA_TOOL_OPTIONS="-Djavax.net.ssl.trustStoreType=Windows-ROOT"
```

Arranca la aplicacion:

```powershell
.\mvnw.cmd spring-boot:run
```

Prueba el endpoint basico:

```powershell
curl -X POST http://localhost:8080/api/chat `
  -H "Content-Type: application/json" `
  -d "{\"question\":\"Responde en una frase: esta funcionando la conexion con el LLM?\"}"
```

La respuesta tiene esta forma:

```json
{
  "provider": "anthropic",
  "question": "Responde en una frase: esta funcionando la conexion con el LLM?",
  "answer": "Si, la conexion con el LLM esta funcionando correctamente."
}
```
