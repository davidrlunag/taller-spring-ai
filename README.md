# Spring AI Travel Advisor - Anthropic

Proyecto para un taller de Spring Boot y Spring AI. Esta rama muestra como conectar un chatbot a Anthropic Claude, obtener datos desde un API y pedirle al modelo una recomendacion basada en ese reporte.

## Ramas sugeridas para el taller

- `codex/base-spring-boot`: proyecto base generado con Spring Boot.
- `codex/openai-chatbot`: primer caso de uso con OpenAI.
- `codex/anthropic-chatbot`: el mismo caso de uso con Anthropic.

## Ejecutar

Configura tu llave de Anthropic:

```powershell
$env:ANTHROPIC_API_KEY="tu_api_key"
```

Si Maven falla con `PKIX path building failed` al descargar dependencias, en Windows puedes ejecutar antes:

```powershell
$env:JAVA_TOOL_OPTIONS="-Djavax.net.ssl.trustStoreType=Windows-ROOT"
```

Arranca la aplicacion:

```powershell
.\mvnw.cmd spring-boot:run
```

Prueba el chatbot:

```powershell
curl -X POST http://localhost:8080/api/recommendations `
  -H "Content-Type: application/json" `
  -d "{\"placeId\":\"poas-volcano\",\"travelerProfile\":\"familia con poco tiempo y ganas de naturaleza\"}"
```

Tambien puedes consultar el API simulado directamente:

```powershell
curl http://localhost:8080/mock-api/places/poas-volcano/report
```

Valores validos para `placeId`:

- `poas-volcano`
- `old-san-juan`
- `generic-mall`
