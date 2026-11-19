package accounts.serialization;

import accounts.BankAccount;
import com.google.gson.Gson;

import java.util.LinkedList;
import java.util.List;

public class BankAccountGsonSerializator {
    Gson gson;

    BankAccountSerializeFactory bankAccountSerializeFactory;

    public BankAccountGsonSerializator(Gson gson, BankAccountSerializeFactory bankAccountSerializeFactory) {
        this.gson = gson;
        this.bankAccountSerializeFactory = bankAccountSerializeFactory;
    }

    public String serializeAll(List<BankAccount> bankAccounts){
        List<BankAccountSerialize> bankAccountSerialize = new LinkedList<>();

        for(BankAccount bankAccount : bankAccounts){
            bankAccountSerialize.add(bankAccountSerializeFactory.createBankAccountSerialize(bankAccount));
        }
        return gson.toJson(bankAccountSerialize);
    }

    public String serialize(BankAccount bankAccount){
        BankAccountSerialize bankAccountSerialize = bankAccountSerializeFactory.createBankAccountSerialize(bankAccount);
        return gson.toJson(bankAccountSerialize);
    }
}