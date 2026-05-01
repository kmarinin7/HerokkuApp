import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

/*
8. * Notification Messages - кликнуть на кнопку, дождаться появления
нотификации, проверить соответствие текста ожиданиям
 */

public class NotificationMessagesTest {

    @Test
    public void checkNotificationMessages() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--incognito");
        options.addArguments("--disable-notifications");
        WebDriver driver = new ChromeDriver(options);
        SoftAssert softAssert = new SoftAssert();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://the-internet.herokuapp.com/notification_message_rendered");


        driver.findElement(By.linkText("Click here")).click();

        // Ждём появления нотификации
        WebElement notification = driver.findElement(By.id("flash"));
        String text = notification.getText();


        String expectedText1 = "Action successful\n×";
        String expectedText2 = "Action unsuccesful, please try again\n×";

        // Проверяем соответствие текста
        boolean isCorrect = text.equals(expectedText1) || text.equals(expectedText2);
        softAssert.assertTrue(isCorrect, "Текст нотификации не соответствует. Найден: " + text);

        driver.quit();
        softAssert.assertAll();
    }
}