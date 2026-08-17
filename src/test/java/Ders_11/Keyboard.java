package Ders_11;

import com.microsoft.playwright.*;

import java.awt.*;

public class Keyboard {
    public static void main(String[] args) {

        Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
        int widht = (int) dimension.getWidth();
        int height = (int) dimension.getHeight();

        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page = browser.newPage();
        page.setViewportSize(widht,height);

        page.navigate("http://demoqa.com/login");

        Locator userName = page.getByPlaceholder("UserName").last();
        userName.click();

        // insertText : Metin eklemek için kullanılır
        page.keyboard().insertText("Muhammet");
        page.waitForTimeout(3000);

        // press : Klavyedeki tuşlara basmak için kullanılır

        page.keyboard().press("Control+A");
        page.keyboard().press("Backspace");

        page.keyboard().type("Mustafa");
        page.waitForTimeout(2000);

        for (int i = 0; i < "Mustafa".length(); i++) { // For ile silme işlemi yapılabilir
            page.keyboard().press("Backspace");
        }
        page.waitForTimeout(2000);

        // type : metin girmek için kullanılır
        page.keyboard().type("Yazıcı");

        // down : klavyedeki bir tuşa basmak için kullanılır basılı tutmak istediğimiz durumlarda kullanılabilir
        page.keyboard().down("Shift");
        page.keyboard().press("A");

        // up : klavyedeki down butonu ile basılan tuştan parmağı kaldımak gibi
        page.keyboard().up("Shift");
        page.keyboard().press("b");
        page.waitForTimeout(2000);

        page.close();
        browser.close();
        playwright.close();

    }
}
