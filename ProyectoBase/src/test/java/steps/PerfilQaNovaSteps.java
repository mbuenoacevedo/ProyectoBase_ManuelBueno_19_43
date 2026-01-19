package steps;

import hooks.Hooks;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pages.PerfilQANovaPage;

public class PerfilQaNovaSteps {

    private PerfilQANovaPage perfilQANovaPage = new PerfilQANovaPage(Hooks.getDriver());


    @Then("valido que me encuentro en la pagina del perfil")
    public void validoQueMeEncuentroEnLaPaginaDelPerfil() {
        perfilQANovaPage.validarIngresoPaginaPerfil();
    }

    @And("valido que el pais sea {string}")
    public void validoQueElPaisSea(String arg0) {
        perfilQANovaPage.validarPais(arg0);
    }
}
