import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;
import java.util.List;

/*
3. Dropdown - Взять все элементы дроп-дауна и проверить их наличие.
Выбрать первый, проверить, что он выбран, выбрать второй, проверить, что он выбран
 */

public class DropdownTest {

    @Test
    public void checkDropdown() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--incognito");
        options.addArguments("--disable-notifications");
        WebDriver driver = new ChromeDriver(options);
        SoftAssert softAssert = new SoftAssert();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://the-internet.herokuapp.com/dropdown");

        WebElement dropdownElement = driver.findElement(By.id("dropdown"));
        Select select = new Select(dropdownElement);

        // Взять все элементы
        List<WebElement> options2 = select.getOptions();
        softAssert.assertEquals(options2.size(), 3);

        // Выбрать первый
        select.selectByIndex(1);
        WebElement selectedOption1 = select.getFirstSelectedOption();
        softAssert.assertEquals(selectedOption1.getText(), "Option 1");

        // Выбрать второй
        select.selectByIndex(2);
        WebElement selectedOption2 = select.getFirstSelectedOption();
        softAssert.assertEquals(selectedOption2.getText(), "Option 2");

        driver.quit();
        softAssert.assertAll();
    }
}
