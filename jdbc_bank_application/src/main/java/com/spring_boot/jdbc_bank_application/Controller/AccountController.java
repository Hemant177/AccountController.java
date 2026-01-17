package com.spring_boot.jdbc_bank_application.Controller;

import com.spring_boot.jdbc_bank_application.Model.Account;
import com.spring_boot.jdbc_bank_application.Service.AccountService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/bank")
public class AccountController {
    private final AccountService service;

    public AccountController(AccountService service) {
        this.service = service;
    }
    @PostMapping("/create")
    public String createAccount( @RequestBody Account acc){
        return service.create(acc);

    }
    @GetMapping("/{id}")
    public Object getAccount(@PathVariable int id){
        Account acc= service.getAccount(id);
        return (acc==null) ? "Account Not FOund" : acc;
    }
    @GetMapping("/all")
    public List<Account> getAll(){
        return service.getAll();

    }
    @PutMapping("/{id}/deposit")
    public String deposit(@PathVariable int id,@RequestBody Map<String, Double> req){
        return service.deposit(id,req.get("amount"));
    }
    @PutMapping("/{id}/withdraw")
    public String withdraw(@PathVariable int id, @RequestBody Map<String,Double> req){
        return service.withdraw(id, req.get("amount"));
    }
    @DeleteMapping("/{id}")
    public String deleteAccount(@PathVariable int id){
        return service.delete(id);
    }


}
