package com.co.choucair.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class SwagLabsCheckoutPage {
    public static final Target BUTTON_FINISH= Target.the("Finish button")
            .located(By.id("finish"));
    public static final Target TXT_ORDER_COMPLETE= Target.the("Txt order complete")
            .located(By.xpath("//h2"));
}
