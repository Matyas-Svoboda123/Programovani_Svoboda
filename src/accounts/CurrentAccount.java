package accounts;

import currency.Currency;
import person.AccountOwner;

public class CurrentAccount  extends BankAccount{
    public CurrentAccount(AccountOwner accountOwner, String accountNumber, String uuid, Currency currency) {

        super(accountOwner, accountNumber, uuid, currency);
    }

    public CurrentAccount(AccountOwner accountOwner, String accountNumber, String uuid, double balance, Currency currency) {
        super(accountOwner, accountNumber, uuid, balance, currency);
    }
}