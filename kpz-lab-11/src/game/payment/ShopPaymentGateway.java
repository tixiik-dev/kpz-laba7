package game.payment;

import java.math.BigDecimal;


public interface ShopPaymentGateway {
    PurchaseResult purchase(String playerName, BigDecimal amountUah, int gameCurrencyAmount);
}
