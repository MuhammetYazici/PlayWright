package Ders_07;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.SelectOption;

import java.awt.*;

public class DropDownMenu {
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

        page.waitForTimeout(5000);
        Locator closeButton = page.getByLabel("Dismiss");
        if (closeButton.isVisible()) {
            closeButton.click();
        }

        // selectOptions
        Locator selectCategories = page.getByLabel("Select a category for search").first();

        // select By value
        selectCategories.selectOption("58058");
        page.waitForTimeout(3000);

        // select By label
        selectCategories.selectOption(new SelectOption().setLabel("Books"));
        page.waitForTimeout(3000);

        page.close();
        browser.close();
        playwright.close();
    }
}
