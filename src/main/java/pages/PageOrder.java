package pages;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

//Класс страницы "Для кого самокат"
public class PageOrder {
    private final WebDriver driver;
    private static final int TIMEOUT = 10;

    public PageOrder(WebDriver driver) {
        this.driver = driver;
    }

    //Локаторы формы "Для кого самокат"
    private final By firstNameField = By.xpath("//input[@placeholder='* Имя']");
    private final By lastNameField = By.xpath("//input[@placeholder='* Фамилия']");
    private final By addressField = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");
    private final By metroStationField = By.xpath("//input[@placeholder='* Станция метро']");
    private final By phoneNumberField = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");
    private final By nextButton = By.xpath("//button[contains(text(), 'Далее')]");

    //Заголовок формы (для проверки, что открылась нужная форма)
    private By forWhomScooterText = By.xpath("//div[text()='Для кого самокат']");

    private WebDriverWait getWait() {
        return new WebDriverWait(driver, Duration.ofSeconds(TIMEOUT));
    }

    //Методы заполнения данными полей
    public void setFirstName(String firstName) {
        WebElement field = getWait().until(ExpectedConditions.visibilityOfElementLocated(firstNameField));
        field.clear();
        field.sendKeys(firstName);
    }

    public void setLastName(String lastName) {
        WebElement field = getWait().until(ExpectedConditions.visibilityOfElementLocated(lastNameField));
        field.clear();
        field.sendKeys(lastName);
    }

    public void setDeliveryAddress(String address) {
        WebElement field = getWait().until(ExpectedConditions.visibilityOfElementLocated(addressField));
        field.clear();
        field.sendKeys(address);
    }

    /**
     * Выбор станции метро по названию.
     * Кликаем по полю — ждём появления выпадающего списка — кликаем по нужной станции.
     */
    public void setMetro(String metroName) {
        WebElement metroInput = getWait().until(
                ExpectedConditions.elementToBeClickable(metroStationField));
        metroInput.click();

        // Ждём появления выпадающего списка и нужной станции
        By metroOption = By.xpath("//div[contains(@class,'select-search')]//div[text()='" + metroName + "']");
        WebElement option = getWait().until(
                ExpectedConditions.elementToBeClickable(metroOption));
        option.click();
    }

    public void setPhoneNumber(String phoneNumber) {
        WebElement field = getWait().until(ExpectedConditions.visibilityOfElementLocated(phoneNumberField));
        field.clear();
        field.sendKeys(phoneNumber);
    }

    public void nextButtonClick() {
        getWait().until(ExpectedConditions.elementToBeClickable(nextButton)).click();
    }

    //Заполнение сразу всех полей
    public void fillOrderFormPageUser(String firstName, String lastName, String address,
                                      String metroName, String phoneNumber) {
        setFirstName(firstName);
        setLastName(lastName);
        setDeliveryAddress(address);
        setMetro(metroName);
        setPhoneNumber(phoneNumber);
    }

    //Проверка, что форма "Для кого самокат" открылась
    public void assertOrderDoneTextVisible() {
        WebElement el = getWait().until(
                ExpectedConditions.visibilityOfElementLocated(forWhomScooterText));
        Assert.assertTrue("Текст 'Для кого самокат' не виден", el.isDisplayed());
    }
}
