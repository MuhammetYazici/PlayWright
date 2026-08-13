package Ders_07;

import com.microsoft.playwright.*;

import java.awt.*;

public class DragAndDrop {
    public static void main(String[] args) {

        Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
        int widht = (int) dimension.getWidth();
        int height = (int) dimension.getHeight();

        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page = browser.newPage();
        page.setViewportSize(widht, height);

        page.navigate("https://demoqa.com/droppable");

        // Drag and Drop
        Locator dragMe = page.getByText("Drag Me").first();
        Locator dropHere = page.getByText("Drop Here").first();

        dragMe.dragTo(dropHere); // dragTo otomatik olarak ilk locatorı dargto içindeki locatorın üzerine sürüklüyor

        page.waitForTimeout(2000);

        // manually : manual işlem
/*
        dragMe.hover();
        page.mouse().down();
        dropHere.hover();
        page.mouse().up();
*/
        page.close();
        browser.close();
        playwright.close();

    }
}
