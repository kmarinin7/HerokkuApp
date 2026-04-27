package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DynamicControlsPage extends BasePage {

    public DynamicControlsPage(WebDriver driver) {
        super(driver);
    }

    // Открываем страницу с динамическими элементами
    public void openDynamicPage() {
        driver.get(BASE_URL + "dynamic_controls");
    }

    // Нажимаем на кнопку удаления
    public void pressRemoveButton() {
        driver.findElement(By.xpath("//button[text()='Remove']")).click();
    }

    // Нажимаем на кнопку активации
    public void pressEnableButton() {
        driver.findElement(By.xpath("//button[text()='Enable']")).click();
    }

    // Убеждаемся, что чекбокс пропал со страницы
    public void ensureCheckboxAbsent() {
        wait.until(ExpectedConditions.invisibilityOfElementLocated
                (By.xpath("//input[@type='checkbox']")));
    }

    // Ждём, пока появится фраза "It's gone!"
    public void waitForRemovalMessage() {
        wait.until(ExpectedConditions.textToBe
                (By.xpath("//p[@id='message']"), "It's gone!"));
    }

    // Ждём, пока появится фраза "It's enabled!"
    public void waitForActivationMessage() {
        wait.until(ExpectedConditions.textToBe
                (By.xpath("//p[@id='message']"), "It's enabled!"));
    }

    // Проверяем, что поле ввода заблокировано
    public void verifyFieldBlocked() {
        driver.findElement(By.xpath("//input[@type='text' and @disabled]"));
    }

    // Проверяем, что поле ввода активно
    public void verifyFieldActive() {
        driver.findElement(By.xpath("//input[@type='text' and not(@disabled)]"));
    }
}