package com.project.ordermanagementsystem;

import com.project.ordermanagementsystem.entity.Product;
import com.project.ordermanagementsystem.entity.ProductStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class ProductTest {

    private Product product;

    @BeforeEach
    void setUp() {
        product = new Product("P001","Laptop", BigDecimal.valueOf(20.2),10);
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(longs = {-1,-500})
    @DisplayName("Constructor tu choi gia khong hop le")
    void shouldRefuseWhenPriceIsNotValid(Long price){

        BigDecimal value = (price == null) ? null : BigDecimal.valueOf(price);

        assertThrows(IllegalArgumentException.class, () -> new Product("P001","Laptop", value, 10));
    }

    @Test
    @DisplayName("Cap nhat gia hop le")
    void shouldUpdatePrice(){
        product.changePrice(BigDecimal.valueOf(100));
        assertEquals(BigDecimal.valueOf(100), product.getPrice());
    }

    @ParameterizedTest
    @ValueSource(longs = {0,-1,-100})
    @NullSource
    @DisplayName("Cap nhat gia null hoac am")
    void shouldNotUpdatePriceWhenNullOrNegative(Long price){

        BigDecimal value = (price == null) ? null : BigDecimal.valueOf(price);

        assertThrows(IllegalArgumentException.class, () -> product.changePrice(value));
    }

    @ParameterizedTest
    @ValueSource(ints = {10,100})
    @DisplayName("Tang ton kho hop le")
    void shouldIncreaseStockWhenStockIsValid(int increaseQuantity){
        int expectStock = increaseQuantity + product.getStock();

        product.increaseStock(increaseQuantity);

        assertEquals(expectStock, product.getStock());
    }

    @ParameterizedTest
    @ValueSource(ints = {5, 10})
    @DisplayName("Giam ton kho hop le")
    void shouldDecreaseStockWhenStockIsValid(int decreaseQuantity){
        int expectStock = product.getStock() - decreaseQuantity;

        product.decreaseStock(decreaseQuantity);

        assertEquals(expectStock, product.getStock());
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -5})
    @DisplayName("Tu choi tang ton kho bang so 0 hoac am")
    void shouldRejectStockIncreaseStockWhenQuantityIsEqualZeroOrNegative(int increaseQuantity){
        assertThrows(IllegalArgumentException.class, () -> product.increaseStock(increaseQuantity));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -5, 11})
    @DisplayName("Tu choi giam ton kho bang so 0 hoac am hoac lon hon stock hien co")
    void shouldRejectStocDecreaseStocktWhenQuantityIsEqualZeroOrNegativeOrLargerThanCurrentStock(int decreaseQuantity){
        assertThrows(IllegalArgumentException.class, () -> product.decreaseStock(decreaseQuantity));
    }

    @Test
    @DisplayName("Deactivate Product")
    void shouldDeactivateProduct(){
        product.deactivate();

        assertEquals(ProductStatus.INACTIVE, product.getStatus());
    }

    @Test
    @DisplayName("Activate Product again")
    void shouldActivateProduct(){
        product.deactivate();
        if(product.getStatus().equals(ProductStatus.INACTIVE)){
            product.activate();
        }
        assertEquals(ProductStatus.ACTIVE, product.getStatus());
    }

    @ParameterizedTest
    @ValueSource(ints = {-1,-99999999})
    @DisplayName("Constructor khong chap nhan Stock am")
    void shouldRejectNegativeStockQuantityByConstructor(int stockQuantity){
        assertThrows(IllegalArgumentException.class, () -> new Product("TEST01", "NEGATIVE STOCK", BigDecimal.ONE, stockQuantity));
    }
}
