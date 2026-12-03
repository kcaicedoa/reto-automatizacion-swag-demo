package com.co.choucair.stepdefinitions;

import com.co.choucair.models.UserLoombokData;
import com.co.choucair.questions.ValidateText;
import com.co.choucair.tasks.Login;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;

import static com.co.choucair.userinterfaces.SwagLabsLoginPage.TXT_ERROR;
import static com.co.choucair.userinterfaces.SwagLabsLoginPage.TXT_VALIDATION;
import static com.co.choucair.utils.GlobalData.*;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.containsString;

public class SwagLabsLoginStepDefinitions {

    @Dado("que el usuario ingresa a la pagina de Swag Labs")
    public void queElUsuarioIngresaALaPaginaDeSwagLabs() {
        OnStage.theActorCalled(ACTOR).wasAbleTo(Open.url(URL));
    }

    @Cuando("intenta completar la autenticacion")
    @Cuando("se registra correctamente con sus credenciales")
    public void attemptsToLogIn(DataTable dataTable) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Login.onTheSite(UserLoombokData.setData(dataTable).get(0))
        );
    }

    @Entonces("se valida el {} en la pagina de inicio")
    public void validateTheTextOnScreenDashboard(String text) {
        OnStage.theActorInTheSpotlight().should(seeThat(ValidateText.of(TXT_VALIDATION), containsString(text)));

    }

    @Entonces("se valida el {} al intentar autenticarse")
    public void seValidaElAlIntentarAutenticarse(String text) {
        OnStage.theActorInTheSpotlight().should(seeThat(ValidateText.of(TXT_ERROR), containsString(text)));
    }
}
