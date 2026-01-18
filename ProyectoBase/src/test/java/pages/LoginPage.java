package pages;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    //input username
    @FindBy(id = "user-name")
    WebElement inputUsername;

    //input password
    @FindBy(id = "password")
    WebElement inputPassword;

    //boton login
    @FindBy(id = "login-button")
    WebElement btnLogin;

    //mensaje error
    @FindBy(css = "h3[data-test='error']")
    WebElement msgError;


    public void ingresarUsername(String userName) {
        inputUsername.sendKeys(userName);
    }

    public void ingresarPassword(String password) {
        inputPassword.sendKeys(password);
    }

    public void clicBotonLogin(){
        btnLogin.click();
    }

    public void validarError(String mensaje){
        try {
            if (msgError.isDisplayed()) {
                System.out.println("Elemento encontrado correctamente.");
                if(!msgError.getText().equals(mensaje)){
                    Assert.fail("El título no coincide: Obtenido: " + msgError.getText() + " / Esperado: " + mensaje);

                }
            } else {
                Assert.fail("El mensaje de error está en la página pero no es visible.");
            }
        } catch (Exception e) {
            Assert.fail("Validación Fallida: No se encontró el elemento de error en la página.");
        }
    }

}
