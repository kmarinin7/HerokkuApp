package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FramesPage extends BasePage {

    public FramesPage(WebDriver driver) {
        super(driver);
    }

    // Заходим на страницу с фреймом
    public void goToFramesPage() {
        driver.get(BASE_URL + "iframe");
    }

    // Переключаемся внутрь встроенного окна
    public void enterInsideFrame() {
        driver.switchTo().frame("mce_0_ifr");
    }

    // Забираем содержимое из фрейма
    public String extractFrameContent() {
        return driver.findElement(By.xpath("//body")).getText();
    }
}