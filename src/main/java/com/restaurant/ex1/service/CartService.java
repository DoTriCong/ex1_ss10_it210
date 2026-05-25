package com.restaurant.ex1.service;

import com.restaurant.ex1.dto.CartRequest;
import com.restaurant.ex1.entity.CartItem;
import com.restaurant.ex1.repository.CartRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class CartService {

    private final CartRepository repository;

    public CartService(CartRepository repository) {
        this.repository = repository;
    }

    // ADD PRODUCT
    public CartItem addToCart(CartRequest request) {

        log.info(
                "Request thêm sản phẩm vào giỏ: userId={}, productId={}, quantity={}",
                request.getUserId(),
                request.getProductId(),
                request.getQuantity()
        );

        if (request.getQuantity() <= 0) {

            log.warn(
                    "Quantity không hợp lệ: {}",
                    request.getQuantity()
            );

            throw new RuntimeException(
                    "Quantity phải lớn hơn 0"
            );
        }

        Optional<CartItem> optionalCart =
                repository.findByUserIdAndProductId(
                        request.getUserId(),
                        request.getProductId()
                );

        CartItem cartItem;

        if (optionalCart.isPresent()) {

            cartItem = optionalCart.get();

            cartItem.setQuantity(
                    cartItem.getQuantity()
                            + request.getQuantity()
            );

            log.info(
                    "Cộng dồn số lượng sản phẩm {} cho user {}",
                    request.getProductId(),
                    request.getUserId()
            );

        } else {

            cartItem = new CartItem();

            cartItem.setUserId(request.getUserId());

            cartItem.setProductId(request.getProductId());

            cartItem.setQuantity(request.getQuantity());

            log.info(
                    "Tạo mới sản phẩm {} trong giỏ hàng",
                    request.getProductId()
            );
        }

        return repository.save(cartItem);
    }

    // GET BY USER
    public List<CartItem> getCartByUser(String userId) {

        log.info(
                "Lấy giỏ hàng của user {}",
                userId
        );

        return repository.findByUserId(userId);
    }

    // GET ALL
    public List<CartItem> getAll() {

        log.info("Lấy toàn bộ giỏ hàng");

        return repository.findAll();
    }

    // DELETE
    public void deleteCart(Long id) {

        log.info(
                "Xóa cart item id={}",
                id
        );

        repository.deleteById(id);
    }
}