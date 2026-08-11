package Ders_01;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class TarayiciAcma {
    public static void main(String[] args) {

        Playwright playwright = Playwright.create(); // playwright framework ünü kullanabilmek için playwright nesnesi oluşturup Playwright.create() etmek gerekiyor
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false)); // Browser nesnesini tarayıcı oluşturmak için oluşturuyoruz
        // setHeadless(false) tarayıcıyı açmak için kullanılır
        Page page = browser.newPage(); // page browserda yeni bir sayfa oluşturmak için nesne oluşturulur
        page.navigate("http://playwright.dev"); // navigate() gitmek istediğimiz sayfanın url ini gireriz
        System.out.println(page.title());

        page.close(); //
        browser.close(); // page, browser ve playwright yi kapatmasak kendi kendine otomatik olarak kapatmaz
        playwright.close();  // bunu sürekli yapmamak için try kullanılır

        try (Playwright playwright1 = Playwright.create()){
            Browser browser1 = playwright1.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
            Page page1 = browser1.newPage();
            page1.navigate("https://aistager.ai/tr");
            page1.waitForTimeout(5000); // sayfa kendine gelsin diye 5 saniye bekleme Thread.sleep() gibi
            System.out.println(page1.title());
        }
    }
}
