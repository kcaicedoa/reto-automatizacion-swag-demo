package com.co.choucair.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static com.co.choucair.userinterfaces.SwagLabsPrincipalPage.BUTTON_ADD_TO_CART_BACKPACK;
import static com.co.choucair.userinterfaces.SwagLabsPrincipalPage.BUTTON_ADD_TO_CART_TSHIRT;
import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AddToCart implements Task {

    public static AddToCart products() {
        return instrumented(AddToCart.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(BUTTON_ADD_TO_CART_BACKPACK, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(BUTTON_ADD_TO_CART_BACKPACK),
                Scroll.to(BUTTON_ADD_TO_CART_TSHIRT),
                Click.on(BUTTON_ADD_TO_CART_TSHIRT)
        );
    }
}
