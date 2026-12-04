package com.co.choucair.stepdefinitions;

import com.co.choucair.models.UserLoombokData;
import com.co.choucair.questions.ValidateText;
import com.co.choucair.tasks.AddToCart;
import com.co.choucair.tasks.CompletePurchase;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.actors.OnStage;

import static com.co.choucair.userinterfaces.SwagLabsCheckoutPage.TXT_ORDER_COMPLETE;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.containsString;

public class SwagLabsProcesoCompra {
    @Dado("que el usuario agrega los productos al carrito")
    public void queElUsuarioAgregaLosProductosAlCarrito() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                AddToCart.products()
        );
    }

    @Cuando("Termina el proceso de compra")
    public void terminaElProcesoDeCompra(DataTable dataTable) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                CompletePurchase.ofProducts(UserLoombokData.setData(dataTable).get(0))
        );
    }

    @Entonces("Deberia ver el mensaje {}")
    public void deberiaVerElMensajeThankYouForYourOrder(String mensajeExitoso) {
        OnStage.theActorInTheSpotlight().should(seeThat(ValidateText.of(TXT_ORDER_COMPLETE), containsString(mensajeExitoso)));
    }
}
