package Ders_12;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

import java.awt.*;
import java.nio.file.Path;
import java.nio.file.Paths;

public class DownloadSaveAs {

    public static void main(String[] args) {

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

        String filePath = System.getProperty("user.home") + "\\Yeni klasör\\";

        download.saveAs(Paths.get(filePath, download.suggestedFilename())); // download.suggestedFilename() kodu kaydedeceğimiz dosyaya otomatik isimlendirme atıyor
        // download.saveAs(Paths.get(filePath)) indirdiğimiz dosyayı verdiğimiz path e kaydediyoruz

        page.close();
        browser.close();
        playwright.close();
    }
}
