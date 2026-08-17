package Ders_13;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

import java.awt.*;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Video {

    public static void main(String[] args) {

        // traceViewer : Trace Viewer, Playwright testlerinin adım adım ekran görüntülerini,
        // DOM durumlarını, ağ (network) isteklerini,
        // konsol loglarını ve zaman çizelgesini geriye dönük incelemeni sağlayan bir hata ayıklama (debugging) aracıdır.

        Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
        int widht = (int) dimension.getWidth();
        int height = (int) dimension.getHeight();

        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

        String tarih = new SimpleDateFormat("_hh_mm_ss_ddMMyyy").format(new Date());
        String filePath = System.getProperty("user.dir") + "src/test/java/Utilities/Video/" +tarih;

        BrowserContext context = browser.newContext(new Browser.NewContextOptions() // video kaydı için BrowserContextte tarayıcı
                .setRecordVideoDir(Paths.get(filePath)) // video kaydı almak için setRecordVideoDir kullanıyoruz
                .setScreenSize(640,480));

        Page page = context.newPage();; // video kayıd oluşturduğumuz tarayıcıdan yeni bir sayfa oluşturuyoruz
        page.setViewportSize(widht,height);

        page.navigate("https://getir.com/");

        Locator phoneNumber = page.getByRole(AriaRole.TEXTBOX,new Page.GetByRoleOptions().setName("Telefon Numarası"));
        System.out.println("Phone Number : "+phoneNumber.innerText());
        phoneNumber.click();
        phoneNumber.fill("590-345");

        page.waitForTimeout(2000);

        Path path =page.video().path(); // videonun kaydedildiği dosya yolunu alıyoruz
        System.out.println("video yolu : "+path);

        context.close();
        page.close();
        page.video().saveAs(Paths.get(filePath+"test")); // videonun adını değiştirebiliyoruz ama bunu sayfayı kapattıktan sonra yapabiliyoruz

        page.video().delete(); // video silme işlemi yapılıyor

        browser.close();
        playwright.close();


    }
}
