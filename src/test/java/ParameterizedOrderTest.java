
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.PageAboutRent;
import pages.PageMain;
import pages.PageOrder;

/** Заказ самоката (кнопка «Заказать» вверху и внизу страницы)
    Позитивный сценарий:
    Нажать «Заказать» (две кнопки)
    Заполнить форму заказа
    Проверить, что появилось окно с сообщением об успешном заказе */
@RunWith(Parameterized.class)
public class ParameterizedOrderTest {
    private String firstName;
    private String lastName;
    private String address;
    private String phoneNumber;
    private String deliveryDate;
    private String comment;
    private WebDriver driver;
    private PageMain pageMain;
    private PageOrder pageOrder;
    private PageAboutRent pageAboutRent;

    public static final String SCOOTER_URL = "https://qa-scooter.praktikum-services.ru/"; //Адрес главной страницы "Яндекс Самоката"

    //Конструктор
    public ParameterizedOrderTest(String firstName, String lastName, String address, String phoneNumber, String deliveryDate, String comment) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.deliveryDate = deliveryDate;
        this.comment = comment;
    }

    @Parameterized.Parameters
    public static Object[][] getOrderData() {
        return new Object[][]{
                {"Тедд", "Браун", "Москва", "89998887766", "28.12.2029", "Очень жду!"},
                {"Леди", "Китти", "Краснодар", "79991112233", "04.01.2027", ""},
                {"Мистер", "Пес", "Воронеж", "89997775544", "14.04.2024", "Привет!"},
        };
    }

    @Before
    public void setUp() {
        driver = new ChromeDriver(); // Хром
        //driver = new FirefoxDriver(); // Мозилла
        pageMain = new PageMain(driver);
        pageOrder = new PageOrder(driver);
        pageAboutRent = new PageAboutRent(driver);
        driver.get(SCOOTER_URL);
        pageMain.clickCookieButton();
        driver.manage().window().maximize();  //Расширение экрана
    }

    @Test

    public void testFullOrderByFirstButton() {
        pageMain.clickOrderUpButton(); //Клик на верхнюю кнопку "Заказать" на главной странице

        pageOrder.fillOrderFormPageUser(firstName, lastName, address, "Лубянка", phoneNumber);  //Заполняется форма "Для кого самокат"
        pageOrder.nextButtonClick(); //Клик "Далее"

        pageAboutRent.fillOrderFormPageAboutRent(deliveryDate, comment); // Заполняется форма "Про аренду"
        pageAboutRent.clickPlaceOrderButton(); // Клик "Заказать"
        pageAboutRent.clickYesButton(); //Клик "Да" (хром падает)
        pageAboutRent.assertOrderDoneTextVisible(); //Проверка, что заголовок "Заказ оформлен" видим
    }

    @After
    public void tearDown() {
        driver.quit();
    }
}
