package Ders_04;

import com.microsoft.playwright.*;

import java.awt.*;

public class OtherLocators {
    public static void main(String[] args) {

        Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
        int widht = (int) dimension.getWidth();
        int height = (int) dimension.getHeight();

        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page = browser.newPage();
        page.setViewportSize(widht,height);

        page.navigate("https://getir.com/");

        // css matching by text
        // 1. has-text : metnin tamamını aramaz, aranılan ifadenin tag in içinde geçiyor olması gerekir
        // Sayfada <h5>Giriş yap veya kayıt ol</h5> varsa bunu bulur.
        // Ama sayfada <h5>Lütfen Giriş yap veya kayıt ol butonuna basın</h5> yazıyorsa bunu da bulur.
        Locator loginHasText = page.locator("h5:has-text('Giriş yap veya kayıt ol')");
        System.out.println("loginHasText : "+ loginHasText.innerText());

        // 2. text : metnin birebir aynı olmasını şart koşar
        // Sayfada <h5>Giriş yap veya kayıt ol</h5> varsa bunu bulur.
        // Ancak sayfada <h5>Lütfen Giriş yap veya kayıt ol</h5> yazıyorsa bulamaz (çünkü başında "Lütfen" kelimesi fazladan vardır).
        Locator loginText = page.locator("h5:text('Giriş yap veya kayıt ol')");
        System.out.println("loginText : "+loginText.innerText());

        // CSS: elements matching one of the conditions : karşılaştırmalı durumlarda
        Locator phoneNumber = page.locator("button:has-text('Telefon numarası ile devam et'),button:has-text('login button')");
        System.out.println("phoneNumber : "+ phoneNumber.innerText());

        // CSS: pick n-th match from the query result : locatorlarda indexe göre alacaksak kullanılır
        Locator loginButton = page.locator(":nth-match(:text('Giriş yap'),1)");
        System.out.println("loginbutton : "+ loginButton.innerText());
        loginButton.click();

        page.waitForTimeout(3000);

        // id, data-testid, data-test selectors : [data-testid="modal"] [data-testid="input"]
        Locator phoneNumber2 = page.locator( "data-testid=modal").locator("data-testid=input");
        System.out.println("phoneNumber2 : "+ phoneNumber2.innerText());

        // xpath
        Locator loginContinueButton = page.locator("(//button[@type='submit'])[2]");
        System.out.println("loginContinueButton : "+loginContinueButton.innerText());
        loginContinueButton.click();

        page.close();
        browser.close();
        playwright.close();


    }
}
