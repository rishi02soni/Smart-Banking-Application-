package in.strikes.repository;

import in.strikes.model.BankAccount;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class InMemoryAccountRepository implements AccountRepository {

    private final Map<String,BankAccount> accounts = new HashMap<>();




    @Override
    public void save(BankAccount bankAccount) {
        accounts.put(bankAccount.getAccountNumber(), bankAccount);
    }

    @Override
    public Optional<BankAccount> findById(String accountNumber) {
        return Optional.ofNullable(accounts.get(accountNumber));
    }

    @Override
    public List<BankAccount> findAll() {
        return new ArrayList<>(accounts.values());
    }

    @Override
    public List<BankAccount> SearchAccount(String Keywords) {
        return List.of();
    }

    @Override
    public Optional<BankAccount> findByEmail(String email) {
       return accounts.values().stream().filter(account->account.getHolderEmail().equals(email)).findFirst();

    }
}
