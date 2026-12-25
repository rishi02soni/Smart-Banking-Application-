package in.strikes.model;

import java.math.BigDecimal;

public class BankAccount {
    private final String accountNumber;
    private final String holderName;
    private final String holderEmail;
    private BigDecimal balance;


    //constructor to open account
    public BankAccount(String accountNumber, String holderName, String holderEmail, BigDecimal balance) {
        if(balance.signum()<0){
            throw new  IllegalArgumentException("Initial balance cannot be negative !");
        }
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.holderEmail = holderEmail;
        this.balance = balance;


    }
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public String getHolderEmail() {
        return holderEmail;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    //deposit money to account
    public void deposit(BigDecimal amount) {
        validateAmmount(amount);
        balance = balance.add(amount);

    }

    //withdraw money to account
    public void withDraw(BigDecimal amount){
        validateAmmount(amount);
        if(balance.compareTo(amount)<0){
            throw new  IllegalArgumentException("Insufficient balance !");
        }

        balance= balance.subtract(amount);

    }

    private void validateAmmount(BigDecimal amount) {
        if(amount.signum()<0){
            throw new  IllegalArgumentException("Amount must be positive !");
        }
    }

    @Override
    public String toString() {
        return accountNumber + " | " + holderName + " | " + holderEmail + " " + balance;
    }
}
