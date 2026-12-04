package com.co.choucair.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class SwagLabsInformationPage {
    public static final Target INPUT_FIRST_NAME= Target.the("Input first name")
            .located(By.id("first-name"));
    public static final Target INPUT_LAST_NAME= Target.the("Input last name")
            .located(By.id("last-name"));
    public static final Target INPUT_POSTAL_CODE= Target.the("Input postal code")
            .located(By.id("postal-code"));
    public static final Target BUTTON_CONTINUE= Target.the("Button continue")
            .located(By.id("continue"));
}
