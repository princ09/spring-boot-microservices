package dev.princ09.inventoryservice;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Service;
/** In-memory stock with atomic reserve (never goes negative). */
@Service
public class Stock {
  private final Map<String, Integer> items = new ConcurrentHashMap<>(Map.of("keyboard", 5, "monitor", 2, "mouse", 10));
  public int available(String sku) { return items.getOrDefault(sku, 0); }
  public boolean reserve(String sku, int qty) {
    if (qty <= 0) throw new IllegalArgumentException("qty must be positive");
    boolean[] ok = {false};
    items.computeIfPresent(sku, (k, v) -> { if (v >= qty) { ok[0] = true; return v - qty; } return v; });
    return ok[0];
  }
}
