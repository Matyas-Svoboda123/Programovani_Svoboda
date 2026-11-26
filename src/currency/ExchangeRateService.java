package currency;

import java.util.Map;


public class ExchangeRateService {

    private final Map<Currency, Double> rateToCzk = Map.of(
            Currency.CZK, 1.0,
            Currency.EUR, 24.30,
            Currency.USD, 22.10
    );

    public double convert(double amount, Currency from, Currency to) {
        if (from == to) {
            return amount;
        }
        return amount * rateToCzk.get(from) / rateToCzk.get(to);
    }
}