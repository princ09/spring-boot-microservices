package dev.princ09.inventoryservice;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
class StockTest {
  @Test void reservesAndNeverGoesNegative() { Stock s = new Stock(); assertTrue(s.reserve("monitor", 2)); assertFalse(s.reserve("monitor", 1)); assertEquals(0, s.available("monitor")); }
  @Test void unknownSkuAndBadQty() { Stock s = new Stock(); assertFalse(s.reserve("nope", 1)); assertThrows(IllegalArgumentException.class, () -> s.reserve("mouse", 0)); }
}
