package dev.princ09.orderservice;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
@Component
public class InventoryClient {
  private final RestTemplate rest; public InventoryClient(RestTemplate r) { this.rest = r; }
  /** true = reserved, false = out of stock. Throws InventoryUnavailable if the service is down (caller decides). */
  public boolean reserve(String sku, int qty) {
    try { rest.postForObject("http://inventory-service/stock/" + sku + "/reserve?qty=" + qty, null, String.class); return true; }
    catch (HttpClientErrorException e) { if (e.getStatusCode() == HttpStatus.CONFLICT) return false; throw e; }
    catch (RestClientException e) { throw new InventoryUnavailable(e); }
  }
  public static class InventoryUnavailable extends RuntimeException { public InventoryUnavailable(Throwable c) { super("inventory-service unavailable", c); } }
}
