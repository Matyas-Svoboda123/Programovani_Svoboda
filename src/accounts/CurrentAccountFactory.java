package accounts;

import currency.Currency;
import person.AccountOwner;
import service.AccountNumberGenerator;

import java.util.UUID;

public class CurrentAccountFactory {
    public CurrentAccount createCurrentAccount(AccountOwner accountOwner, Currency currency){
        String uuid = UUID.randomUUID().toString();
        String accountNumber = AccountNumberGenerator.generateAccountNumber();



        return new CurrentAccount(accountOwner, accountNumber, uuid, currency);
    }

    public CurrentAccount createCurrentAccountWithBalance(AccountOwner accountOwner, double balance, Currency currency){
        String uuid = UUID.randomUUID().toString();
        String accountNumber = AccountNumberGenerator.generateAccountNumber();



        return new CurrentAccount(accountOwner, accountNumber, uuid, balance, currency);
    }
}