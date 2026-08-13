package Ders_06;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.*;

import javax.tools.Tool;
import java.awt.*;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class PageAssertions {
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
        // page Assertion : has url ve has title katı asserte sahip birebir olmalı
        // has Url : sayfanın urlini kontrol eder
        assertThat(page).hasURL("https://www.ebay.com/");

        // has title : sayfanın başlığını kontrol eder
        assertThat(page).hasTitle("Electronics, Cars, Fashion, Collectibles & More | eBay");

        // not : title ya url gibi kontrol ettiğimiz her ne ise yok mu şeklinde kontrol eder yani title da test yok mu / değilse şeklinde
        assertThat(page).not().hasTitle("test");

        page.close();
        browser.close();
        playwright.close();

    }


}
