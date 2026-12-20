package com.project.ordermanagementsystem.entity;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
public class Cart {
    private final UUID id;
    private final Customer owner;
    private List<CartItem> cartItems;

    public Cart(Customer owner) {
        if(owner == null)
            throw new IllegalStateException("Owner cannot be null");
        id = UUID.randomUUID();
        this.owner = owner;
        cartItems = new ArrayList<CartItem>();
    }

    public List<CartItem> getCartItems() {
        return List.copyOf(cartItems);
    }

    public void addNewProduct(Product product, int quantity) {
        if(product == null)
            throw new IllegalArgumentException("Product cannot be null");
        if(quantity <= 0)
            throw new IllegalArgumentException("Quantity cannot be negative or zero");

        CartItem existingCartItem = findCartItemByProduct(product);
        CartItem newCartItem;

        if(existingCartItem == null) {
            newCartItem = new CartItem(product, quantity);
            cartItems.add(newCartItem);
        } else {
            increaseProductQuantity(product, quantity);
        }
    }

    public void removeProduct(Product removeProduct) {
        if(removeProduct == null)
            throw new IllegalArgumentException("Product cannot be null");

        CartItem existingCartItem = findCartItemByProduct(removeProduct);

        if(existingCartItem != null)
            cartItems.remove(existingCartItem);
        else
            throw new IllegalStateException("Cart Item cannot be found");
    }

    public void increaseProductQuantity(Product product, int quantity) {
        if(product == null)
            throw new IllegalArgumentException("Product cannot be null");

        CartItem existingCartItem = findCartItemByProduct(product);

        if(existingCartItem != null)
            existingCartItem.increaseQuantity(quantity);
        else
            throw new IllegalStateException("Product cannot be found");
    }

    public void decreaseProductQuantity(Product product, int quantity) {
        if(product == null)
            throw new IllegalArgumentException("Product cannot be null");

        CartItem existingCartItem = findCartItemByProduct(product);

        if(existingCartItem != null)
            if(existingCartItem.getQuantity() != quantity)  existingCartItem.decreaseQuantity(quantity);
            else removeProduct(product);
        else throw new IllegalStateException("Product cannot be found");
    }

    private CartItem findCartItemByProduct(Product product) {
        for(CartItem cartItem : cartItems) {
            if (cartItem.getProduct().getId().equals(id)){
                return cartItem;
            }
        }
        return null;
    }
}
