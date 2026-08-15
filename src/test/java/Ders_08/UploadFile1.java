package Ders_08;

import com.microsoft.playwright.*;

import java.awt.*;
import java.nio.file.Path;
import java.nio.file.Paths;

public class UploadFile1 {
    public static void main(String[] args) {

        Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
        int widht = (int) dimension.getWidth();
        int height = (int) dimension.getHeight();

        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page = browser.newPage();
        page.setViewportSize(widht,height);

        page.navigate("http://the-internet.herokuapp.com/upload");

        // input tag i olan durumlarda Select one file ve Select multiple files kullanılır

        // select one file : bir dosya ekleme işlemi

        Locator selectButton = page.locator("input[id='file-upload']");
        String dosyaYolu = System.getProperty("user.home") + "\\IdeaProjects\\Proje250824_1\\PlayWright\\src\\test\\java\\Utilities\\some.file1";
        selectButton.setInputFiles(Paths.get(dosyaYolu));

        page.waitForTimeout(3000);

        Locator uploadButton = page.locator("input[id='file-submit']");
        uploadButton.click();

        page.close();
        browser.close();
        playwright.close();

    }
}
