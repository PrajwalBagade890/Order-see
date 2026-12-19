package com.example.orders;
import java.time.Duration;
import java.time.Instant;
import java.math.BigDecimal;
import org.springframework.stereotype.Component;
import org.springframework.http.MediaType;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.web.reactive.function.server.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
@Component
public class OrderHandler {
 public Flux<ServerSentEvent<Order>> events() {
  String[] products = {"Laptop", "Keyboard", "Mouse", "Monitor"};
  return Flux.interval(Duration.ofMillis(200))
   .onBackpressureDrop()
   .map(tick -> {
    long id = tick + 1;
    Order order = new Order(id, products[(int)(tick % products.length)], BigDecimal.valueOf(499 + (tick % 4)*500), "CREATED", Instant.now());
    return ServerSentEvent.<Order>builder(order).id(Long.toString(id)).event("order-created").build();
   });
 }
 public Mono<ServerResponse> stream(ServerRequest request) {
  return ServerResponse.ok().contentType(MediaType.TEXT_EVENT_STREAM)
   .header("Cache-Control", "no-cache").body(events(), ServerSentEvent.class);
 }
}
