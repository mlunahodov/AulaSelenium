import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class aulaTest {

    @Test
    public void loginTest(){

        //Dado: que esteja na página saucedemo.com
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        assert driver.getCurrentUrl().equals("https://www.saucedemo.com/");
        assert driver.getTitle().equals("Swag Labs");

        //Quando: Inserido dados de usuário e senha válidos
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();


        //Então: deverá ser redirecionado para essa página https://www.saucedemo.com/inventory.html
        assert driver.getCurrentUrl().equals("https://www.saucedemo.com/inventory.html");
        assert driver.findElement(By.id("shopping_cart_container")).isDisplayed();

        driver.quit();

    }

    @Test
    public void loginTesteFail() {

        // Dado: que esteja na página https://www.saucedemo.com/

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        assert driver.getCurrentUrl().equals("https://www.saucedemo.com/");

        // Quando: inserido dados de usuário invalido e senha inválido

        driver.findElement(By.id("user-name")).sendKeys("user");
        driver.findElement(By.id("password")).sendKeys("password");
        driver.findElement(By.id("login-button")).click();



        driver.findElement(By.xpath("//h3[text()='Epic sadface: Username and password do not match any user in this service']"));

        driver.quit();
    }

    @Test
    public void loginCamposVaziosFail() {
        // Dado: que esteja na página https://www.saucedemo.com/
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        assert driver.getCurrentUrl().equals("https://www.saucedemo.com/");

        // Quando: os campos estiverem vazios
        driver.findElement(By.id("login-button")).click();

        // Então: recebe menssagem de erro

        driver.findElement(By.xpath("//h3[text()='Epic sadface: Username is required']"));

        driver.quit();
    }


    @Test
    public void loginSenhaVaziaFail() {

        //Dado: que esteja na página saucedemo.com
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        assert driver.getCurrentUrl().equals("https://www.saucedemo.com/");
        assert driver.getTitle().equals("Swag Labs");

        //Quando: Inserido username válido e deixado campo password vazio
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("login-button")).click();

        //Então: deverá fechar a label de erro
        driver.findElement(By.className("error-button")).click();

        driver.quit();
    }


}

