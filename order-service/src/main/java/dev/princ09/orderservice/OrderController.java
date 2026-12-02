package dev.princ09.orderservice;
import java.util.Collection;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/orders")
public class OrderController {
  private final OrderService svc; public OrderController(OrderService s) { this.svc = s; }
  @PostMapping public OrderService.Order place(@RequestParam String sku, @RequestParam int qty) { return svc.place(sku, qty); }
  @GetMapping public Collection<OrderService.Order> list() { return svc.all(); }
}
