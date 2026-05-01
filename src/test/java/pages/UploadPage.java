package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.io.File;

public class UploadPage extends BasePage {

    public UploadPage(WebDriver driver) {
        super(driver);
    }

    // Открываем страницу для отправки файлов
    public void openUploadSection() {
        driver.get(BASE_URL + "upload");
    }

    // Отправляем файл на сервер, указываем его имя
    public void sendFileForUpload(String fileName) {
        File file = new File("src/test/resources/" + fileName);
        driver.findElement(By.cssSelector("[type=file]"))
                .sendKeys(file.getAbsolutePath());
        driver.findElement(By.cssSelector("[type=submit]")).click();
    }

    // Получаем название загруженного файла для проверки
    public String getUploadedFileTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated
                (By.cssSelector("[class='panel text-center']"))).getText();
    }
}