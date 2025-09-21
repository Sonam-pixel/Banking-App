import java.util.Scanner;

class Account {
    int accountNumber;
    String name, email, phone;
    double balance;

    Account(int accountNumber, String name, double balance, String email, String phone) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = balance;
        this.email = email;
        this.phone = phone;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited. New Balance: " + balance);
        } else {
            System.out.println("Invalid amount!");
        }
    }

    void withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawn. New Balance: " + balance);
        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Name: " + name);
        System.out.println("Balance: " + balance);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
    }

    void updateContact(String email, String phone) {
        this.email = email;
        this.phone = phone;
        System.out.println("Contact updated!");
    }
}

public class BankingApp {
    static Account[] accounts = new Account[50];
    static int count = 0, nextAccNo = 1001;
    static Scanner sc = new Scanner(System.in);

    static Account find(int accNo) {
        for (int i = 0; i < count; i++) {
            if (accounts[i].accountNumber == accNo) return accounts[i];
        }
        return null;
    }

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n==== Banking Application ====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. View Account");
            System.out.println("5. Update Contact");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt(); sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Initial deposit: ");
                    double bal = sc.nextDouble(); sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    System.out.print("Phone: ");
                    String phone = sc.nextLine();
                    accounts[count++] = new Account(nextAccNo++, name, bal, email, phone);
                    System.out.println("Account created!");
                    break;
                case 2:
                    System.out.print("Acc No: ");
                    int dNo = sc.nextInt();
                    System.out.print("Amount: ");
                    double damt = sc.nextDouble();
                    Account dAcc = find(dNo);
                    if (dAcc != null) dAcc.deposit(damt); else System.out.println("Not found!");
                    break;
                case 3:
                    System.out.print("Acc No: ");
                    int wNo = sc.nextInt();
                    System.out.print("Amount: ");
                    double wamt = sc.nextDouble();
                    Account wAcc = find(wNo);
                    if (wAcc != null) wAcc.withdraw(wamt); else System.out.println("Not found!");
                    break;
                case 4:
                    System.out.print("Acc No: ");
                    int vNo = sc.nextInt();
                    Account vAcc = find(vNo);
                    if (vAcc != null) vAcc.display(); else System.out.println("Not found!");
                    break;
                case 5:
                    System.out.print("Acc No: ");
                    int uNo = sc.nextInt(); sc.nextLine();
                    System.out.print("New Email: ");
                    String nEmail = sc.nextLine();
                    System.out.print("New Phone: ");
                    String nPhone = sc.nextLine();
                    Account uAcc = find(uNo);
                    if (uAcc != null) uAcc.updateContact(nEmail, nPhone); else System.out.println("Not found!");
                    break;
                case 6:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 6);
    }
}
