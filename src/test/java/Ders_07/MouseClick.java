package Ders_07;

import com.microsoft.playwright.*;

import java.awt.*;

public class MouseClick {
    public static void main(String[] args) {

        Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
        int widht = (int) dimension.getWidth();
        int height = (int) dimension.getHeight();

        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page = browser.newPage();
        page.setViewportSize(widht, height);

        page.navigate("https://demoqa.com/buttons");

        // generic click
        Locator clickMe = page.getByText("Click Me").last();
        clickMe.click();

        page.waitForTimeout(2000);

        // double click
        Locator dbclick = page.getByText("Double Click Me");
        dbclick.dblclick();

        page.waitForTimeout(2000);

        // hover
        Locator rightClick = page.getByText("Right Click Me");
        rightClick.hover();

        page.waitForTimeout(2000);
        page.close();
        browser.close();
        playwright.close();
    }
}
