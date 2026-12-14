package pages;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

//Класс страницы "Про аренду"
public class PageAboutRent {
    private final WebDriver driver;

    public PageAboutRent(WebDriver driver) {
        this.driver = driver;
    }

    //Локаторы формы "Про аренду"
    private final By deliveryDateField = By.xpath("//input[@placeholder='* Когда привезти самокат']"); //Локатор поля "Когда привезти самокат"
    private final By rentalPeriodField = By.xpath("//input[@placeholder='* Срок аренды']"); //Локатор поля "Срок аренды"
    private final By scooterColorField = By.className("Order_Checkboxes__3lWSI"); //Локатор поля "Цвет самоката"
    private final By сolorBlackPearl = By.xpath("//input[@id='black' and @type='checkbox']"); //Локатор чекбокса цвет Чёрная Жемчужина
    private final By сolorGrayDesolation = By.xpath("//input[@id='grey' and @type='checkbox']"); //Локатор чекбокса цвет Серая Безысходность
    private final By courierCommentField = By.xpath("//input[@placeholder='Комментарий для курьера']"); //Локатор поля "Комментарий для курьера"
    private final By dropdownArrow = By.className("Dropdown-arrow");; //Локатор для стрелки "Срок аренды"
    private final By placeOrderButton = By.xpath("//button[@class='Button_Button__ra12g Button_Middle__1CSJM' and text()='Заказать']"); //Локатор кнопки "Заказать"
    //Локаторы появляющегося окна "Хотите оформить заказ?"
    private final By confirmOrderPrompt = By.className("Order_Text__2broi"); //Локатор окна "Хотите оформить заказ?"
    private final By yesButton = By.xpath("//button[@class='Button_Button__ra12g Button_Middle__1CSJM' and text()='Да']"); //Локатор кнопки "Да"
    //Локаторы появляющегося окна "Заказ оформлен"
    private final By checkStatusButton = By.xpath("//button[text()='Посмотреть статус']"); //Локатор кнопки "Посмотреть статус"
    private final By getRentalPeriod = (By.xpath(".//*[text() = 'сутки']"));  //Выбор срока аренды
    private final By orderDoneText = By.xpath(".//*[text() = 'Заказ оформлен']"); //Локатор заголовка "Заказ оформлен"

    //Методы заполнения данными полей
    public void setDeliveryDate(String deliveryDate) {
        driver.findElement(deliveryDateField).sendKeys(deliveryDate);
        driver.findElement(dropdownArrow).click();
    }

    public void setRentalPeriod() {
        driver.findElement(getRentalPeriod).click();
    }

    public void setScooterColor() {
        driver.findElement(сolorBlackPearl).click();
    }

    public void setCourierComment(String comment) {
        driver.findElement(courierCommentField).sendKeys(comment);
    }

    // Заполнение всех полей одним методом
    public void fillOrderFormPageAboutRent(String deliveryDate, String comment) {
        setDeliveryDate(deliveryDate);
        setRentalPeriod();
        setScooterColor();
        setCourierComment(comment);
    }

    // Клик на кнопку "Заказать"
    public void clickPlaceOrderButton() {
        driver.findElement(placeOrderButton).click();
    }

    // Клик на кнопку "Да"
    public void clickYesButton() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(yesButton)).click();
    }

    // Клик на кнопку "Посмотреть статус"
    public void clickCheckStatusButton() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(checkStatusButton)).click();
    }

    //Проверка, что в окне "Заказ оформлен" появляется кнопка "Посмотреть статус"
    public void assertCheckStatusButtonVisible() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement checkStatusButtonElement = wait.until(ExpectedConditions.visibilityOfElementLocated(checkStatusButton));
        Assert.assertTrue("Кнопка 'Посмотреть статус' не видна", checkStatusButtonElement.isDisplayed());
    }

    //Проверка, что заголовок "Заказ оформлен" видим
    public void assertOrderDoneTextVisible() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement checkStatusTextElement = wait.until(ExpectedConditions.visibilityOfElementLocated(orderDoneText));
        Assert.assertTrue("Текст 'Заказ оформлен' не виден", checkStatusTextElement.isDisplayed());
    }
}
