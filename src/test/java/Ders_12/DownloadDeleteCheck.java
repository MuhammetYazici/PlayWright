package Ders_12;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;


import java.awt.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DownloadDeleteCheck {

    public static void main(String[] args) throws IOException {

        Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
        int widht = (int) dimension.getWidth();
        int height = (int) dimension.getHeight();

        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page = browser.newPage();

        page.setViewportSize(widht,height);
        page.navigate("https://demoqa.com/upload-download");

        Download download = page.waitForDownload(() -> {
            page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Download")).click();
        });

        String tarih = new SimpleDateFormat("_hh_mm_ss_ddMMyyy").format(new Date());
        String filePath = System.getProperty("user.home") + "\\Yeni Klasör\\" +tarih+"\\";

        download.saveAs(Paths.get(filePath, download.suggestedFilename()));

        boolean isFileDownloaded = Files.exists(Paths.get(filePath, download.suggestedFilename()));
        assert isFileDownloaded;
        System.out.println("Dosya Durumu : "+isFileDownloaded);

        Files.deleteIfExists(Paths.get(filePath, download.suggestedFilename()));

        page.close();
        browser.close();
        playwright.close();
    }
}
