import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestesAutomatizados {

    private WebDriver driver;

    @Before
    public void abrirNavegador() {
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
    }



    // 1) Cenário de sucesso
    @Test
    public void testeLoginSucesso() {
        Assert.assertEquals("https://www.saucedemo.com/", driver.getCurrentUrl());
        Assert.assertEquals("Swag Labs", driver.getTitle());

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        Assert.assertEquals("https://www.saucedemo.com/inventory.html", driver.getCurrentUrl());
        Assert.assertTrue(driver.findElement(By.id("shopping_cart_container")).isDisplayed());
    }



    // 2) Exceção: usuário inválido
    @Test

    public void testeLoginUsuarioInvalido() {
        
        driver.findElement(By.id("user-name")).sendKeys("usuario_invalido");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        String mensagemErro = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();

        Assert.assertTrue(mensagemErro.contains("Username and password do not match"));
        Assert.assertEquals("https://www.saucedemo.com/", driver.getCurrentUrl());
    }



    // 3) Exceção: senha inválida
    @Test
    public void testeLoginSenhaInvalida() {
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("senha_errada");
        driver.findElement(By.id("login-button")).click();

        String mensagemErro = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();

        Assert.assertTrue(mensagemErro.contains("Username and password do not match"));
        Assert.assertEquals("https://www.saucedemo.com/", driver.getCurrentUrl());
    }

    // 4) Exceção: campos vazios
    @Test
    public void testeLoginCamposVazios() {
        driver.findElement(By.id("login-button")).click();

        String mensagemErro = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();

        Assert.assertTrue(mensagemErro.contains("Username is required"));
        Assert.assertEquals("https://www.saucedemo.com/", driver.getCurrentUrl());
    }
}