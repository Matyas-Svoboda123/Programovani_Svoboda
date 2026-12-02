package transfer;

import accounts.BankAccount;
import accounts.StudentAccount;
import com.google.inject.Inject;
import service.FeeService;
import transaction.Transaction;
import transaction.TransactionFactory;
import transaction.TransferLoggerService;

public class WithdrawTransferService {

    @Inject
    private FeeService feeService;
    @Inject
    private TransactionFactory transactionFactory;
    @Inject
    private TransferLoggerService loggerService;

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