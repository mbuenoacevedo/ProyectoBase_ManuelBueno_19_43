package pages;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductosPage {

    WebDriver driver;

    public ProductosPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    //titulo Products
    @FindBy(xpath = "//span[@class='title']")
    WebElement productsTitulo;

    public void validarIngresoPaginaProductos(){
        try {
            if (productsTitulo.isDisplayed()) {
                System.out.println("Elemento encontrado correctamente.");
            } else {
                Assert.fail("El título de productos está en la página pero no es visible.");
            }
        } catch (Exception e) {
            Assert.fail("Validación Fallida: No se encontró el elemento de título en la página.");
        }
    }

    public void validarTituloPagina(String txt){
        if(!productsTitulo.getText().equals(txt)){
            Assert.fail("El título no coincide: Obtenido: " + productsTitulo.getText() + " / Esperado: " + txt);

        }
    }
}
