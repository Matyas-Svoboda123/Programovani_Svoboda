package transfer;

import accounts.BankAccount;
import accounts.StudentAccount;
import currency.ExchangeRateService;
import service.FeeService;
import transaction.Transaction;
import transaction.TransactionFactory;
import transaction.TransferLoggerService;

public class AccountTransferService {

    private final FeeService feeService;
    private final TransactionFactory transactionFactory;
    private final TransferLoggerService loggerService;
    private final ExchangeRateService exchangeRateService;

    public AccountTransferService(FeeService feeService, TransactionFactory transactionFactory,
                                  TransferLoggerService loggerService, ExchangeRateService exchangeRateService) {
        this.feeService = feeService;
        this.transactionFactory = transactionFactory;
        this.loggerService = loggerService;
        this.exchangeRateService = exchangeRateService;
    }

    public void transfer(BankAccount fromAccount, BankAccount toAccount, double amount) {
        if (fromAccount == null || toAccount == null) {
            throw new IllegalArgumentException("Source and target accounts must not be null.");
        }

        if (fromAccount == toAccount) {
            throw new IllegalArgumentException("Cannot transfer funds to the same account.");
        }

        if (amount <= 0) {
            throw new IllegalArgumentException("Transfer amount must be bigger than zero.");
        }

        if (fromAccount.getBalance() - amount < getMinAllowedBalance(fromAccount)) {
            throw new IllegalArgumentException("Insufficient funds for transfer. Account limit exceeded.");
        }

        double fee = feeService.getTransferFee(fromAccount, amount);
        double amountToDeposit = amount - fee;

        // částka je v měně zdrojového účtu, příjemce dostane přepočet do měny svého účtu
        double amountInTargetCurrency = exchangeRateService.convert(
                amountToDeposit, fromAccount.getCurrency(), toAccount.getCurrency());

        fromAccount.sub(amount);
        toAccount.add(amountInTargetCurrency);

        Transaction transaction = transactionFactory.createTransferTransaction(
                fromAccount.getAccountNumber(),
                toAccount.getAccountNumber(),
                amount,
                fromAccount.getCurrency(),
                fee
        );
        loggerService.logTransaction(transaction);
    }

    private double getMinAllowedBalance(BankAccount account) {
        if (account instanceof StudentAccount) {
            return -5000.0;
        }
        return 0.0;
    }
}