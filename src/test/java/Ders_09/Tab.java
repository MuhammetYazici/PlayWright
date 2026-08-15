package Ders_09;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import java.awt.*;

public class Tab {
    public static void main(String[] args) {

        Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
        int widht = (int) dimension.getWidth();
        int height = (int) dimension.getHeight();

        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page = browser.newPage();
        page.setViewportSize(widht,height);

        page.navigate("http://the-internet.herokuapp.com/windows");

        // Yeni sekmeye geçme

        Page newPage = page.context().waitForPage(() -> {// page.context() kımında eğer sadece context olursa bu gizli sekmede açmak içindir gizli sekmede açmamak için sayfa değişkeni (page) ile kullanılmalıdır
                                                         // waitForPage ise sayfa yüklenene kadar bekle anlamına gelir
            page.getByText("Click Here").click();  // sayfadan yeni sekme açmak için butona tıklama
        });
        newPage.waitForLoadState(); // yeni sayfa yüklenene kadar bekle
        newPage.setViewportSize(widht,height);

        System.out.println("Yeni sayfa title : "+ newPage.title());

        newPage.waitForTimeout(2000);

        // Eski sekmeye geri dönme
        page.bringToFront(); // bringToFront ön tarafa getir anlamına geliyor

        page.close();
        browser.close();
        playwright.close();

    }
}
