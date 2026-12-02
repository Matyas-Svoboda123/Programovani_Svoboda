package accounts.serialization;
import accounts.BankAccount;
import com.google.inject.Inject;

import java.util.List;

public class BankAccountXmlSerializator {
    @Inject
    BankAccountSerializeFactory bankAccountSerializeFactory;

    public String serializeAll(List<BankAccount> bankAccounts){
        StringBuilder builder = new StringBuilder();

        builder.append("<root>");
        for(BankAccount bankAccount : bankAccounts){
            builder.append(this.serialize(bankAccount));
        }
        builder.append("</root>");
        return builder.toString();
    }

    public String serialize(BankAccount bankAccount){
        BankAccountSerialize bankAccountSerialize = bankAccountSerializeFactory.createBankAccountSerialize(bankAccount);
        StringBuilder builder = new StringBuilder();
        builder.append("<root>");
        builder.append("<bankAccountFactory");
        builder.append(bankAccountSerialize.accountNumber);
        builder.append("</bankAccountFactory");
        builder.append("</root>");

        return builder.toString();
    }
}