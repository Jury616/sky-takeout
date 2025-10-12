package com.sky.service;

import com.sky.dto.ShoppingCartDTO;
import com.sky.entity.ShoppingCart;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ShoppingCartService {
    /**
     * 添加购物车
     * @param shoppingCartDTO
     */
    void add(ShoppingCartDTO shoppingCartDTO);

    List<ShoppingCart> list();

    /**
     * 清空购物车
     */
    void cleanShoppingCart();

    void sub(ShoppingCartDTO shoppingCartDTO);
}
