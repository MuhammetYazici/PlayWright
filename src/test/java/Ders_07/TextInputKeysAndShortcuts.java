package Ders_07;

import com.microsoft.playwright.*;

import java.awt.*;

public class TextInputKeysAndShortcuts {
    public static void main(String[] args) {

        Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
        int widht = (int) dimension.getWidth();
        int height = (int) dimension.getHeight();

        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page = browser.newPage();
        page.setViewportSize(widht, height);

        page.navigate("https://www.ebay.com/");

        Locator gotoButton = page.getByText("Go to homepage");
        if (gotoButton.isVisible()) {
            gotoButton.click();
        }

        Locator closeButton = page.getByLabel("Dismiss");
        if (closeButton.isVisible()) {
            closeButton.click();
        }

        // Text input
        Locator searchBox = page.getByPlaceholder("Search for anything");
        searchBox.fill("bicycle");

        // keys and shortcuts
        searchBox.press("Enter"); // press metodu klavyeden  işlem yapmamızı sağlar

        // page.keyboard().press("Enter"); // 36. satırın farklı bir yazımı klavyeden işlem yapmak konusunda

        page.waitForTimeout(3000);

        page.close();
        browser.close();
        playwright.close();










    }
}
