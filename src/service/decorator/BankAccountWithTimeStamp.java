package service.decorator;

import accounts.BankAccount;
import currency.Currency;
import person.AccountOwner;
import service.BankAccountService;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class BankAccountWithTimeStamp extends BankAccountService {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSSSSS");

    private final BankAccountService wrapped;

    public BankAccountWithTimeStamp(BankAccountService wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public BankAccount createCurrentBankAccount(AccountOwner accountOwner, double balance, Currency currency) {
        System.out.println("Creating current account (" + currency + ")... [" + now() + "]");
        BankAccount account = wrapped.createCurrentBankAccount(accountOwner, balance, currency);
        System.out.println("Created current account (" + currency + "). [" + now() + "]");
        return account;
    }

    @Override
    public BankAccount createSavingBankAccount(AccountOwner accountOwner, double balance, Currency currency) {
        System.out.println("Creating savings account (" + currency + ")... [" + now() + "]");
        BankAccount account = wrapped.createSavingBankAccount(accountOwner, balance, currency);
        System.out.println("Created savings account (" + currency + "). [" + now() + "]");
        return account;
    }

    @Override
    public BankAccount createStudentBankAccount(AccountOwner accountOwner, double balance, String school, Currency currency) {
        System.out.println("Creating student account (" + currency + ")... [" + now() + "]");
        BankAccount account = wrapped.createStudentBankAccount(accountOwner, balance, school, currency);
        System.out.println("Created student account (" + currency + "). [" + now() + "]");
        return account;
    }

    @Override
    public BankAccount createBusinessBankAccount(AccountOwner accountOwner, double balance, Currency currency) {
        System.out.println("Creating business account (" + currency + ")... [" + now() + "]");
        BankAccount account = wrapped.createBusinessBankAccount(accountOwner, balance, currency);
        System.out.println("Created business account (" + currency + "). [" + now() + "]");
        return account;
    }

    @Override
    public List<BankAccount> getBankAccounts() {
        return wrapped.getBankAccounts();
    }

    private String now() {
        return LocalDateTime.now().format(FORMATTER);
    }
}