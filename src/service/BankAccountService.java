package service;

import accounts.*;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import currency.Currency;
import person.AccountOwner;

import java.util.ArrayList;
import java.util.List;

@Singleton
public class BankAccountService {

    @Inject
    BusinessAccountFactory businessAccountFactory;
    @Inject
    CurrentAccountFactory currentAccountFactory;
    @Inject
    SavingsAccountFactory savingsAccountFactory;
    @Inject
    StudentAccountFactory studentAccountFactory;


    List<BankAccount> bankAccounts = new ArrayList<>();

    public BankAccount createCurrentBankAccount(AccountOwner accountOwner, double balance, Currency currency) {
        BankAccount currentAccount = currentAccountFactory.createCurrentAccountWithBalance(accountOwner, balance, currency);
        this.bankAccounts.add(currentAccount);

        return currentAccount;
    }

    public BankAccount createSavingBankAccount(AccountOwner accountOwner, double balance, Currency currency) {
        BankAccount savingAccount = savingsAccountFactory.createSavingsWithBalance(accountOwner, balance, currency);
        this.bankAccounts.add(savingAccount);

        return savingAccount;
    }

    public BankAccount createStudentBankAccount(AccountOwner accountOwner, double balance, String school, Currency currency) {
        BankAccount studentAccount = studentAccountFactory.createStudentAccountWithBalance(accountOwner, school, balance, currency);
        this.bankAccounts.add(studentAccount);

        return studentAccount;
    }

    public BankAccount createBusinessBankAccount(AccountOwner accountOwner, double balance, Currency currency) {
        BankAccount businessAccount = businessAccountFactory.createBusinessAccountWithBalance(accountOwner, balance, currency);
        this.bankAccounts.add(businessAccount);

        return businessAccount;
    }

    public List<BankAccount> getBankAccounts() {
        return bankAccounts;
    }
}