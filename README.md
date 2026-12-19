# Live Order Updates using Spring WebFlux SSE

## Requirements
Java 17 or newer, Maven 3.6.3+, internet for initial dependency download.

## Run
```bash
mvn clean test
mvn spring-boot:run
```
Open http://localhost:8080/ in your browser. The dashboard connects automatically. Connect and Disconnect buttons control the stream.

## API test
```bash
curl -N -H "Accept: text/event-stream" http://localhost:8080/orders/stream
```
On Windows PowerShell use `curl.exe` instead of `curl`. Press Ctrl+C to stop.

Example event:
```
id:1
event:order-created
data:{"id":1,"product":"Laptop","amount":499,"status":"CREATED","createdAt":"2026-01-01T00:00:00Z"}
```

## Implementation
- RouterFunction maps GET /orders/stream to OrderHandler.stream.
- OrderHandler.events returns Flux<ServerSentEvent<Order>> using Flux.interval.
- Each event has an ID, event name and JSON order payload; response uses text/event-stream.
- HTML uses the EventSource API and keeps the latest 50 rows.
- A 200 ms interval limits generation to five events per second per connection. onBackpressureDrop discards ticks when downstream demand is absent rather than accumulating an unbounded queue.
- Unit tests use virtual time to verify pacing and dropped ticks.

This is a simulation: each connection has its own sequence, and reconnecting starts a new sequence. No database or event replay is implemented.
