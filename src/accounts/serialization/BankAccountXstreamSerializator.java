package accounts.serialization;

import accounts.BankAccount;
import com.thoughtworks.xstream.XStream;

import java.util.ArrayList;
import java.util.List;

public class BankAccountXstreamSerializator {
    private final XStream xstream;

    BankAccountSerializeFactory bankAccountSerializeFactory;

    public BankAccountXstreamSerializator(XStream xstream, BankAccountSerializeFactory bankAccountSerializeFactory) {
        this.xstream = xstream;
        this.bankAccountSerializeFactory = bankAccountSerializeFactory;
        xstream.allowTypes(new Class[]{BankAccountSerialize.class});
        xstream.alias("bankAccount", BankAccountSerialize.class);
        xstream.alias("bankAccounts", ArrayList.class);
    }

    public String serializeAll(List<BankAccount> bankAccounts) {
        List<BankAccountSerialize> bankAccountSerialize = new ArrayList<>();

        for (BankAccount bankAccount : bankAccounts) {
            bankAccountSerialize.add(bankAccountSerializeFactory.createBankAccountSerialize(bankAccount));
        }
        return xstream.toXML(bankAccountSerialize);
    }

    public String serialize(BankAccount bankAccount) {
        BankAccountSerialize bankAccountSerialize = bankAccountSerializeFactory.createBankAccountSerialize(bankAccount);
        return xstream.toXML(bankAccountSerialize);
    }
}