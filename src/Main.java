import accounts.BankAccount;
import currency.Currency;
import di.Container;
import di.ContainerFactory;
import person.AccountOwner;
import service.BankAccountService;

public class Main {

    public static void main(String[] args) {
        Container container = new ContainerFactory().createCointainer();

        AccountOwner matyas = container.accountOwnerFactory.createAccountOwner("Matyáš", "Svoboda");

        BankAccountService loggerService = container.loggerService;

        BankAccountService timestampService = container.timestampService;

        BankAccountService combinedService = container.combinedService;

        BankAccount current = loggerService.createCurrentBankAccount(matyas, 100000, Currency.CZK);
        System.out.println();

        BankAccount savings = timestampService.createSavingBankAccount(matyas, 20000, Currency.EUR);
        System.out.println();

        BankAccount business = combinedService.createBusinessBankAccount(matyas, 450000, Currency.USD);
        System.out.println();

        // převod mezi účty s různou měnou (CZK -> EUR)
        container.accountTransferService.transfer(current, savings, 5000);

        container.accountPrinterService.printAccounts(container.bankAccountService.getBankAccounts());
        System.out.println();
        container.transferLoggerService.printAllTransactions();
    }
}