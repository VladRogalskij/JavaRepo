package processing;

import model.Product;

// T обмежений класом Product
public class OrderProcessor<T extends Product>
{
    private final T product;

    public OrderProcessor(T product)
    {
        this.product = product;
    }

    public void process()
    {
        // Якщо ціна <= 0, кидаємо помилку
        if (product.getPrice() <= 0)
        {
            throw new OrderException("Price must be positive! Invalid product: " + product.getName());
        }

        // Щоб бачити роботу потоків пізніше
        System.out.println("Processing order for: " + product.getName()
                + " [Price: " + product.getPrice() + "]"
                + " by thread: " + Thread.currentThread().getName());

        // Імітація важкої роботи (затримка)
        try
        {
            Thread.sleep(500);
        }
        catch (InterruptedException e)
        {
            Thread.currentThread().interrupt();
        }
    }

    public T getProduct()
    {
        return product;
    }
}