package steps;

import hooks.Hooks;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pages.LoginQANovaPage;

public class LoginQaNovaSteps {

    private LoginQANovaPage loginQANovaPage = new LoginQANovaPage(Hooks.getDriver());

    @Given("ingreso a la url {string}")
    public void ingresoALaUrl(String arg0) {
        Hooks.getDriver().get(arg0);
        loginQANovaPage.validarIngresoPagina();
    }

    @When("presiono el boton de log in")
    public void presionoElBotonDeLogIn() {
        loginQANovaPage.clicBotonLogin();
    }

    @And("ingreso el email {string}")
    public void ingresoElEmail(String arg0) {
        loginQANovaPage.ingresarMail(arg0);
    }


    @And("ingreso el password {string}")
    public void ingresoElPassword(String arg0) {
        loginQANovaPage.ingresarCorreo(arg0);
    }


    @And("presiono el boton log in")
    public void presionoElBotonLogIn() {
        loginQANovaPage.clicBotonLoginIngreso();
    }

    @And("hago clic en el dropdown de QA")
    public void hagoClicEnElDropdownDeQA() {
        loginQANovaPage.clicLogoQa();
    }

    @And("selecciono la opcion perfil")
    public void seleccionoLaOpcionPerfil() {
        loginQANovaPage.seleccionarOpcionPerfil();
    }

}