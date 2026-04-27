package tests;

import org.testng.annotations.Test;

/*
b. Dynamic Controls

- нажать на кнопку Remove около чекбокса
- дождаться надписи “It’s gone”
- проверить, что чекбокса нет
- найти инпут
- проверить, что он disabled
- нажать на кнопку
- дождаться надписи “It's enabled!”
- проверить, что инпут enabled
 */

public class DynamicControlsTest extends BaseTest {

    @Test
    public void shouldEnableInputAfterRemovingCheckbox() {
        dynamicControlsPage.openDynamicPage();
        dynamicControlsPage.pressRemoveButton();
        dynamicControlsPage.waitForRemovalMessage();
        dynamicControlsPage.ensureCheckboxAbsent();
        dynamicControlsPage.verifyFieldBlocked();
        dynamicControlsPage.pressEnableButton();
        dynamicControlsPage.waitForActivationMessage();
        dynamicControlsPage.verifyFieldActive();
    }
}