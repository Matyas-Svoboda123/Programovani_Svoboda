package di;

import accounts.BusinessAccountFactory;
import accounts.CurrentAccountFactory;
import accounts.SavingsAccountFactory;
import accounts.StudentAccountFactory;
import accounts.serialization.BankAccountGsonSerializator;
import accounts.serialization.BankAccountJsonSerializator;
import accounts.serialization.BankAccountSerializeFactory;
import accounts.serialization.BankAccountXmlSerializator;
import accounts.serialization.BankAccountXstreamSerializator;
import com.google.inject.Inject;
import currency.ExchangeRateService;
import person.AccountOwnerFactory;
import service.AccountPrinterService;
import service.BankAccountService;
import service.FeeService;
import transaction.TransactionFactory;
import transaction.TransferLoggerService;
import transfer.AccountTransferService;
import transfer.DepositTransferService;
import transfer.WithdrawTransferService;

// objekty už nevyrábí ručně přes new, ale dodá je Guice (viz ContainerFactory)
public class Container {
    @Inject public AccountOwnerFactory accountOwnerFactory;

    @Inject public BusinessAccountFactory businessAccountFactory;
    @Inject public CurrentAccountFactory currentAccountFactory;
    @Inject public SavingsAccountFactory savingsAccountFactory;
    @Inject public StudentAccountFactory studentAccountFactory;

    @Inject public BankAccountService bankAccountService;

    @Inject public ExchangeRateService exchangeRateService;
    @Inject public AccountPrinterService accountPrinterService;

    @Inject public FeeService feeService;
    @Inject public TransactionFactory transactionFactory;
    @Inject public TransferLoggerService transferLoggerService;

    @Inject public AccountTransferService accountTransferService;
    @Inject public DepositTransferService depositTransferService;
    @Inject public WithdrawTransferService withdrawTransferService;

    @Inject public BankAccountSerializeFactory bankAccountSerializeFactory;
    @Inject public BankAccountJsonSerializator bankAccountJsonSerializator;
    @Inject public BankAccountXmlSerializator bankAccountXmlSerializator;
    @Inject public BankAccountGsonSerializator bankAccountGsonSerializator;
    @Inject public BankAccountXstreamSerializator bankAccountXstreamSerializator;
}
