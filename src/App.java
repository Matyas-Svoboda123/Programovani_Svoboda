import accounts.BankAccount;
import com.google.inject.Inject;
import currency.Currency;
import notifier.NotifierService;
import person.AccountOwner;
import person.AccountOwnerService;
import service.AccountPrinterService;
import service.BankAccountService;
import service.decorator.BankAccountWithLoggerService;
import service.decorator.BankAccountWithTimeStamp;
import transaction.TransferLoggerService;
import transfer.AccountTransferService;

public class App {

    @Inject
    private AccountOwnerService accountOwnerService;

    @Inject
    NotifierService notifierService;

    @Inject
    private BankAccountService bankAccountService;

    @Inject
    private AccountTransferService accountTransferService;

    @Inject
    private AccountPrinterService accountPrinterService;

    @Inject
    private TransferLoggerService transferLoggerService;

    public void run() {
        AccountOwner matyas = accountOwnerService.createAccountOwner("Matyáš", "Svoboda");

        // dekorátory se skládají ručně, Guice dodá jen sdílený (singleton) BankAccountService
        BankAccountService loggerService = new BankAccountWithLoggerService(bankAccountService);

        BankAccountService timestampService = new BankAccountWithTimeStamp(bankAccountService);

        BankAccountService combinedService = new BankAccountWithLoggerService(
                new BankAccountWithTimeStamp(bankAccountService));

        BankAccount current = loggerService.createCurrentBankAccount(matyas, 100000, Currency.CZK);
        System.out.println();

        BankAccount savings = timestampService.createSavingBankAccount(matyas, 20000, Currency.EUR);
        System.out.println();

        BankAccount business = combinedService.createBusinessBankAccount(matyas, 450000, Currency.USD);
        System.out.println();

        // převod mezi účty s různou měnou (CZK -> EUR)
        accountTransferService.transfer(current, savings, 5000);

        accountPrinterService.printAccounts(bankAccountService.getBankAccounts());
        System.out.println();
        transferLoggerService.printAllTransactions();
    }
}
