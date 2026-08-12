package Ders_03;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

import java.awt.*;

import static com.microsoft.playwright.options.AriaRole.TEXTBOX;

public class BuiltinLocators {
    public static void main(String[] args) {

        Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
        int width = (int) dimension.getWidth();
        int height = (int) dimension.getHeight();

        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page = browser.newPage();
        page.setViewportSize(width,height);
        page.navigate("https://getir.com/");
        System.out.println("title : " + page.title());

        // getByText : sayfadaki metinden locator alınıyor xpath deki text gibi
        Locator loginText = page.getByText("Giriş yap veya kayıt ol");
        System.out.println("getByText : " + loginText.innerText()); // innerText sayfadaki yazımı alıyor

        // Locate in shadow DOM : text ile locator almanın başka bir yoludur textin bulunduğu tag den yola çıkılır tagdan aşağıya doğru hareket edilebilir
        Locator shadowText = page.locator("div",new Page.LocatorOptions().setHasText("Giriş yap veya kayıt ol")).last();
        System.out.println("shadowTest : "+shadowText.innerText());

        // getByRole : accessibility kısmından locatorın role ve name ile yapılır önce role sonra name yazılır
        Locator phoneNumber = page.getByRole(AriaRole.TEXTBOX,new Page.GetByRoleOptions().setName("Telefon Numarası"));
        System.out.println("Phone Number : "+phoneNumber.innerText());
        phoneNumber.click();
        phoneNumber.fill("590-345"); // fill doldurmak anlamında

        page.waitForTimeout(3000);

        // getByPlaceHolder : placeHolder atribitunun value si alınır
        Locator phoneNumber2 = page.getByPlaceholder("Telefon Numarası");
        System.out.println("Phone number2 : "+phoneNumber2.innerText());

        // getByLabel : aria-label şeklindeki atributun valuesi alınır, eğer tag label ise text kısmı alınır
        Locator phoneContinueButton = page.getByLabel("login button");
        System.out.println("PhoneContinueButton"+phoneContinueButton.innerText());

        // getByRole
        Locator loginButton = page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Giriş yap"));
        loginButton.click();

        // getByTestid : data-testid atribut undan alınır
        Locator loginPhoneNumber = page.getByTestId("modal").getByPlaceholder("Telefon Numarası"); // testid ile tamamen eşsiz locatora ulaşamayabiliriz bu gibi durumlarda birden fazla locator alınabilir
        System.out.println("login phone number : "+ loginPhoneNumber.innerText());
        loginPhoneNumber.click();
        loginPhoneNumber.fill("6547");


        Locator closeButton = page.getByTestId("modal").getByTestId("button").first();
        closeButton.click();

        // getByAltText : bir fotonun alt tag inin value si
        Locator beverage = page.getByAltText("Su & İçecek");

        // getByTestid and filter options
        Locator beverage1 = page.getByTestId("text").filter(new Locator.FilterOptions().setHasText("Su & İçecek"));
        System.out.println("beverage1 : "+ beverage1.innerText());

        // css and filter options
        Locator beverage2 = page.locator("div").filter(new Locator.FilterOptions().setHasText("Su & İçecek"));
        Locator beverage3 = page.locator(".sc-b6b4847f-7>.sc-6df7862-1").filter(new Locator.FilterOptions().setHasText("Su & İçecek"));

        beverage3.click();

        page.close();
        browser.close();
        playwright.close();







    }

}
