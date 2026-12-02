package transaction;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import currency.Currency;
import currency.ExchangeRateService;

import java.util.ArrayList;
import java.util.List;

@Singleton
public class TransferLoggerService {

    @Inject
    private ExchangeRateService exchangeRateService;

    private final Currency displayCurrency = Currency.EUR;
    private final Currency fallbackCurrency = Currency.CZK;
    private final List<Transaction> transactions = new ArrayList<>();

    public void logTransaction(Transaction transaction) {
        if (transaction != null) {
            transactions.add(transaction);
        }
    }

    public List<Transaction> getAllTransactions() {
        return transactions;
    }

    public List<Transaction> getTransactionsForAccount(String accountNumber) {
        List<Transaction> result = new ArrayList<>();
        for (Transaction t : transactions) {
            if (accountNumber.equals(t.getSourceAccountNumber())
                    || accountNumber.equals(t.getTargetAccountNumber())) {
                result.add(t);
            }
        }
        return result;
    }

    public void printAllTransactions() {
        System.out.println("--- HISTORIE TRANSAKCÍ ---");
        for (Transaction t : transactions) {
            // přepočítáváme do displayCurrency; pokud je transakce přímo v ní, použijeme fallbackCurrency
            Currency target = t.getCurrency() == displayCurrency ? fallbackCurrency : displayCurrency;
            double converted = exchangeRateService.convert(t.getAmount(), t.getCurrency(), target);
            System.out.println(t + " (≈ " + String.format("%.2f", converted) + " " + target + ")");
        }
    }
}