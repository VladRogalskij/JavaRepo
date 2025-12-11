import org.example.Calculator;
import org.example.InvalidInputException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CalculatorTest
{
    // Тест 1: Перевірка звичайного додавання
    @Test
    public void testAddition()
    {
        Calculator calc = new Calculator();
        double res = calc.add(10.0, 5.0);
        Assertions.assertEquals(15.0, res);
    }

    // Тест 2: Перевірка віднімання
    @Test
    public void testSubtraction()
    {
        Calculator calc = new Calculator();
        double res = calc.subtract(10.0, 4.0);
        Assertions.assertEquals(6.0, res);
    }

    // Тест 3: Перевірка множення
    @Test
    public void testMultiplication()
    {
        Calculator calc = new Calculator();
        double res = calc.multiply(2.0, 3.0);
        Assertions.assertEquals(6.0, res);
    }

    // Тест 4: Перевірка звичайного ділення
    @Test
    public void testDivision()
    {
        Calculator calc = new Calculator();
        double res = calc.divide(10.0, 2.0);
        Assertions.assertEquals(5.0, res);
    }

    // Тест 5: Перевірка ділення на нуль
    @Test
    public void testDivideByZero()
    {
        Calculator calc = new Calculator();
        try
        {
            calc.divide(10.0, 0.0);
            Assertions.fail("Тест провалено: Очікувалась помилка ArithmeticException");
        }
        catch (ArithmeticException e)
        {
            // Ми зловили помилку - значить все працює правильно
            // Тест пройдено успішно
        }
    }

    // Тест 6: Перевірка кореня
    @Test
    public void testSqrt()
    {
        Calculator calc = new Calculator();
        try
        {
            double res = calc.sqrt(16.0);
            Assertions.assertEquals(4.0, res);
        }
        catch (InvalidInputException e)
        {
            Assertions.fail("Помилка не повинна була виникнути тут");
        }
    }

    // Тест 7: Перевірка кореня з мінусового числа
    @Test
    public void testSqrtNegative()
    {
        Calculator calc = new Calculator();
        try
        {
            calc.sqrt(-25.0);
            Assertions.fail("Тест провалено: Очікувалась помилка InvalidInputException");
        }
        catch (InvalidInputException e)
        {
            // Помилка спіймана - тест пройдено
        }
    }
}