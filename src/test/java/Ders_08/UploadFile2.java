package Ders_08;

import com.microsoft.playwright.*;

import java.awt.*;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Locale;

public class UploadFile2 {
    public static void main(String[] args) {

        Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
        int widht = (int) dimension.getWidth();
        int height = (int) dimension.getHeight();

        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page = browser.newPage();
        page.setViewportSize(widht,height);

        page.navigate("http://demo.automationtesting.in/FileUpload.html");

        // input tag i olan durumlarda Select one file ve Select multiple files kullanılır

        // select multiple files : çoklu dosya göndermek istediğimizde kullanılır

        Locator selectFileButton = page.locator("input[id='input-4']");
        String dosyaYolu = System.getProperty("user.home") + "\\IdeaProjects\\Proje250824_1\\PlayWright\\src\\test\\java\\Utilities\\some.file1";
        String dosyaYolu2 = System.getProperty("user.home") + "\\IdeaProjects\\Proje250824_1\\PlayWright\\src\\test\\java\\Utilities\\some.file2";

        selectFileButton.setInputFiles(new Path[] {Paths.get(dosyaYolu),Paths.get(dosyaYolu2)});

        page.waitForTimeout(3000);

        Locator uploadButton = page.getByTitle("Upload selected files");
        uploadButton.click();

        page.close();
        browser.close();
        playwright.close();
    }
}
