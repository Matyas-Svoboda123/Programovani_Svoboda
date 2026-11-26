package transfer;

import accounts.BankAccount;
import accounts.StudentAccount;
import service.FeeService;
import transaction.Transaction;
import transaction.TransactionFactory;
import transaction.TransferLoggerService;

public class WithdrawTransferService {

    private final FeeService feeService;
    private final TransactionFactory transactionFactory;
    private final TransferLoggerService loggerService;

    public WithdrawTransferService(FeeService feeService, TransactionFactory transactionFactory, TransferLoggerService loggerService) {
        this.feeService = feeService;
        this.transactionFactory = transactionFactory;
        this.loggerService = loggerService;
    }

    public void withdraw(BankAccount account, double amount) {
        if (account == null) {
            throw new IllegalArgumentException("Account must not be null.");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdraw amount must be bigger than zero.");
        }

        double serviceFee = feeService.getWithdrawFee(account, amount);
        double newBalance = account.getBalance() - amount - serviceFee;

        if (newBalance < getWithdrawLimit(account)) {
            throw new IllegalArgumentException("Insufficient funds for withdrawal.");
        }

        account.setBalance(newBalance);

        Transaction transaction = transactionFactory.createWithdrawTransaction(
                account.getAccountNumber(),
                amount,
                account.getCurrency(),
                serviceFee
        );
        loggerService.logTransaction(transaction);
    }

    private double getWithdrawLimit(BankAccount account) {
        if (account instanceof StudentAccount) {
            return -5000;
        }
        return 0;
    }
}