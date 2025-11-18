package com.example.cartservice.controller;

import com.example.cartservice.model.Cart;
import com.example.cartservice.model.CartItem;
import com.example.cartservice.service.CartService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/cart")
@CrossOrigin(origins = "*")
public class CartController {

    private final CartService service;

    public CartController(CartService service) {
        this.service = service;
    }

    // GET /cart -> list all carts (or you can scope by user if extended)
    @GetMapping
    public List<Cart> all() { return service.getAllCarts(); }

    // POST /cart -> create cart (returns cart with id)
    @PostMapping
    public ResponseEntity<Cart> create() {
        Cart c = service.createCart();
        return ResponseEntity.created(URI.create("/cart/" + c.getId())).body(c);
    }

    // POST /cart/{cartId}/items -> add item to cart
    @PostMapping("/{cartId}/items")
    public ResponseEntity<Cart> addItem(@PathVariable Long cartId, @RequestBody CartItem item) {
        Cart updated = service.addItem(cartId, item);
        return ResponseEntity.ok(updated);
    }

    // DELETE /emptycart -> remove all cart items across all carts
    @DeleteMapping("/emptycart")
    public ResponseEntity<Void> emptyAll() {
        service.emptyAllCarts();
        return ResponseEntity.noContent().build();
    }

    // DELETE /cart/{cartId} -> delete cart
    @DeleteMapping("/{cartId}")
    public ResponseEntity<Void> deleteCart(@PathVariable Long cartId) {
        service.deleteCart(cartId);
        return ResponseEntity.noContent().build();
    }

    // DELETE /cart/items/{itemId} -> remove specific cart item
    @DeleteMapping("/items/{itemId}")
    public ResponseEntity<Void> removeItem(@PathVariable Long itemId) {
        service.removeItem(itemId);
        return ResponseEntity.noContent().build();
    }
}
