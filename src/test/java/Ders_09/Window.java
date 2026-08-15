package Ders_09;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import java.awt.*;

public class Window {
    public static void main(String[] args) {

        Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
        int widht = (int) dimension.getWidth();
        int height = (int) dimension.getHeight();

        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page = browser.newPage();
        page.setViewportSize(widht,height);

        page.navigate("http://demoqa.com/browser-windows");

        // get popup yeni pencere açma ! yeni sekme açmaya benziyor
        Page popup = page.waitForPopup(() ->{
            page.getByText("New Window").first().click();
        });
        popup.waitForLoadState();
        popup.waitForTimeout(3000);

        page.bringToFront();

        popup.close();
        page.close();
        browser.close();
        playwright.close();

    }
}
