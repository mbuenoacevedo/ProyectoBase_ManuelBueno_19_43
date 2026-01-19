package pages;


import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PerfilQANovaPage {


    WebDriver driver;

    public PerfilQANovaPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }


    //titulo pagina perfil
    @FindBy(xpath = "//*[contains(text(), 'Detalles de usuario')]")
    WebElement paginaPerfil;

    //pais
    @FindBy(xpath = "/html/body/div[2]/div[3]/div[1]/div[2]/div/section/div/div/div/section[1]/div/ul/li[3]/dl/dd")
    WebElement pais;

    public void validarIngresoPaginaPerfil(){
        if(!paginaPerfil.isDisplayed()){
            Assert.fail("No se encuentra la pagina de perfil");
        }
    }

    public void validarPais(String txt){
        Assert.assertEquals(pais.getText(), txt);
    }

}