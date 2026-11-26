package accounts;

import currency.Currency;
import person.AccountOwner;
import service.AccountNumberGenerator;

import java.util.UUID;

public class SavingsAccountFactory {
    public SavingsAccount createSavingsAccount(AccountOwner accountOwner, Currency currency){
        String uuid = UUID.randomUUID().toString();
        String accountNumber = AccountNumberGenerator.generateAccountNumber();


        return new SavingsAccount(accountOwner, accountNumber, uuid, currency);
    }

    public SavingsAccount createSavingsWithBalance(AccountOwner accountOwner, double balance, Currency currency){
        String uuid = UUID.randomUUID().toString();
        String accountNumber = AccountNumberGenerator.generateAccountNumber();


        return new SavingsAccount(accountOwner, accountNumber, uuid, balance, currency);
    }
}