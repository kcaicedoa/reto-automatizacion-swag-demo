package com.co.choucair.tasks;

import com.co.choucair.models.UserLoombokData;
import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Scroll;

import static com.co.choucair.userinterfaces.SwagLabsCartPage.BUTTON_CHECKOUT;
import static com.co.choucair.userinterfaces.SwagLabsCheckoutPage.BUTTON_FINISH;
import static com.co.choucair.userinterfaces.SwagLabsInformationPage.*;
import static com.co.choucair.userinterfaces.SwagLabsPrincipalPage.BUTTON_CART;

public class CompletePurchase implements Task {
    UserLoombokData userLoombokData;

    public CompletePurchase (UserLoombokData userLoombokData) {
        this.userLoombokData = userLoombokData;
    }

    public static CompletePurchase ofProducts(UserLoombokData userLoombokData){
        return Instrumented.instanceOf(CompletePurchase.class).withProperties(userLoombokData);
    }
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Scroll.to(BUTTON_CART),
                Click.on(BUTTON_CART),
                Click.on(BUTTON_CHECKOUT),
                Enter.theValue(userLoombokData.getNombre()).into(INPUT_FIRST_NAME),
                Enter.theValue(userLoombokData.getApellido()).into(INPUT_LAST_NAME),
                Enter.theValue(userLoombokData.getCodigoPostal()).into(INPUT_POSTAL_CODE),
                Click.on(BUTTON_CONTINUE),
                Click.on(BUTTON_FINISH)
        );
    }
}
