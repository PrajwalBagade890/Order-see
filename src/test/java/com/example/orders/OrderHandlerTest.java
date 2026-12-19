package com.example.orders;
import org.junit.jupiter.api.Test;
import reactor.test.StepVerifier;
import java.time.Duration;
import static org.junit.jupiter.api.Assertions.*;
class OrderHandlerTest {
 @Test void emitsFiveEventsPerSecond() {
  StepVerifier.withVirtualTime(() -> new OrderHandler().events())
   .expectSubscription().expectNoEvent(Duration.ofMillis(199))
   .thenAwait(Duration.ofMillis(1)).assertNext(e -> {assertEquals("1",e.id());assertEquals("order-created",e.event());assertNotNull(e.data());})
   .thenAwait(Duration.ofMillis(800)).expectNextCount(4).thenCancel().verify();
 }
 @Test void dropsTicksWhenDemandIsAbsent() {
  StepVerifier.withVirtualTime(() -> new OrderHandler().events(),0)
   .expectSubscription().thenAwait(Duration.ofSeconds(1)).thenRequest(1)
   .thenAwait(Duration.ofMillis(200)).assertNext(e -> assertEquals("6",e.id())).thenCancel().verify();
 }
}
