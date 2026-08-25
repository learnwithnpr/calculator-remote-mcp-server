# Calculator Remote MCP Server — Streamable HTTP

Localhost MCP server using **Streamable HTTP** (not STDIO). Claude / MCP Inspector connect over HTTP to `http://localhost:3001/mcp`.

## Tools

- `add`
- `subtract`
- `multiply`
- `divide`

## Build

```bash
mvn clean package
```

## Run

```bash
java -jar target/calculator-remote-mcp-server-1.0.0.jar
```

Or:

```bash
mvn spring-boot:run
```

Server starts on **http://localhost:3001** with MCP endpoint **`/mcp`**.

## Test with MCP Inspector

```bash
npx @modelcontextprotocol/inspector http://localhost:3001/mcp
```

Select **Streamable HTTP** transport.

## Claude Desktop config

Claude Desktop’s `claude_desktop_config.json` only accepts **stdio** servers (`command` + `args`).  
For a localhost HTTP MCP server, bridge it with `mcp-remote`:

```json
{
  "mcpServers": {
    "calculator-remote": {
      "command": "npx",
      "args": [
        "-y",
        "mcp-remote",
        "http://127.0.0.1:3001/mcp",
        "--transport",
        "http-only"
      ]
    }
  }
}
```

Start this Java process **before** opening Claude. `mcp-remote` connects Claude (stdio) → your HTTP server.

Alternative: Settings → Connectors → Add custom connector (may not work for plain `http://localhost`).

## Quick curl smoke test

```bash
curl -s -X POST http://localhost:3001/mcp \
  -H "Content-Type: application/json" \
  -H "Accept: application/json, text/event-stream" \
  -d '{"jsonrpc":"2.0","id":1,"method":"initialize","params":{"protocolVersion":"2024-11-05","capabilities":{},"clientInfo":{"name":"curl","version":"1.0"}}}'
```

## STDIO vs Remote

| | STDIO (`calculator-mcp-server`) | Remote (this project) |
|---|---|---|
| Transport | stdin/stdout | HTTP Streamable |
| Process | Claude launches JAR | You start server yourself |
| Endpoint | N/A | `http://localhost:3001/mcp` |
| Good for | Local desktop tools | Multi-client / remote-style testing |
