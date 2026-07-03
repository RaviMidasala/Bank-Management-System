package service;

import java.util.ArrayList;
import model.BankAccount;

public class AccountService {
    ArrayList<BankAccount> accounts;
    public AccountService(){
        accounts=FileService.load();
    }
    public ArrayList<BankAccount> getAccounts(){
        return accounts;
    }
    public void addAccount(BankAccount account) {

        if (findAccount(account.getAccountNumber()) != null) {
            System.out.println("Account Already Exists!");
            return;
        }

        accounts.add(account);

        FileService.save(accounts);
    }
    public BankAccount findAccount(String accNo){
        for(BankAccount acc: accounts){
            if(acc.getAccountNumber().equals(accNo))return acc;
        }
        return null;
    }
    public void save(){
        FileService.save(accounts);
    }
    public double totalBalance(){
        double total=0;
        for(BankAccount acc:accounts){
            total+=acc.getBalance();
        }
        return total;
    }
}

