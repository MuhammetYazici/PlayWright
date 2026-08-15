package Ders_10;

import com.microsoft.playwright.*;

import java.awt.*;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

public class ScreenShot {
    public static void main(String[] args) {

        Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
        int widht = (int) dimension.getWidth();
        int height = (int) dimension.getHeight();

        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page = browser.newPage();
        page.setViewportSize(widht,height);

        page.navigate("https://www.ebay.com/");

        Locator gotoButton = page.getByText("Go to homepage");
        if (gotoButton.isVisible()) {
            gotoButton.click();
        }

        Locator closeButton = page.getByLabel("Dismiss");
        if (closeButton.isVisible()) {
            closeButton.click();
        }

        String tarih = new SimpleDateFormat("_hh_mm_ss_ddMMyyy").format(new Date());
        String dosyayolu = "src/test/java/Utilities/screenShot/" + tarih +".jpg";

        // Ekran resmi alma
        //page.screenshot(new Page.ScreenshotOptions()
        //        .setPath(Paths.get(dosyayolu)));

        // Full ekran resmi alma
        //page.screenshot(new Page.ScreenshotOptions()
        //        .setPath(Paths.get(dosyayolu)).setFullPage(true));

        // elementin ekran resminin çekme
        Locator screenBox = page.getByPlaceholder("Search for anything").first();
       // screenBox.screenshot( new Locator.ScreenshotOptions().setPath(Paths.get(dosyayolu)));

        // ekranda görüntüsü belirtmek istediğimiz alanın screenshot ı renklendirme
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(dosyayolu)).setMask(Arrays.asList(screenBox)));

        page.close();
        browser.close();
        playwright.close();

    }
}
