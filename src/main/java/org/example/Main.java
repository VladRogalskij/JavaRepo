package org.example;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        Calculator calculator = new Calculator();

        try
        {
            System.out.println("Оберіть операцію (+, -, *, /, r - корінь):");
            String input = scanner.next();

            char operation = input.charAt(0);

            if (operation == 'r')
            {
                System.out.println("Введіть число для кореня:");
                double num = scanner.nextDouble();

                double result = calculator.sqrt(num);
                System.out.println("Результат: " + result);
            }
            else if (operation == '+' || operation == '-' || operation == '*' || operation == '/')
            {
                System.out.println("Введіть перше число:");
                double num1 = scanner.nextDouble();

                System.out.println("Введіть друге число:");
                double num2 = scanner.nextDouble();

                double result = 0;

                switch (operation)
                {
                    case '+':
                        result = calculator.add(num1, num2);
                        break;
                    case '-':
                        result = calculator.subtract(num1, num2);
                        break;
                    case '*':
                        result = calculator.multiply(num1, num2);
                        break;
                    case '/':
                        result = calculator.divide(num1, num2);
                        break;
                    default:
                        System.out.println("Невідома операція! Перезапустіть програму.");
                }

                System.out.println("Результат: " + result);
            }
            else
            {
                System.out.println("Невідома операція! Перезапустіть програму.");
            }
        }
        catch (ArithmeticException e)
        {
            System.out.println(e.getMessage());
        }
        catch (InvalidInputException e)
        {
            System.out.println(e.getMessage());
        }
        catch (InputMismatchException e)
        {
            System.out.println("Помилка: Ви ввели букви замість цифр!");
        }
        catch (Exception e)
        {
            System.out.println("Невідома помилка: " + e.getMessage());
        }
        finally
        {
            System.out.println("----- Роботу завершено -----");
        }
    }
}