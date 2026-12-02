package dev.princ09.inventoryservice;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/stock")
public class InventoryController {
  private final Stock stock; public InventoryController(Stock s) { this.stock = s; }
  @GetMapping("/{sku}") public Map<String, Object> get(@PathVariable String sku) { return Map.of("sku", sku, "available", stock.available(sku)); }
  @PostMapping("/{sku}/reserve") public ResponseEntity<Map<String, Object>> reserve(@PathVariable String sku, @RequestParam int qty) {
    boolean ok = stock.reserve(sku, qty);
    return ResponseEntity.status(ok ? 200 : 409).body(Map.of("sku", sku, "reserved", ok));
  }
}
