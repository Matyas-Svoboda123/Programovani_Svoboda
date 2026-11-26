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
import com.google.gson.Gson;
import com.thoughtworks.xstream.XStream;
import currency.Currency;
import currency.ExchangeRateService;
import person.AccountOwnerFactory;
import service.AccountPrinterService;
import service.BankAccountService;
import service.FeeService;
import service.decorator.BankAccountWithLoggerService;
import service.decorator.BankAccountWithTimeStamp;
import transaction.TransactionFactory;
import transaction.TransferLoggerService;
import transfer.AccountTransferService;
import transfer.DepositTransferService;
import transfer.WithdrawTransferService;

public class Container {
    public AccountOwnerFactory accountOwnerFactory = new AccountOwnerFactory();

    public BusinessAccountFactory businessAccountFactory = new BusinessAccountFactory();
    public CurrentAccountFactory currentAccountFactory = new CurrentAccountFactory();
    public SavingsAccountFactory savingsAccountFactory = new SavingsAccountFactory();
    public StudentAccountFactory studentAccountFactory = new StudentAccountFactory();

    public BankAccountService bankAccountService = new BankAccountService(
            businessAccountFactory, currentAccountFactory, savingsAccountFactory, studentAccountFactory);
    public BankAccountService loggerService = new BankAccountWithLoggerService(bankAccountService);
    public BankAccountService timestampService = new BankAccountWithTimeStamp(bankAccountService);
    public BankAccountService combinedService = new BankAccountWithLoggerService(
            new BankAccountWithTimeStamp(bankAccountService));

    // měna, do které se ve výpisech přepočítává (druhá měna vedle měny účtu)
    public Currency displayCurrency = Currency.EUR;
    // použije se, když je účet přímo v displayCurrency, aby výpis vždy ukázal dvě různé měny
    public Currency fallbackCurrency = Currency.CZK;
    public ExchangeRateService exchangeRateService = new ExchangeRateService();
    public AccountPrinterService accountPrinterService = new AccountPrinterService(exchangeRateService, displayCurrency, fallbackCurrency);

    public FeeService feeService = new FeeService();
    public TransactionFactory transactionFactory = new TransactionFactory();
    public TransferLoggerService transferLoggerService = new TransferLoggerService(exchangeRateService, displayCurrency, fallbackCurrency);

    public AccountTransferService accountTransferService =
            new AccountTransferService(feeService, transactionFactory, transferLoggerService, exchangeRateService);
    public DepositTransferService depositTransferService =
            new DepositTransferService(feeService, transactionFactory, transferLoggerService);
    public WithdrawTransferService withdrawTransferService =
            new WithdrawTransferService(feeService, transactionFactory, transferLoggerService);

    public BankAccountSerializeFactory bankAccountSerializeFactory = new BankAccountSerializeFactory();
    public BankAccountJsonSerializator bankAccountJsonSerializator =
            new BankAccountJsonSerializator(bankAccountSerializeFactory);
    public BankAccountXmlSerializator bankAccountXmlSerializator =
            new BankAccountXmlSerializator(bankAccountSerializeFactory);
    public BankAccountGsonSerializator bankAccountGsonSerializator =
            new BankAccountGsonSerializator(new Gson(), bankAccountSerializeFactory);
    public BankAccountXstreamSerializator bankAccountXstreamSerializator =
            new BankAccountXstreamSerializator(new XStream(), bankAccountSerializeFactory);
}