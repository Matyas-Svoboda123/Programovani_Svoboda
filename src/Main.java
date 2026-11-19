import accounts.BankAccount;
import person.AccountOwner;
import service.BankAccountService;
import di.Container;
import di.ContainerFactory;

public class Main {

    public static void main(String[] args) {
        Container container = new ContainerFactory().createCointainer();

        AccountOwner matyas = container.accountOwnerFactory.createAccountOwner("Matyáš", "Svoboda");

        BankAccountService loggerService = container.loggerService;

        BankAccountService timestampService = container.timestampService;

        BankAccountService combinedService = container.combinedService;

        BankAccount current = loggerService.createCurrentBankAccount(matyas, 100000);
        System.out.println();

        BankAccount savings = timestampService.createSavingBankAccount(matyas, 20000);
        System.out.println();

        BankAccount business = combinedService.createBusinessBankAccount(matyas, 450000);
    }
}