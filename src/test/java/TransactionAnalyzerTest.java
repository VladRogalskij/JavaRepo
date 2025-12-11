import Pr2.Transaction;
import Pr2.TransactionAnalyzer;
import Pr2.TransactionCSVReader;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TransactionAnalyzerTest {

    // Тест 1: Проверка чтения CSV
    @Test
    public void testCsvReading()
    {

        String filePath = "https://informer.com.ua/dut/java/pr2.csv";
        List<Transaction> transactions = TransactionCSVReader.readTransactions(filePath);

        // Проверяем, что список НЕ пустой.
        Assertions.assertFalse(transactions.isEmpty(), "Список транзакцій не повинен бути порожнім!");

        // Проверяем, что первая транзакция не null
        Assertions.assertNotNull(transactions.get(0));
    }

    // Тест 2: Проверка топ-10 расходов
    @Test
    public void testTopExpenses()
    {
        Transaction t1 = new Transaction("01-01-2024", -100.0, "medium");
        Transaction t2 = new Transaction("01-01-2024", -5000.0, "max");
        Transaction t3 = new Transaction("01-01-2024", -50.0, "min");

        List<Transaction> input = Arrays.asList(t1, t2, t3);

        List<Transaction> result = TransactionAnalyzer.findTopExpenses(input);
        //  -5000
        //  -100
        //  -50

        Assertions.assertEquals(-5000.0, result.get(0).getAmount());
        Assertions.assertEquals(-100.0, result.get(1).getAmount());
        Assertions.assertEquals(-50.0, result.get(2).getAmount());
    }

    // Тест 3: Максимальная трата за месяц
    @Test
    public void testMaxExpense()
    {
        Transaction t1 = new Transaction("10-01-2024", -200.0, "medium");
        Transaction t2 = new Transaction("20-01-2024", -1000.0, "max"); // Должен найти эту
        Transaction t3 = new Transaction("15-02-2024", -5000.0, "other"); // Эту игнорируем

        List<Transaction> input = new ArrayList<>();
        input.add(t1);
        input.add(t2);
        input.add(t3);

        Transaction max = TransactionAnalyzer.findMaxExpense(input, "01-2024");

        Assertions.assertEquals(-1000.0, max.getAmount());
        Assertions.assertEquals("max", max.getDescription());
    }
}