package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ContextMenuPage extends BasePage {

    public ContextMenuPage(WebDriver driver) {
        super(driver);
    }

    // Переход на страницу с контекстным меню
    public void navigateToPage() {
        driver.get(BASE_URL + "context_menu");
    }

    // Выполняем клик правой клавишей мыши по квадратной области
    public void performRightClick() {
        actions
                .moveToElement(driver.findElement(By.id("hot-spot")))
                .contextClick()
                .perform();
    }

    // Читаем всплывающее сообщение и закрываем его
    public String readAlertAndClose() {
        Alert alert = driver.switchTo().alert();
        String alertText = alert.getText();
        alert.accept();
        return alertText;
    }
}