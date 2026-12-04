package com.co.choucair.userinterfaces;


import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class SwagLabsPrincipalPage {
    public static final Target BUTTON_ADD_TO_CART_BACKPACK = Target.the("Button Add to cart of backpack")
            .located(By.id("add-to-cart-sauce-labs-backpack"));
    public static final Target BUTTON_ADD_TO_CART_TSHIRT = Target.the("Button Add to cart of T-Shirt")
            .located(By.id("add-to-cart-test.allthethings()-t-shirt-(red)"));
    public static final Target BUTTON_CART = Target.the("Cart button")
            .located(By.xpath("//span[@class='shopping_cart_badge']"));
}
