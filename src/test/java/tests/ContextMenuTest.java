package tests;

import org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;

/*
В проект HerokuApp добавить тесты для следующих страниц:
a. Context Menu

- правый клик по элементу
- валидация текста на алерте
- закрытие алерта
 */

public class ContextMenuTest extends BaseTest {

    @Test
    public void shouldOpenAlertOnRightClick() {
        contextMenuPage.navigateToPage();
        contextMenuPage.performRightClick();
        String alertMessage = contextMenuPage.readAlertAndClose();
        assertEquals(alertMessage, "You selected a context menu");
    }
}