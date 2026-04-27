package tests;

import org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;

/*
c. File Upload

- загрузить файл
- проверить, что имя файла на странице совпадает с именем
загруженного файла
 */

public class UploadTest extends BaseTest {

    @Test
    public void shouldUploadFileSuccessfully() {
        uploadPage.openUploadSection();
        uploadPage.sendFileForUpload("emptyFile.txt");
        String uploadedFileName = uploadPage.getUploadedFileTitle();
        assertEquals(uploadedFileName, "emptyFile.txt");
    }
}