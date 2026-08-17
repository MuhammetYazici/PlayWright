package Ders_14;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

import java.awt.*;
import java.nio.file.Paths;

public class TraceViewer {
    public static void main(String[] args) {

        Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
        int widht = (int) dimension.getWidth();
        int height = (int) dimension.getHeight();

        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

        BrowserContext context = browser.newContext();

        // 1. Trace Kaydını Başlat
        context.tracing().start(new Tracing.StartOptions()
                .setScreenshots(true) // Her adımın ekran görüntüsünü al
                .setSnapshots(true)   // Sayfanın o anki HTML/DOM kopyasını al
                .setSources(true));   // Java kaynak kodunu trace paneline ekle

        Page page = context.newPage();
        page.navigate("https://getir.com/");

        Locator phoneNumber = page.getByRole(AriaRole.TEXTBOX,new Page.GetByRoleOptions().setName("Telefon Numarası"));
        System.out.println("Phone Number : "+phoneNumber.innerText());
        phoneNumber.click();
        phoneNumber.fill("590-345"); // fill doldurmak anlamında

        page.waitForTimeout(3000);

        // 2. Trace Kaydını Durdur ve Dosyaya Kaydet (.zip)
        context.tracing().stop(new Tracing.StopOptions().setPath(Paths.get("trace.zip")));

        context.close();
        page.close();
        browser.close();
        playwright.close();

    }
}
