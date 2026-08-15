package Ders_09;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import java.awt.*;
import java.util.List;

public class MultipleWindow {
    public static void main(String[] args) {

        Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
        int widht = (int) dimension.getWidth();
        int height = (int) dimension.getHeight();

        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page = browser.newPage();
        page.setViewportSize(widht,height);

        page.navigate("http://demoqa.com/browser-windows");

        Page popup = page.waitForPopup(new Page.WaitForPopupOptions().setPredicate(p-> p.context().pages().size()==2), () -> {
            page.getByText("New Window").first().click();
        });

        List<Page> pages = popup.context().pages();
        System.out.println("Sayfa sayısı = " +pages.size());

        pages.forEach(tab->{
            tab.waitForLoadState();
            System.out.println(tab.title());
        });
       /*
        // url den yararlanarak sayfalar arasında geçiş yapmak

        System.out.println("1. url : " + pages.get(0).url());
        System.out.println("2. url : " + pages.get(1).url());

        Page fpage = null;
        Page spage = null;

        if (pages.get(0).url().equals("http://demoqa.com/browser-windows")){
            fpage = pages.get(0);
        }else {
            spage = pages.get(1);
        }

        fpage.waitForTimeout(3000);
        fpage.bringToFront();

        */

        // titledan yararlanarak sayfalar arası geçi yapma

        Page fpage = null;
        Page spage = null;

        if (pages.get(0).title().equals("DEMOQA")){
            fpage = pages.get(0);
        }else {
            spage = pages.get(1);
        }

        fpage.waitForTimeout(3000);
        fpage.bringToFront();


        page.close();
        browser.close();
        playwright.close();
    }
}
