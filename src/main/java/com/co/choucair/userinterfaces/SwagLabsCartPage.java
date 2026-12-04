package com.co.choucair.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class SwagLabsCartPage {
    public static final Target BUTTON_CHECKOUT= Target.the("Checkout button")
            .located(By.id("checkout"));
}
