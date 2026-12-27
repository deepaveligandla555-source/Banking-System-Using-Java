package bank;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static final Scanner in = new Scanner(System.in);
    private static final Map<String, Account> accounts = new HashMap<>();
    private static int nextNumber = 1001;

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1.Open 2.Deposit 3.Withdraw 4.Transfer 5.Statement 6.Add interest 0.Exit");
            String choice = ask("Choice");
            if (choice.equals("0")) return;
            try {
                switch (choice) {
                    case "1": open(); break;
                    case "2": find("Account number").deposit(amount()); System.out.println("Deposited"); break;
                    case "3": find("Account number").withdraw(amount()); System.out.println("Withdrawn"); break;
                    case "4": find("From account").transferTo(find("To account"), amount());
                              System.out.println("Transferred"); break;
                    case "5": statement(find("Account number")); break;
                    case "6": interest(find("Account number")); break;
                    default: System.out.println("Invalid choice");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number");
            } catch (IllegalArgumentException | InsufficientFundsException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static String ask(String label) {
        System.out.print(label + ": ");
        return in.nextLine().trim();
    }

    private static double amount() {
        return Double.parseDouble(ask("Amount"));
    }

    private static Account find(String label) {
        Account account = accounts.get(ask(label));
        if (account == null) throw new IllegalArgumentException("Account not found");
        return account;
    }

    private static void open() {
        String type = ask("Type (S = savings, C = current)").toUpperCase();
        if (!type.equals("S") && !type.equals("C")) throw new IllegalArgumentException("Invalid type");
        String name = ask("Holder name");
        if (name.isEmpty()) throw new IllegalArgumentException("Name is required");
        double opening = Double.parseDouble(ask("Opening balance"));
        String number = String.valueOf(nextNumber);
        Account account = type.equals("S")
                ? new SavingsAccount(number, name, opening)
                : new CurrentAccount(number, name, opening);
        accounts.put(number, account);
        nextNumber++;
        System.out.println("Account opened. Number: " + number);
    }

    private static void statement(Account a) {
        System.out.println("\nStatement: " + a.getAccountNumber() + " - " + a.getHolderName());
        System.out.println("Date             | Type         |     Amount |    Balance");
        a.getHistory().forEach(System.out::println);
    }

    private static void interest(Account a) {
        if (!(a instanceof SavingsAccount)) throw new IllegalArgumentException("Only for savings accounts");
        ((SavingsAccount) a).addInterest();
        System.out.println("Interest added");
    }
}
