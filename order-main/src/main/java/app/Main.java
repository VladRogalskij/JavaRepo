package app;

import com.github.javafaker.Faker;
import model.Clothing;
import model.Electronics;
import model.Product;
import processing.OrderProcessor;
import storage.OrderRepository;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main
{
    public static void main(String[] args)
    {
        // Створюємо репозиторій (Спільний ресурс)
        OrderRepository repository = new OrderRepository();

        // Створюємо пул потоків 4
        ExecutorService executor = Executors.newFixedThreadPool(4);

        // Faker для генерації даних
        Faker faker = new Faker();

        System.out.println("--- Starting Order Processing System ---\n");

        // Генеруємо 10 замовлень
        for (int i = 0; i < 10; i++)
        {
            // Випадково вибираємо тип товару
            Product product;
            if (i % 2 == 0)
            {
                product = Electronics.builder()
                        .id(i)
                        .name(faker.commerce().productName()) // Faker генерує назву
                        .price(Double.parseDouble(faker.commerce().price().replace(",", "."))) // Faker генерує ціну
                        .brand(faker.company().name())
                        .warrantyPeriod(24)
                        .build();
            }
            else
            {
                product = Clothing.builder()
                        .id(i)
                        .name(faker.commerce().productName())
                        .price(Double.parseDouble(faker.commerce().price().replace(",", ".")))
                        .size("L")
                        .material(faker.commerce().material())
                        .build();
            }

            executor.submit(() ->
            {
                try
                {
                    OrderProcessor<Product> processor = new OrderProcessor<>(product);

                    // Обробка (імітація перевірки)
                    processor.process();

                    // Збереження
                    repository.add(product);
                }
                catch (Exception e)
                {
                    System.err.println("Error processing order: " + e.getMessage());
                }
            });
        }

        // Завершуємо прийом нових задач
        executor.shutdown();
        try
        {
            // Чекаємо 5 секунд, поки всі потоки допрацюють
            if (!executor.awaitTermination(5, TimeUnit.SECONDS))
            {
                // Завершуємо роботу потоків
                executor.shutdownNow();
            }
        }
        catch (InterruptedException e)
        {
            executor.shutdownNow();
        }

        System.out.println("\n--- All orders processed. Final Report: ---");

        // Method Reference (посилання на метод System.out.println)
        repository.getAll().forEach(System.out::println);
    }
}