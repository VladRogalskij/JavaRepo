package eshop;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final List<Product> CATALOG = new ArrayList<>();
    private static final List<Order> ORDER_HISTORY = new ArrayList<>();

    private static Product getProductById(int id, List<Product> list ) {
        for (Product product : list) {
            if (product.getId() == id) {
                return product;
            }
        }
        return null;
    }

    private static void initializeCatalog() {
        Category electronics = new Category(1, "Електроніка");
        Category smartphones = new Category(2, "Смартфони");
        Category accessories = new Category(3, "Аксесуари");

        CATALOG.add(new Product(1, "Ноутбук", 19999.99, "Високопродуктивний ноутбук для роботи та ігор", electronics));
        CATALOG.add(new Product(2, "Смартфон", 12999.50, "Смартфон з великим екраном та високою автономністю", smartphones));
        CATALOG.add(new Product(3, "Навушники", 2499.00, "Бездротові навушники з шумозаглушенням", accessories));
        CATALOG.add(new Product(4, "Планшет", 8500.00, "Легкий планшет для роботи", electronics));
    }

    // (Задача 3)
    private static void searchProducts(Scanner scanner) {
        System.out.println("\n--- Пошук товарів ---");
        System.out.println("Введіть ключове слово (назву):");

        String query = scanner.nextLine().trim().toLowerCase();

        List<Product> results = new ArrayList<>();

        for (Product product : CATALOG) {
            boolean nameMatch = product.getName().toLowerCase().contains(query);
            boolean categoryNameMatch = product.getCategory().getName().toLowerCase().contains(query);

            if (nameMatch || categoryNameMatch) {
                results.add(product);
            }
        }

        System.out.println("\nЗнайдено товарів: " + results.size());
        if (results.isEmpty()) {
            System.out.println("На жаль, за вашим запитом нічого не знайдено.");
        } else {
            for (Product product : results ) {
                System.out.println(product);
            }
        }
    }

    public static void main(String[] args) {
        initializeCatalog();
        Scanner scanner = new Scanner(System.in);
        Cart cart = new Cart();

        while (true) {
            System.out.println(System.lineSeparator() + "Виберіть опцію:");
            System.out.println("1 - Переглянути список товарів");
            System.out.println("2 - Додати товар до кошика");
            System.out.println("3 - Переглянути кошик");
            System.out.println("4 - Видалити товар з кошика");
            System.out.println("5 - Зробити замовлення");
            System.out.println("6 - Переглянути історію замовлень");
            System.out.println("7 - Знайти товар");
            System.out.println("0 - Вийти");

            if (!scanner.hasNextInt()) {
                System.out.println("Некоректний вибір. Введіть число.");
                scanner.next();
                continue;
            }
            int choice = scanner.nextInt();
            scanner.nextLine(); // Очищення буфера

            switch (choice) {
                case 1: // Переглянути список товарів
                    System.out.println("\n--- Каталог товарів ---");
                    for (Product product : CATALOG ) {
                        System.out.println(product);
                    }
                    break;

                case 2: // Додати товар до кошика
                    System.out.println("Введіть ID товару для додавання до кошика:");
                    int addId = scanner.nextInt();
                    scanner.nextLine(); // Очищення буфера

                    // Упрощенный поиск по ID
                    Product productToAdd = getProductById(addId, CATALOG);

                    if (productToAdd != null) {
                        cart.addProduct(productToAdd);
                        System.out.println("Товар '" + productToAdd.getName() + "' додано до кошика.");
                    } else {
                        System.out.println("Товар з ID " + addId + " не знайдено.");
                    }
                    break;

                case 3: // Переглянути кошик
                    System.out.println(cart);
                    break;

                case 4: // Видалити товар з кошика (Задача 1)
                    System.out.println("Введіть ID товару для видалення з кошика:");
                    int removeId = scanner.nextInt();

                    boolean removed = false;
                    List<Product> productsInCart = cart.getProducts();

                    for (int i = productsInCart.size() - 1; i >= 0; i--) {
                        Product p = productsInCart.get(i);

                        if (p.getId() == removeId) {
                            productsInCart.remove(i);
                            removed = true;
                            break;
                        }
                    }
                    if (removed) {
                        System.out.println("Товар з ID " + removeId + " видалено з кошика.");
                    } else {
                        System.out.println("Товар з таким ID не знайдено у кошику.");
                    }
                    break;

                case 5: // Зробити замовлення
                    if (cart.getProducts().isEmpty()) {
                        System.out.println("Кошик порожній. Додайте товари перед оформленням.");
                    } else {
                        Order order = new Order(cart);
                        ORDER_HISTORY.add(order);

                        System.out.println("✅ Замовлення оформлено та збережено!");
                        System.out.println(order);

                        cart.clear();
                    }
                    break;

                case 6: // Переглянути історію замовлень
                    System.out.println("\n--- Історія замовлень ---");
                    if (ORDER_HISTORY.isEmpty()) {
                        System.out.println("Історія замовлень порожня.");
                    } else {
                        for(Order order : ORDER_HISTORY) {
                            System.out.println(order);
                        }
                    }
                    break;

                case 7: // Знайти товар
                    searchProducts(scanner);
                    break;

                case 0: // Вийти
                    System.out.println("Дякуємо, що використовували наш магазин!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Невідома опція. Спробуйте ще раз.");
            }
        }
    }
}