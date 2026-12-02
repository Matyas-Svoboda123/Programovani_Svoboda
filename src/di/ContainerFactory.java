package di;

import com.google.inject.Guice;

public class ContainerFactory {
    public Container createCointainer(){
        return Guice.createInjector(new BankModule()).getInstance(Container.class);
    }
}
