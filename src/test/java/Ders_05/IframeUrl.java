package Ders_05;

import com.microsoft.playwright.*;
import com.microsoft.playwright.Frame;
import com.microsoft.playwright.options.AriaRole;

import java.awt.*;
import java.util.List;

public class IframeUrl {
    public static void main(String[] args) {

        Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
        int widht = (int) dimension.getWidth();
        int height = (int) dimension.getHeight();

        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page = browser.newPage();
        page.setViewportSize(widht,height);

        page.navigate("https://the-internet.herokuapp.com/iframe");

        Locator closeButton = page.getByLabel("Close");
        closeButton.click();

        Locator title = page.locator("//h3");
        System.out.println("title : "+title.innerText());

        // iframe Url

        List<Frame> frames = page.frames();

        for (Frame frame : frames) {
            System.out.println("url : " + frame.url());
        }

        // Frame by url
        Frame frame = page.frameByUrl("about:blank");

        Locator body = frame.getByLabel("Rich Text Area. Press ALT-0 for help.");
        body.click();
        body.fill("");

        Locator inputText = frame.getByLabel("Rich Text Area. Press ALT-0 for help.");
        inputText.fill("Merhaba");

        page.waitForTimeout(3000);

        page.close();
        browser.close();
        playwright.close();
    }
}
