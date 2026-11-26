package transfer;

import accounts.BankAccount;
import service.FeeService;
import transaction.Transaction;
import transaction.TransactionFactory;
import transaction.TransferLoggerService;

public class DepositTransferService {

    private final FeeService feeService;
    private final TransactionFactory transactionFactory;
    private final TransferLoggerService loggerService;

    public DepositTransferService(FeeService feeService, TransactionFactory transactionFactory, TransferLoggerService loggerService) {
        this.feeService = feeService;
        this.transactionFactory = transactionFactory;
        this.loggerService = loggerService;
    }

    public void deposit(BankAccount bankAccount, double amount) {
        if (bankAccount == null) {
            throw new IllegalArgumentException("Account must not be null.");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be bigger than zero.");
        }

        double depositBonus = feeService.getDepositBonus(bankAccount, amount);
        bankAccount.setBalance(bankAccount.getBalance() + amount + depositBonus);

        Transaction transaction = transactionFactory.createDepositTransaction(
                bankAccount.getAccountNumber(),
                amount,
                bankAccount.getCurrency(),
                depositBonus
        );
        loggerService.logTransaction(transaction);
    }
}