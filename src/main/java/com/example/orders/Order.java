package com.example.orders;
import java.time.Instant;
import java.math.BigDecimal;
public record Order(long id, String product, BigDecimal amount, String status, Instant createdAt) {}
