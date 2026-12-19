package com.example.orders;
import org.springframework.context.annotation.*;
import org.springframework.web.reactive.function.server.*;
@Configuration
public class OrderRouter {
 @Bean RouterFunction<ServerResponse> orderRoutes(OrderHandler handler) {
  return RouterFunctions.route(RequestPredicates.GET("/orders/stream"), handler::stream);
 }
}
