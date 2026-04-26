import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

/*
4. Inputs - Проверить на возможность ввести различные цифровые и
нецифровые значения, используя Keys.ARROW_UP И Keys.ARROW_DOWN
 */

public class InputsTest {

    @Test
    public void checkAddRemoveElement() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--incognito");
        options.addArguments("--disable-notifications");
        WebDriver driver = new ChromeDriver(options);
        SoftAssert softAssert = new SoftAssert();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));



        driver.get("https://the-internet.herokuapp.com/inputs");

// Вводим буквенные значения:
        driver.findElement(By.tagName("input")).sendKeys("qwerty");
        String textValue = driver.findElement(By.tagName("input")).getAttribute("value");
        softAssert.assertEquals(textValue, "");

// Вводим цифровое значение:
        driver.findElement(By.tagName("input")).sendKeys("3");
        String digitValue = driver.findElement(By.tagName("input")).getAttribute("value");
        softAssert.assertEquals(digitValue, "3");

// Увеличиваем на 1:
        driver.findElement(By.tagName("input")).sendKeys(Keys.ARROW_UP);
        String upValue = driver.findElement(By.tagName("input")).getAttribute("value");
        softAssert.assertEquals(upValue, "4");

// Уменьшаем на 1:
        driver.findElement(By.tagName("input")).sendKeys(Keys.ARROW_DOWN);
        String downValue = driver.findElement(By.tagName("input")).getAttribute("value");
        softAssert.assertEquals(downValue, "3");


        driver.quit();
        softAssert.assertAll();
    }
}