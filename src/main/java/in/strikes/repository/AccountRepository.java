package in.strikes.repository;

import in.strikes.model.BankAccount;

import java.util.List;
import java.util.Optional;

public interface AccountRepository {
    void save(BankAccount bankAccount);
    Optional<BankAccount> findById(String accountNumber);
    List<BankAccount> findAll();
    List<BankAccount> SearchAccount(String Keywords);
    Optional<BankAccount> findByEmail(String email);
}
