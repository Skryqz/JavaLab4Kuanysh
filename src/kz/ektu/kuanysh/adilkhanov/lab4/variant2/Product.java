package kz.ektu.kuanysh.adilkhanov.lab4.variant2;

public class Product {
    private int id;
    private String name;
    private double price;
    private int quantity;

    public Product(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }

    // Общая стоимость товара = цена * количество
    public double getTotalPrice() {
        return price * quantity;
    }

    @Override
    public String toString() {
        return String.format("#%d %-8s цена: %7.0f тг, кол-во: %2d, общая стоимость: %7.0f тг",
                id, name, price, quantity, getTotalPrice());
    }
}
