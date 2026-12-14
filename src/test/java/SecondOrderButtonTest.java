
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.PageAboutRent;
import pages.PageMain;
import pages.PageOrder;

public class SecondOrderButtonTest {
    private WebDriver driver;
    private PageMain pageMain;
    private PageOrder pageOrder;
    private PageAboutRent pageAboutRent;
    public static final String SCOOTER_URL = "https://qa-scooter.praktikum-services.ru/"; //Адрес главной страницы "Яндекс Самоката"

    @Before
    public void setUp() {

        driver = new ChromeDriver(); // Хром
        //driver = new FirefoxDriver(); // Мозилла

        pageMain = new PageMain(driver);
        pageOrder = new PageOrder(driver);
        driver.get(SCOOTER_URL);
        pageMain.clickCookieButton();
        driver.manage().window().maximize();  //Расширение экрана
    }

    @Test
    public void testSecondOrderButton() {
        pageMain.scrollToOrderDownButtonAndClick(); //Скролл и клик на нижнюю кнопку "Заказать" на главной странице
        pageOrder.assertOrderDoneTextVisible(); //Проверяется наличие текста "Для кого самокат"
    }

    @After
    public void tearDown() {

        driver.quit();
    }
}