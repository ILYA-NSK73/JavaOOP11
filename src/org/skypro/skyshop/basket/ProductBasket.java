package org.skypro.skyshop.basket;
import org.skypro.skyshop.product.Product;
import java.util.*;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.util.Collection;

public class ProductBasket {
    private final Map<String, List<Product>> products = new HashMap<>();

    public void addProduct(Product product) {
        products.computeIfAbsent(product.getName(), k -> new LinkedList<>()).add(product);
    }

    public int getTotalPrice() {
        return products.values().stream()
                .flatMap(Collection::stream)
                .mapToInt(Product::getPrice)
                .sum();
    }

    public void printBasket() {
        if (products.isEmpty()) {
            System.out.println("В корзине пусто");
            return;
        }
        products.values().stream()
                .flatMap(Collection::stream)
                .forEach(product -> System.out.println(product));

        int total = getTotalPrice();
        long specialCount = getTotalPrice();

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

    private long getSpecialCount () {
        return products.values().stream()
                .flatMap(Collection::stream)
                .filter(Product::isSpecial)
                .count();
    }
}
