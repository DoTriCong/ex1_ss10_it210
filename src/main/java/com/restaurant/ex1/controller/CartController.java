package com.restaurant.ex1.controller;

import com.restaurant.ex1.dto.CartRequest;
import com.restaurant.ex1.entity.CartItem;
import com.restaurant.ex1.service.CartService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@Slf4j
public class CartController {

    private final CartService service;

    public CartController(CartService service) {
        this.service = service;
    }

    // ADD TO CART
    @PostMapping("/add")
    public ResponseEntity<?> addToCart(
            @Valid @RequestBody CartRequest request
    ) {
        log.info(
                "API thêm vào giỏ được gọi: userId={}",
                request.getUserId()
        );

        CartItem cartItem =
                service.addToCart(request);

        return new ResponseEntity<>(
                cartItem,
                HttpStatus.CREATED
        );
    }

    // GET CART BY USER
    @GetMapping("/{userId}")
    public ResponseEntity<List<CartItem>> getCart(
            @PathVariable String userId
    ) {

        return ResponseEntity.ok(
                service.getCartByUser(userId)
        );
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<List<CartItem>> getAll() {

        return ResponseEntity.ok(
                service.getAll()
        );
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(
            @PathVariable Long id
    ) {

        service.deleteCart(id);

        return ResponseEntity.noContent().build();
    }
}