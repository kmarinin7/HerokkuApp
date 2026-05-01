package tests;

import org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;

/*
d. Frames

- Открыть iFrame
- Проверить, что текст внутри параграфа равен “Your content
goes here.”
 */

public class FramesTest extends BaseTest {

    @Test
    public void shouldMatchContentInsideIframe() {
        framesPage.goToFramesPage();
        framesPage.enterInsideFrame();
        String frameContent = framesPage.extractFrameContent();
        assertEquals(frameContent, "Your content goes here.");
    }
}