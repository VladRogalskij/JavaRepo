package Pr2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public abstract class TransactionCSVReader {

    public static List<Transaction> readTransactions(String filePath)
    {
        List<Transaction> transactions = new ArrayList<>();

        try
        {
            URL url = new URL(filePath);

            // Открываем поток чтения файла
            BufferedReader br = new BufferedReader(new InputStreamReader(url.openStream()));

            String line;

            // Считываем файл
            while ((line = br.readLine()) != null)
            {
                String[] values = line.split(",");

                // Создаем объект транзакции
                String date = values[0];
                double amount = Double.parseDouble(values[1]); // Превращаем текст "-450" в число -450.0
                String description = values[2];

                Transaction t = new Transaction(date, amount, description);

                // Добавляем в список
                transactions.add(t);
            }
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }

        return transactions;
    }
}