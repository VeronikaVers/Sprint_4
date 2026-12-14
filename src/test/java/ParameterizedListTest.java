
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
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.PageMain;

import static org.junit.Assert.assertEquals;

//Выпадающий список в разделе «Вопросы о важном». Нужно проверить: когда нажимаешь на стрелочку, открывается соответствующий текст.
@RunWith(Parameterized.class)
public class ParameterizedListTest {

    private final int index;
    private final String expected;
    private WebDriver driver;
    private PageMain pageMain;
    public static final String SCOOTER_URL = "https://qa-scooter.praktikum-services.ru/"; //Адрес главной страницы "ЯНдекс Самоката"

    public ParameterizedListTest(String expected, int index) {
        this.expected = expected;
        this.index = index;
    }

    @Parameterized.Parameters
    public static Object[][] getListData() {
        return new Object[][]{
                {"Сутки — 400 рублей. Оплата курьеру — наличными или картой.", 0},
                {"Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим.", 1},
                {"Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30.", 2},
                {"Только начиная с завтрашнего дня. Но скоро станем расторопнее.", 3},
                {"Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010.", 4},
                {"Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится.", 5},
                {"Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои.", 6},
                {"Да, обязательно. Всем самокатов! И Москве, и Московской области.", 7}
        };
    }

    @Before
    public void setUp() {
        driver = new ChromeDriver(); // Хром
        //driver = new FirefoxDriver(); // Мозилла
        pageMain = new PageMain(driver);
        driver.get(SCOOTER_URL);
        driver.manage().window().maximize();  //Расширение экрана
        pageMain.clickCookieButton(); //Клик на куки
        //Скролл до начала таблицы, в Фаерфоксе тест проходит только с ним.
        pageMain.scrollToTable();
    }

    @Test
    public void testAccordionDropdown() {
        pageMain.clickClosedDropdownByIndex(index);  //Клик по кнопке списка
        assertEquals(expected, pageMain.getTextFromTextInputByIndex(index)); //Проверка выпадающего текста
    }

    @After
    public void tearDown() {
        driver.quit();
    }
}
