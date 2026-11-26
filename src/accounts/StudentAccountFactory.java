package accounts;

import currency.Currency;
import person.AccountOwner;
import service.AccountNumberGenerator;

import java.util.UUID;

public class StudentAccountFactory {
    public StudentAccount createStudentAccount(AccountOwner accountOwner, String schoolName, Currency currency) {
        String uuid = UUID.randomUUID().toString();
        String accountNumber = AccountNumberGenerator.generateAccountNumber();

        return new StudentAccount(accountOwner, accountNumber, schoolName, uuid, currency);
    }

    public StudentAccount createStudentAccountWithBalance(AccountOwner accountOwner, String schoolName, double balance, Currency currency) {
        String uuid = UUID.randomUUID().toString();
        String accountNumber = AccountNumberGenerator.generateAccountNumber();

        return new StudentAccount(accountOwner, accountNumber, balance, schoolName, uuid, currency);
    }
}