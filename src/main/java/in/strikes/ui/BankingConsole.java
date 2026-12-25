package in.strikes.ui;

import in.strikes.model.BankAccount;
import in.strikes.service.BankService;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

@Component
public class BankingConsole {
    private final BankService bankService;

    public BankingConsole(BankService bankService) {
        this.bankService = bankService;
    }

    public void start(){
        var Scanner = new Scanner(System.in);
        while(true){
            System.out.println("""

        =================================================
                    SMART BANKING SYSTEM
        =================================================
        
                Choose the Option
                1. Create Account
                2. Deposit Money
                3. Withdraw Money
                4. Check Balance
                5. View All Account
                6. Exit Program

        """);
            System.out.println("Please enter your choice:");
            String choice = Scanner.nextLine();
            try {
                switch (choice) {
                    case "1" ->{
                        System.out.println("Please enter your Account number:");
                        String number = Scanner.nextLine();
                        System.out.println("Please enter your Account name:");
                        String name = Scanner.nextLine();
                        System.out.println("Please enter your Email address:");
                        String email = Scanner.nextLine();
                        System.out.println("Initial Balance:");
                        BigDecimal initialBalance = new BigDecimal(Scanner.nextLine());

                        System.out.println("Creating your Account:");
                        Thread.sleep(5000);
                        bankService.createAccount(number, name, email, initialBalance);
                        System.out.println("Account Created!");

                    }
                    case "2" ->{
                        System.out.println("Please enter your Account number:");
                        String number = Scanner.nextLine();
                        System.out.println("Enter the amount to deposit:");
                        BigDecimal amount = new BigDecimal(Scanner.nextLine());
                        bankService.deposit(number, amount);
                        System.out.println("Account Deposited!");

                    }
                    case "3" -> {
                        System.out.println("Enter you account number: ");
                        String number = Scanner.nextLine();

                        System.out.println("Enter the amount to be deposit: ");
                        BigDecimal amount = new BigDecimal(Scanner.nextLine());

                        bankService.withdraw(number, amount);

                        System.out.println("Done.....");
                    }

                    case "4" -> {
                        System.out.println("Enter you account number: ");
                        String number = Scanner.nextLine();

                        BigDecimal bigDecimal = bankService.checkBalance(number);

                        System.out.println("Balance is " + bigDecimal);
                    }
                    case "5" -> {
                        List<BankAccount> allAccounts = bankService.getAllAccounts();
                        allAccounts.forEach(System.out::println);
                    }
                    case "6" -> {
                        System.out.println("Thank you for using our Banking!");
                        return;

                    }

                    default->{
                        System.out.println("Invalid choice!");

                    }
                }



            }catch (Exception e){
                System.out.println(e.getMessage());
            }
        }
    }
}
