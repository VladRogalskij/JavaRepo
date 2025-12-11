package Pr2;

import java.util.List;

public class Main
{
    public static void main(String[] args)
    {
        String filePath = "https://informer.com.ua/dut/java/pr2.csv";
        List<Transaction> transactions = TransactionCSVReader.readTransactions(filePath);

        double balance = TransactionAnalyzer.calculateTotalBalance(transactions);
        TransactionReportGenerator.printBalanceReport(balance);

        String month = "01-2024";
        int count = TransactionAnalyzer.countTransactionsByMonth(transactions, month);
        TransactionReportGenerator.printTransactionsCountByMonth(month, count);

        List<Transaction> topExpenses = TransactionAnalyzer.findTopExpenses(transactions);
        TransactionReportGenerator.printTopExpensesReport(topExpenses);

        TransactionReportGenerator.printExpenseGraph(transactions);
    }
}