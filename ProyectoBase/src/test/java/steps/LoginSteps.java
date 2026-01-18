package steps;

import hooks.Hooks;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;
import pages.ProductosPage;

public class LoginSteps {


    private LoginPage loginPage;
    private ProductosPage productosPage = new ProductosPage(Hooks.getDriver());

    @Given("que el usuario esta en la pagina de login de SauceDemo")
    public void queElUsuarioEstaEnLaPaginaDeLoginDeSauceDemo() {
        Hooks.getDriver().get("https://www.saucedemo.com/");
        loginPage = new LoginPage(Hooks.getDriver());
    }

    @When("el usuario ingresa el nombre de usuario {string}")
    public void elUsuarioIngresaElNombreDeUsuario(String arg0) {
        loginPage.ingresarUsername(arg0);
    }

    @And("el usuario ingresa la contrasena {string}")
    public void elUsuarioIngresaLaContrasena(String arg0) {
        loginPage.ingresarPassword(arg0);
    }

    @And("hace clic en el boton de login")
    public void haceClicEnElBotonDeLogin() {
        loginPage.clicBotonLogin();
    }

    @Then("deberia ser redirigido a la pagina de productos")
    public void deberiaSerRedirigidoALaPaginaDeProductos() {
        productosPage.validarIngresoPaginaProductos();
    }

    @And("el encabezado debe decir {string}")
    public void elEncabezadoDebeDecir(String arg0) {
        productosPage.validarTituloPagina(arg0);

    }

    @Then("deberia ver el mensaje de error {string}")
    public void deberiaVerElMensajeDeError(String arg0) {
        loginPage.validarError(arg0);
    }
}
