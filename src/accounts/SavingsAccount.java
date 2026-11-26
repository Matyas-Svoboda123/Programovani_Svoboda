package accounts;

import currency.Currency;
import person.AccountOwner;

public class SavingsAccount extends BankAccount {
    private static final double BONUS_RATE = 0.005;
    public SavingsAccount(AccountOwner accountOwner, String accountNumber, String uuid, Currency currency) {
        super(accountOwner, accountNumber, uuid, currency);
    }

    public SavingsAccount(AccountOwner accountOwner, String accountNumber, String uuid, double balance, Currency currency) {
        super(accountOwner, accountNumber, uuid, balance, currency);
    }

    @Override
    public void add(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount cannot be negative");
        }
        super.add(amount * (1 + BONUS_RATE));
    }
}