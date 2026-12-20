package com.project.ordermanagementsystem.entity;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
public class Cart {
    private final String id;
    private final Customer owner;
    private List<CartItem> cartItems;

    public Cart(String id, Customer owner) {
        if(id==null || id.isEmpty())
            throw new IllegalStateException("Cart ID cannot be null or blank");
        if(owner == null)
            throw new IllegalStateException("Owner cannot be null");

        this.id = id;
        this.owner = owner;
        cartItems = new ArrayList<CartItem>();
    }

    public List<CartItem> getCartItems() {
        return List.copyOf(cartItems);
    }

    void addNewProduct(Product product, int quantity) {
        if(product == null)
            throw new IllegalArgumentException("Product cannot be null");
        if(quantity <= 0)
            throw new IllegalArgumentException("Quantity cannot be negative or zero");

        CartItem newCartItem = new CartItem(UUID.randomUUID(),product, quantity);

        cartItems.add(newCartItem);
    }

    void removeProduct(Product removeProduct) {
        if(removeProduct == null)
            throw new IllegalArgumentException("Product cannot be null");

        CartItem existingCartItem = findCartItemByID(removeProduct.getId());

        if(existingCartItem != null)
            cartItems.remove(existingCartItem);
        else
            throw new IllegalStateException("Cart Item cannot be found");
    }

    void increaseProductQuantity(Product product, int quantity) {
        if(product == null)
            throw new IllegalArgumentException("Product cannot be null");

        CartItem existingCartItem = findCartItemByID(product.getId());

        if(existingCartItem != null)
            existingCartItem.increaseQuantity(quantity);
        else
            throw new IllegalStateException("Product cannot be found");
    }

    void decreaseProductQuantity(Product product, int quantity) {
        if(product == null)
            throw new IllegalArgumentException("Product cannot be null");

        CartItem existingCartItem = findCartItemByID(product.getId());

        if(existingCartItem != null)
            if(existingCartItem.getQuantity() != quantity)  existingCartItem.decreaseQuantity(quantity);
            else removeProduct(product);
        else throw new IllegalStateException("Product cannot be found");
    }

    private CartItem findCartItemByID(String id) {
        for(CartItem cartItem : cartItems) {
            if (cartItem.getId().equals(id)){
                return cartItem;
            }
        }
        return null;
    }
}
