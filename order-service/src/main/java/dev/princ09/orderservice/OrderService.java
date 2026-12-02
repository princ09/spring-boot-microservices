package dev.princ09.orderservice;
import java.util.*;
import org.springframework.stereotype.Service;
@Service
public class OrderService {
  public static class Order {
    private final String id, sku, status; private final int qty;
    public Order(String id, String sku, int qty, String status) { this.id = id; this.sku = sku; this.qty = qty; this.status = status; }
    public String getId() { return id; } public String getSku() { return sku; } public int getQty() { return qty; } public String getStatus() { return status; }
  }
  private final InventoryClient inventory; private final Map<String, Order> orders = new LinkedHashMap<>();
  public OrderService(InventoryClient c) { this.inventory = c; }
  public synchronized Order place(String sku, int qty) {
    String id = "o" + (orders.size() + 1); String status;
    try { status = inventory.reserve(sku, qty) ? "CONFIRMED" : "REJECTED_OUT_OF_STOCK"; }
    catch (InventoryClient.InventoryUnavailable e) { status = "PENDING_RETRY"; }   // degrade gracefully instead of failing the request
    Order o = new Order(id, sku, qty, status); orders.put(id, o); return o;
  }
  public Collection<Order> all() { return orders.values(); }
}
