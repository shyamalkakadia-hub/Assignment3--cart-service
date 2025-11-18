package com.example.cartservice.service;

import com.example.cartservice.model.Cart;
import com.example.cartservice.model.CartItem;
import com.example.cartservice.repository.CartItemRepository;
import com.example.cartservice.repository.CartRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CartService {
    private final CartRepository cartRepo;
    private final CartItemRepository itemRepo;

    public CartService(CartRepository cartRepo, CartItemRepository itemRepo) {
        this.cartRepo = cartRepo;
        this.itemRepo = itemRepo;
    }

    public List<Cart> getAllCarts() { return cartRepo.findAll(); }

    public Optional<Cart> getCart(Long id) { return cartRepo.findById(id); }

    public Cart createCart() {
        Cart c = new Cart();
        return cartRepo.save(c);
    }

    public Cart addItem(Long cartId, CartItem item) {
        Cart cart = cartRepo.findById(cartId).orElseGet(() -> createCart());
        item.setCart(cart);
        cart.getItems().add(item);
        itemRepo.save(item);
        return cartRepo.save(cart);
    }

    public void deleteCart(Long cartId) { cartRepo.deleteById(cartId); }

    public void emptyAllCarts() {
        // delete all cart items (or all carts)
        itemRepo.deleteAll();
    }

    public void removeItem(Long itemId) { itemRepo.deleteById(itemId); }
}
