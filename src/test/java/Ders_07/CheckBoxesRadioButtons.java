package Ders_07;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

import java.awt.*;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CheckBoxesRadioButtons {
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

        Locator register = page.getByText("register").first();
        register.click();

        // Checkboxes and Radiobuttons
        Locator businessButton = page.getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName("Stay signed in"));

        businessButton.check(); // .click() sadece elemana bir kere tıklar. Eğer eleman zaten seçiliyse, tıklamak o seçimi kaldırabilir.
                                // .check() ise akıllıdır! Eleman zaten seçiliyse hiçbir şey yapmaz (dokunmaz). Eleman seçili değilse tıklar ve seçili hale getirir.
        assertThat(businessButton).isChecked();
        page.waitForTimeout(3000);
/*
        businessButton.setChecked(true);
        assertThat(businessButton).isChecked(); üstteki kodla aynı setChecked , check gibi çalışır
        page.waitForTimeout(3000);
*/
        page.close();
        browser.close();
        playwright.close();
    }
}
