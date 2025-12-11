package Pr2;

import java.util.List;

public abstract class TransactionReportGenerator
{

    public static void printBalanceReport(double totalBalance)
    {
        System.out.println("Загальний баланс: " + totalBalance);
    }

    public static void printTransactionsCountByMonth(String monthYear, int count)
    {
        System.out.println("Кількість транзакцій за " + monthYear + ": " + count);
    }

    public static void printTopExpensesReport(List<Transaction> topExpenses)
    {
        System.out.println("10 найбільших витрат:");
        for (Transaction t : topExpenses)
        {
            System.out.println(t.getDescription() + ": " + t.getAmount());
        }
    }

    public static void printExpenseGraph(List<Transaction> transactions)
    {
        System.out.println("Текстовий звіт витрат:");
        for (Transaction t : transactions)
        {
            if (t.getAmount() < 0)
            {
                int stars = (int) (Math.abs(t.getAmount()) / 1000);
                System.out.print(t.getDescription() + " ");
                for (int i = 0; i < stars; i++)
                {
                    System.out.print("*");
                }
                System.out.println();
            }
        }
    }
}