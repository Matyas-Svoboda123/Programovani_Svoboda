package accounts;

import currency.Currency;
import person.AccountOwner;
import service.AccountNumberGenerator;

import java.util.UUID;

public class BusinessAccountFactory {
    public BusinessAccount createBusinessAccount(AccountOwner accountOwner, Currency currency){
        String uuid = UUID.randomUUID().toString();
        String accountNumber = AccountNumberGenerator.generateAccountNumber();


        return new BusinessAccount(accountOwner, accountNumber, uuid, currency);
    }

    public BusinessAccount createBusinessAccountWithBalance(AccountOwner accountOwner, double balance, Currency currency){
        String uuid = UUID.randomUUID().toString();
        String accountNumber = AccountNumberGenerator.generateAccountNumber();



        return new BusinessAccount(accountOwner, accountNumber, uuid, balance, currency);
    }
}