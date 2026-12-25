package in.strikes.repository;

import in.strikes.model.BankAccount;

import java.util.List;
import java.util.Optional;

public class FileMemoryAccountRepository implements AccountRepository {


    @Override
    public void save(BankAccount bankAccount) {
        // to save account ; in the file
    }

    @Override
    public Optional<BankAccount> findById(String accountNumber) {
        return Optional.empty();
    }

    @Override
    public List<BankAccount> findAll() {
        return List.of();
    }

    @Override
    public List<BankAccount> SearchAccount(String Keywords) {
        return List.of();
    }

    @Override
    public Optional<BankAccount> findByEmail(String email) {
        return Optional.empty();
    }
}
