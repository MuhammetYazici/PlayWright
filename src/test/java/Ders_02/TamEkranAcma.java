package Ders_02;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import java.awt.*;

public class TamEkranAcma {
    public static void main(String[] args) {

        Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize(); // Dimension clasından oluşturduğumuz nesneye ana ekranımızın uzunluklarını otomatik olarak alıyor
        // aldığı genişlik ve yüksekliğini değerlerini değişkenlere atıyoruz
        int weight = (int) dimension.getWidth();
        int height = (int) dimension.getHeight();


        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                .setHeadless(false));

        Page page = browser.newPage();
        page.navigate("http://playwright.dev");

        page.setViewportSize(weight,height); // setViewportSize() ile ekranın genişlik ve yükseklik değerini vererek tam ekran moduna geçiyoruz

        page.waitForTimeout(3000);

        page.close();
        browser.close();
        playwright.close();

    }
}
