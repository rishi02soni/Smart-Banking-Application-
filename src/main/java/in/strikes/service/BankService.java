package in.strikes.service;

import in.strikes.model.BankAccount;
import in.strikes.notification.NotificationService;
import in.strikes.repository.AccountRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class BankService {
    private final AccountRepository accountRepository;
    private final NotificationService notificationService;
    public BankService(AccountRepository accountRepository,  NotificationService notificationService) {
        this.accountRepository = accountRepository;
        this.notificationService = notificationService;
    }

    //account create logic
    public void createAccount(String holderName, String email, String accountNumber, BigDecimal initialBalance) {
        if(accountRepository.findById(accountNumber).isPresent() || accountRepository.findByEmail(email).isPresent()) {
            throw new IllegalArgumentException("Account already exists !");
        }
        var account = new BankAccount(accountNumber, holderName, email, initialBalance);
        accountRepository.save(account);
        notificationService.send("Account is created Successfully | Account Number: " + accountNumber);

    }
    //deposit
    public void deposit (String number, BigDecimal amount) {
        BankAccount account =  getAccount(number);
        account.deposit(amount);
        accountRepository.save(account);
        notificationService.send("Account deposited Successfully | Account Number: " + number);
    }
    //withDraw
    public void withdraw (String number, BigDecimal amount) {
        BankAccount account =  getAccount(number);
        account.withDraw(amount);
        accountRepository.save(account);
        notificationService.send("Account withdraw Successfully | Account Number: " + number);
    }

    //balance check
    public BigDecimal checkBalance(String accountNumber) {
        return getAccount(accountNumber).getBalance();
    }
    public List<BankAccount> getAllAccounts() {
        return accountRepository.findAll();
    }

    private BankAccount getAccount(String number) {
        return accountRepository.findById(number).orElseThrow(()-> new IllegalArgumentException("Account Not Found " + number));
    }
}
