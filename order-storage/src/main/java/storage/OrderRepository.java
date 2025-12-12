package storage;

import model.Product;
import java.util.ArrayList;
import java.util.List;

public class OrderRepository
{
    // Список для зберігання товарів
    private final List<Product> orders = new ArrayList<>();

    // Метод додавання.
    // synchronized гарантує, що сюди зайде тільки один потік одночасно
    public synchronized void add(Product product)
    {
        orders.add(product);
        System.out.println("Saved to DB: " + product);
    }

    // Метод отримання всіх записів
    public synchronized List<Product> getAll()
    {
        // Повертаємо копію списку, щоб захистити оригінал
        return new ArrayList<>(orders);
    }
}