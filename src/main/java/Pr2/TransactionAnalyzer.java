package Pr2;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public abstract class TransactionAnalyzer
{
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public static double calculateTotalBalance(List<Transaction> transactions)
    {
        double balance = 0;
        for (Transaction t : transactions)
        {
            balance += t.getAmount();
        }
        return balance;
    }

    public static int countTransactionsByMonth(List<Transaction> transactions, String monthYear)
    {
        int count = 0;
        for (Transaction t : transactions)
        {
            LocalDate date = LocalDate.parse(t.getDate(), FORMATTER);
            String currentMonth = date.format(DateTimeFormatter.ofPattern("MM-yyyy"));
            if (currentMonth.equals(monthYear))
            {
                count++;
            }
        }
        return count;
    }

    public static List<Transaction> findTopExpenses(List<Transaction> transactions)
    {
        List<Transaction> expenses = new ArrayList<>();
        for (Transaction t : transactions)
        {
            if (t.getAmount() < 0)
            {
                expenses.add(t);
            }
        }
        expenses.sort(Comparator.comparingDouble(Transaction::getAmount));

        int size = Math.min(10, expenses.size());
        return expenses.subList(0, size);
    }

    // Самая большая трата за месяц
    public static Transaction findMaxExpense(List<Transaction> transactions, String monthYear)
    {
        Transaction maxExpense = null;

        for (Transaction t : transactions)
        {
            LocalDate date = LocalDate.parse(t.getDate(), FORMATTER);
            String currentMonth = date.format(DateTimeFormatter.ofPattern("MM-yyyy"));

            if (currentMonth.equals(monthYear) && t.getAmount() < 0)
            {
                if (maxExpense == null || t.getAmount() < maxExpense.getAmount())
                {
                    maxExpense = t;
                }
            }
        }
        return maxExpense;
    }

    // Самая маленькая трата за месяц
    public static Transaction findMinExpense(List<Transaction> transactions, String monthYear)
    {
        Transaction minExpense = null;

        for (Transaction t : transactions)
        {
            LocalDate date = LocalDate.parse(t.getDate(), FORMATTER);
            String currentMonth = date.format(DateTimeFormatter.ofPattern("MM-yyyy"));

            if (currentMonth.equals(monthYear) && t.getAmount() < 0)
            {
                if (minExpense == null || t.getAmount() > minExpense.getAmount())
                {
                    minExpense = t;
                }
            }
        }
        return minExpense;
    }
}