package game.payment;

import game.common.GameLog;


public class GlobalPayPlatform {
    private int counter = 0;

    public String createCharge(long amountCents, String currencyCode, String customerRef) {
        counter++;
        GameLog.log("GlobalPayPlatform", "createCharge(amountCents=" + amountCents + ", currency=" + currencyCode
                + ", customer=" + customerRef + ")");
        return "status=succeeded;id=ch_" + (1000 + counter);
    }
}
