package pages;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginQANovaPage {

    WebDriver driver;

    public LoginQANovaPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    //Boton log in
    @FindBy(xpath = "/html/body/div[4]/nav/div/div[3]/div/div/span/a")
    WebElement btnLogin;

    //input mail
    @FindBy(id = "username")
    WebElement inputMail;

    //input password
    @FindBy(id = "password")
    WebElement inputPassword;

    //Boton log in
    @FindBy(id = "loginbtn")
    WebElement btnLoginCredenciales;

    //logo QA
    @FindBy(xpath = "/html/body/div[4]/nav/div/div[3]/div/div/div/a/span/span/span/span")
    WebElement logoQA;

    //opcion perfil
    @FindBy(xpath = "//a[@href=\"https://lms.novalearning.cl/user/profile.php\"]")
    WebElement opcionPerfil;

    //titulo pagina perfil
    @FindBy(xpath = "//*[contains(text(), 'Detalles de usuario')]")
    WebElement paginaPerfil;

    //pais
    @FindBy(xpath = "/html/body/div[2]/div[3]/div[1]/div[2]/div/section/div/div/div/section[1]/div/ul/li[3]/dl/dd")
    WebElement pais;


    public void validarIngresoPagina(){
        if(!btnLogin.isDisplayed()){
            Assert.fail("No se encuentra pagina principal");
        }
    }

    public void clicBotonLogin(){
        btnLogin.click();
        esperar();
    }

    public void ingresarMail(String txt){
        inputMail.sendKeys(txt);
        esperar();
    }

    public void ingresarCorreo(String txt){
        inputPassword.sendKeys(txt);
        esperar();
    }

    public void clicBotonLoginIngreso(){
        btnLoginCredenciales.click();
        esperar();
    }

    public void clicLogoQa(){
        logoQA.click();

    }

    public void seleccionarOpcionPerfil(){
        opcionPerfil.click();
        esperar();
    }

    public void esperar(){
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
