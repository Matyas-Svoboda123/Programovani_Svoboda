package di;

import com.google.inject.AbstractModule;
import notifier.EmailNotifierService;
import notifier.NotifierService;

public class BankModule extends AbstractModule {
    @Override
    protected void configure(){
        bind(NotifierService.class).to(EmailNotifierService.class);

    }
}
