package com.spring_boot.jdbc_bank_application.Service;

import com.spring_boot.jdbc_bank_application.Model.Account;
import com.spring_boot.jdbc_bank_application.Repository.AccountRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class AccountService {
    public final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }
    public String create(Account acc){
        int id = accountRepository.save(acc);
        return "Account Created Successfully. Your Account ID is: " + id;
    }

    public Account getAccount(int id){
        return accountRepository.findById(id);
    }
    public List<Account> getAll(){
        return accountRepository.findAll();
    }
    public String deposit(int id, double amount){
        Account acc=accountRepository.findById(id);
        accountRepository.updateBalance(id,acc.getBalance()+amount);
        return "Deposit Successful";
    }
    public String withdraw(int id, double amount){
        Account acc=accountRepository.findById(id);
        accountRepository.updateBalance(id,acc.getBalance()-amount);
        return "Withdraw Successful";
    }
    public String delete(int id){
        int result = accountRepository.deleteById(id);
        return (result == 0) ? "Account Not Found!" : "Account Deleted Successfully";
    }

}
