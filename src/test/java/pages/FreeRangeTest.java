package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

public class FreeRangeTest {
    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        // inicializar el webdriver para chrome
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
    }

    @Test
    public void navegamosAFreeRangeTesters() {
        //Navega a la página Web
        driver.get("https://www.freerangetesters.com/");
    }

    @AfterMethod
    public void tearDown() {
        //cierra el navegador
        if (driver != null) {
            driver.quit();
        }
    }
}
