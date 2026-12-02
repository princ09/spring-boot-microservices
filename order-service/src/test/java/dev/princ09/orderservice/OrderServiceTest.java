package dev.princ09.orderservice;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
class OrderServiceTest {
  static class Fake extends InventoryClient { final int mode; Fake(int m) { super(null); mode = m; }
    @Override public boolean reserve(String s, int q) { if (mode == 2) throw new InventoryUnavailable(new RuntimeException()); return mode == 1; } }
  @Test void confirmed() { assertEquals("CONFIRMED", new OrderService(new Fake(1)).place("a", 1).getStatus()); }
  @Test void outOfStock() { assertEquals("REJECTED_OUT_OF_STOCK", new OrderService(new Fake(0)).place("a", 1).getStatus()); }
  @Test void inventoryDownDegradesToPendingRetry() { assertEquals("PENDING_RETRY", new OrderService(new Fake(2)).place("a", 1).getStatus()); }
}
