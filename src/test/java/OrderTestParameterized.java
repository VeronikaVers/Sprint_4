import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;
import pages.PageAboutRent;
import pages.PageMain;
import pages.PageOrder;

//Заказ самоката (кнопка «Заказать» вверху и внизу страницы)
//Позитивный сценарий:
//Нажать «Заказать» (две кнопки)
//Заполнить форму заказа
//Проверить, что появилось окно с сообщением об успешном заказе
@RunWith(Parameterized.class)
public class OrderTestParameterized {
    private final String firstName;
    private final String lastName;
    private final String address;
    private final String phoneNumber;
    private final String deliveryDate;
    private final String comment;

    private WebDriver driver;
    private PageMain mainPage;
    private PageOrder forWhomScooterPage;
    private PageAboutRent aboutRentPage;

    public static final String SCOOTER_URL = "https://qa-scooter.praktikum-services.ru/"; //Адрес главной страницы "Яндекс Самоката"

    //Конструктор
    public OrderTestParameterized(String firstName, String lastName, String address, String phoneNumber, String deliveryDate, String comment) {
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
        System.setProperty("webdriver.chrome.driver", "src/main/resources/chromedriver.exe");
        driver = new ChromeDriver(); // Хром
        //System.setProperty("webdriver.gecko.driver", "src/main/resources/geckodriver.exe");
        //driver = new FirefoxDriver(); // Мозилла
        mainPage = new PageMain(driver);
        forWhomScooterPage = new PageOrder(driver);
        aboutRentPage = new PageAboutRent(driver);
        driver.get(SCOOTER_URL);
        mainPage.clickCookieButton();
        driver.manage().window().maximize();  //Расширение экрана

    }
    @Test

    public void testFullOrderByFirstButton() {
        mainPage.clickOrderUpButton(); //Клик на верхнюю кнопку "Заказать" на главной странице

        forWhomScooterPage.fillOrderFormPage1(firstName, lastName, address, phoneNumber);  //Заполняется форма "Для кого самокат"
        forWhomScooterPage.nextButtonClick(); //Клик "Далее"

        aboutRentPage.fillOrderFormPage2(deliveryDate, comment); // Заполняется форма "Про аренду"

        aboutRentPage.clickPlaceOrderButton(); // Клик "Заказать"
        aboutRentPage.clickYesButton(); //Клик "Да"
        //aboutRentPage.clickCheckStatusButton(); // Клик "Оформить заказ", но пока её не трогаем.
        //aboutRentPage.assertCheckStatusButtonVisible(); //Проверка, что кнопка "Оформить заказ" Появилась, значит тест пройден, запасной вариант
        aboutRentPage.assertOrderDoneTextVisible(); //Проверка, что заголовок "Заказ оформлен" видим
    }

    @Test    //Тест второй кнопки
    public void testSecondOrderButton() {
        mainPage.scrollToOrderDownButtonAndClick(); //Скролл и клик на нижнюю кнопку "Заказать" на главной странице
        forWhomScooterPage.assertOrderDoneTextVisible(); //Проверяется наличие текста "Для кого самокат"
    }

    @After
    public void tearDown() {
        driver.quit();
    }
}