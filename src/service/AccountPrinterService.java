package service;

import accounts.BankAccount;
import currency.Currency;
import currency.ExchangeRateService;

import java.util.List;

public class AccountPrinterService {

    private final ExchangeRateService exchangeRateService;
    private final Currency displayCurrency;
    private final Currency fallbackCurrency;

    public AccountPrinterService(ExchangeRateService exchangeRateService, Currency displayCurrency, Currency fallbackCurrency) {
        this.exchangeRateService = exchangeRateService;
        this.displayCurrency = displayCurrency;
        this.fallbackCurrency = fallbackCurrency;
    }

    public void printAccount(BankAccount account) {
        // přepočítáváme do displayCurrency; pokud je účet přímo v ní, použijeme fallbackCurrency, aby byly měny vždy dvě různé
        Currency target = account.getCurrency() == displayCurrency ? fallbackCurrency : displayCurrency;
        double converted = exchangeRateService.convert(account.getBalance(), account.getCurrency(), target);
        System.out.println(account.getClass().getSimpleName() + " " + account.getAccountNumber() + ": "
                + String.format("%.2f", account.getBalance()) + " " + account.getCurrency()
                + " (≈ " + String.format("%.2f", converted) + " " + target + ")");
    }

    public void printAccounts(List<BankAccount> accounts) {
        System.out.println("--- ÚČTY ---");
        for (BankAccount account : accounts) {
            printAccount(account);
        }
    }
}