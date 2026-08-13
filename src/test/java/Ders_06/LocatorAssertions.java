package Ders_06;

import com.microsoft.playwright.*;

import java.awt.*;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LocatorAssertions {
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
        // locator Assertion

        // containsText : locator içerisinde girdiğimiz kısım var mı şeklinde kontrol has title daki gibi hepsinin olmasına gerek yok girdiğimiz kadarı olması yeterli
        Locator sing_in = page.getByText("Sign in").first();
        assertThat(sing_in).containsText("Sign");

        // has attribute : bu assertte aldığımız locatorın içinde attribute ve valuesini kontrol ediyoruz var mı şeklinde
        Locator searcBox = page.getByPlaceholder("Search for anything");
        assertThat(searcBox).hasAttribute("name", "_nkw");

        // hasText : metnin tamamını vermek gerekiyor
        Locator register = page.getByText("register").first();
        assertThat(register).hasText("register");

        // isEditable : Düzenlenebilir mi şeklinde kontrol
        assertThat(searcBox).isEditable();
        System.out.println(searcBox.isEditable());

        // isEmpty : Girdiğimiz locatorın içi boş mu şeklinde kontrol ediyor
        assertThat(searcBox).isEmpty();

        // isVisible : Girilen locator ekranda gözükür durumda mı kontrolü
        assertThat(searcBox).isVisible();

        page.close();
        browser.close();
        playwright.close();


    }
}
