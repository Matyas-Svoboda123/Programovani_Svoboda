package service;

import accounts.BankAccount;
import com.google.inject.Inject;
import currency.Currency;
import currency.ExchangeRateService;

import java.util.List;

public class AccountPrinterService {

    @Inject
    private ExchangeRateService exchangeRateService;

    // měna, do které se ve výpisech přepočítává (druhá měna vedle měny účtu)
    private final Currency displayCurrency = Currency.EUR;
    // použije se, když je účet přímo v displayCurrency, aby výpis vždy ukázal dvě různé měny
    private final Currency fallbackCurrency = Currency.CZK;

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