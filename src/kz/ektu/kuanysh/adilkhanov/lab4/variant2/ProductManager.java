package kz.ektu.kuanysh.adilkhanov.lab4.variant2;

import java.util.ArrayList;
import java.util.List;

public class ProductManager {
    private static Product[] products;

    // Поиск товара по названию (без учёта регистра)
    public static Product findProductByName(String name) {
        for (Product p : products) {
            if (p.getName().equalsIgnoreCase(name)) {
                return p;
            }
        }
        return null;
    }

    // Список товаров с ценой выше заданного значения
    public static List<Product> getProductsWithPriceAbove(double threshold) {
        List<Product> result = new ArrayList<>();
        for (Product p : products) {
            if (p.getPrice() > threshold) {
                result.add(p);
            }
        }
        return result;
    }

    // Сортировка товаров по цене в порядке убывания (сортировка выбором)
    public static void sortProductsByPrice() {
        for (int i = 0; i < products.length - 1; i++) {
            int maxIndex = i;
            for (int j = i + 1; j < products.length; j++) {
                if (products[j].getPrice() > products[maxIndex].getPrice()) {
                    maxIndex = j;
                }
            }
            Product tmp = products[i];
            products[i] = products[maxIndex];
            products[maxIndex] = tmp;
        }
    }

    private static void printAll() {
        for (Product p : products) {
            System.out.println(p);
        }
    }

    public static void main(String[] args) {
        products = new Product[] {
                new Product(1, "Мышь", 8500, 10),
                new Product(2, "Ноутбук", 350000, 2),
                new Product(3, "Монитор", 95000, 3)
        };

        System.out.println("=== Список товаров ===");
        printAll();

        System.out.println();
        System.out.println("=== Поиск товара по названию ===");
        String searchName = "Монитор";
        Product found = findProductByName(searchName);
        System.out.println("Ищем \"" + searchName + "\": " + (found != null ? found : "не найден"));
        String missing = "Клавиатура";
        Product notFound = findProductByName(missing);
        System.out.println("Ищем \"" + missing + "\": " + (notFound != null ? notFound : "не найден"));

        System.out.println();
        double threshold = 50000;
        System.out.println("=== Товары с ценой выше " + (int) threshold + " тг ===");
        for (Product p : getProductsWithPriceAbove(threshold)) {
            System.out.println(p);
        }

        System.out.println();
        System.out.println("=== Товары, отсортированные по цене (по убыванию) ===");
        sortProductsByPrice();
        printAll();
    }
}
