package Ders_12;

import java.awt.*;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

public class DownloadTitleUrlPage {
    public static void main(String[] args) throws  InterruptedException, IOException {

        Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
        int widht = (int) dimension.getWidth();
        int height = (int) dimension.getHeight();

        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page = browser.newPage();

        page.setViewportSize(widht,height);
        page.navigate("https://demoqa.com/upload-download");

        Download download =  page.waitForDownload(() -> {
            page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Download")).click();
        });

        System.out.println("page : "+ download.page().title());
        System.out.println("url : " + download.page().url());
        System.out.println("path : "+ download.page().toString()); // toString dosyanın yolunu veriyor
        
        String filepath = System.getProperty("user.home") + "\\Yeni klasör\\file.jpg";

        download.saveAs(Paths.get(filepath));

        page.close();
        browser.close();
        playwright.close();

    }
}
