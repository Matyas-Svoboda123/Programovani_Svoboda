package accounts;

import currency.Currency;
import person.AccountOwner;

// Poplatky řeší FeeService, účet je proto jen běžný BankAccount.
public class BusinessAccount extends BankAccount {
    public BusinessAccount(AccountOwner accountOwner, String accountNumber, String uuid, Currency currency) {
        super(accountOwner, accountNumber, uuid, currency);
    }

    public BusinessAccount(AccountOwner accountOwner, String accountNumber, String uuid, double balance, Currency currency) {
        super(accountOwner, accountNumber, uuid, balance, currency);
    }
}