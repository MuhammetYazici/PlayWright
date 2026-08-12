package Ders_05;

import com.microsoft.playwright.*;

import javax.tools.Tool;
import java.awt.*;

public class IframeLocator {
    public static void main(String[] args) {

        Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
        int widht = (int) dimension.getWidth();
        int height = (int) dimension.getHeight();

        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page = browser.newPage();
        page.setViewportSize(widht,height);

        page.navigate("https://the-internet.herokuapp.com/iframe");

        Locator title = page.locator("//h3");
        System.out.println("title : "+title.innerText());

        // Frame Locator
        FrameLocator frameLocator = page.frameLocator("#mce_0_ifr");

        Locator body = frameLocator.getByText("Your content goes here.");
        body.click();
        body.clear();

        Locator inputText = frameLocator.getByLabel("Rich Text Area. Press ALT-0 for help.");
        inputText.fill("Merhaba");

        page.waitForTimeout(3000);

        Locator element = page.getByText("Elemental Selenium");
        System.out.println("element : "+element.innerText());

        // selenium ile playwright frame farkı selenium da frame içine girdiğimizde, frameden çıkmadan ana sayfada işlem yapamayız
        // ama playwright ta frameden çıkmak gibi bir konu yok. ana sayfada direk işlem yapılabilir

        page.close();
        browser.close();
        playwright.close();

    }
}
