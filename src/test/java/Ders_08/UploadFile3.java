package Ders_08;

import com.microsoft.playwright.*;

import java.awt.*;
import java.nio.file.Path;
import java.nio.file.Paths;

public class UploadFile3 {
    public static void main(String[] args) {

        Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
        int widht = (int) dimension.getWidth();
        int height = (int) dimension.getHeight();

        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page = browser.newPage();
        page.setViewportSize(widht,height);

        page.navigate("http://demo.automationtesting.in/FileUpload.html");

        // FileChooser hem input tag i olduğunda hem de input tag i yokken kullanılabilir

        Locator selectButton = page.getByText("Browse …");

        String dosya = System.getProperty("user.home") + "\\IdeaProjects\\Proje250824_1\\PlayWright\\src\\test\\java\\Utilities\\bug.png";

        FileChooser fileChooser = page.waitForFileChooser(() -> {
            selectButton.click();
        });
        fileChooser.setFiles(Paths.get(dosya));

        page.waitForTimeout(3000);

        Locator uploadButton = page.getByTitle("Upload selected files");
        uploadButton.click();

        page.close();
        browser.close();
        playwright.close();

    }
}
