package com.co.choucair.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class SwagLabsLoginPage {
    public static final Target TXT_USER = Target.the("txt")
            .located(By.id("user-name"));
    public static final Target TXT_PASS = Target.the("txt")
            .located(By.id("password"));
    public static final Target BTN_SUBMIT = Target.the("txt")
            .located(By.id("login-button"));
    public static final Target TXT_VALIDATION = Target.the("Texto ingreso pagina Principal")
            .located(By.xpath("//span[@class='title'] | //h3"));
    public static final Target TXT_ERROR = Target.the("Texto ingreso pagina Principal")
            .located(By.xpath("//h3"));
}
