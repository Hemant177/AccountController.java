package com.spring_boot.jdbc_bank_application.Repository;

import com.spring_boot.jdbc_bank_application.Model.Account;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AccountRepository {
    private final JdbcTemplate jdbcTemplate;

    public AccountRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int save(Account acc){
        jdbcTemplate.update("INSERT INTO account(name,balance) VALUES (?,?)",
                acc.getName(), acc.getBalance());
        return jdbcTemplate.queryForObject("SELECT LAST_INSERT_ID()", Integer.class);
    }

    public Account findById(int id){
        String sql="select * from account where id=?";
        return jdbcTemplate.queryForObject(sql,(rs, rowNum) -> {
            Account a=new Account();
            a.setId(rs.getInt("id"));
            a.setName(rs.getString("name"));
            a.setBalance(rs.getDouble("balance"));
            return a;
        },id);
    }
    public List<Account> findAll(){
        return jdbcTemplate.query("SELECT * from account",
                (rs,row)->{
            Account a=new Account();
            a.setId(rs.getInt("id"));
            a.setName(rs.getString("name"));
            a.setBalance(rs.getDouble("balance"));
            return a;
                });
    }
    public void updateBalance(int id, double balance){
        jdbcTemplate.update("update account set balance =? where id=?",balance,id);
    }
    public int deleteById(int id){
        String sql = "DELETE FROM account WHERE id=?";
        return jdbcTemplate.update(sql, id);
    }

}
