package org.skypro.skyshop.basket;
import org.skypro.skyshop.product.Product;
import java.util.*;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class ProductBasket {
    private final Map<String, List<Product>> products = new HashMap<>();

    public void addProduct(Product product) {
        products.computeIfAbsent(product.getName(), k -> new LinkedList<>()).add(product);
    }

    public int getTotalPrice() {
        int total = 0;
        for (List <Product> list  : products.values()) {
            for (Product product : list) {
                total += product.getPrice();
            }
        }
        return total;
    }

    public void printBasket() {
        if (products.isEmpty()) {
            System.out.println("В корзине пусто");
            return;
        }
        int total = 0;
        int specialCount = 0;
        for (List<Product> list : products.values()) {
            for (Product product : list) {
                System.out.println(product.toString());
                total += product.getPrice();
                if (product.isSpecial()) {
                    specialCount++;
                }
            }
        }
        System.out.println("Итого: " + total + " рублей");
        System.out.println("Специальных товаров : " + specialCount);
    }

    public boolean containsProduct(String name) {
        List<Product> list = products.get(name);
        return list != null && !list.isEmpty();
    }

    public void clear() {
       products.clear();
    }

    public List<Product> removeByName(String name) {
        List<Product> removed = products.remove(name);
        if (removed == null) {
            return new LinkedList<>();
        }
        return removed;
    }
}
