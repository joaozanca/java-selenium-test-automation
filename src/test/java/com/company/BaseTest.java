package com.company;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public abstract class BaseTest {
    protected WebDriver driver;
    protected final String baseUrl = "https://automationexercise.com";

    @BeforeEach
    void setUp() {
        String localDriver = System.getProperty("webdriver.chrome.driver");
        if (localDriver == null || localDriver.isBlank()) {
            localDriver = System.getenv("CHROMEWEBDRIVER");
        }

        if (localDriver != null && !localDriver.isBlank()) {
            System.setProperty("webdriver.chrome.driver", localDriver);
        } else {
            try {
                WebDriverManager.chromedriver().setup();
            } catch (Exception e) {
                throw new IllegalStateException(
                        "WebDriverManager não conseguiu baixar o chromedriver. " +
                        "Defina webdriver.chrome.driver ou CHROMEWEBDRIVER com o caminho local do chromedriver.exe.",
                        e);
            }
        }

        ChromeOptions options = new ChromeOptions();
        options.addArguments(
                "--headless=new",
                "--window-size=1920,1080",
                "--disable-notifications",
                "--disable-popup-blocking",
                "--disable-extensions",
                "--disable-gpu",
                "--no-sandbox",
                "--disable-dev-shm-usage",
                "--disable-blink-features=AutomationControlled",
                "--remote-allow-origins=*"
        );
        options.setExperimentalOption("excludeSwitches", java.util.List.of("enable-automation"));
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(90));
        driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(20));
    }

    protected WebElement waitForElement(By locator, int timeoutSeconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void waitForUrlContains(String urlFragment, int timeoutSeconds) {
        new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))
                .until(ExpectedConditions.urlContains(urlFragment));
    }

    protected void waitForUrlNotContains(String urlFragment, int timeoutSeconds) {
        new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))
                .until(driver -> !driver.getCurrentUrl().contains(urlFragment));
    }

    protected void clickElement(WebElement element) {
        try {
            element.click();
        } catch (org.openqa.selenium.ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true); arguments[0].click();", element);
        }
    }

    protected void addProductToCartAndOpenCart(int productId) {
        driver.get(baseUrl + "/product_details/" + productId);

        WebElement addToCartButton = waitForElement(By.cssSelector("button.btn.btn-default.cart"), 20);
        clickElement(addToCartButton);

        try {
            WebElement viewCartLink = waitForElement(By.cssSelector("#cartModal a[href='/view_cart']"), 5);
            clickElement(viewCartLink);
        } catch (TimeoutException ignored) {
            driver.get(baseUrl + "/view_cart");
        }

        waitForElement(By.id("cart_info_table"), 20);
    }

    protected void goToCheckoutPage() {
        WebElement proceedCheckout = waitForElement(By.cssSelector("a.check_out"), 15);
        clickElement(proceedCheckout);
        waitForUrlContains("/checkout", 15);
    }

    protected void goToPaymentPage() {
        WebElement placeOrderButton = waitForElement(By.cssSelector("a[href='/payment'], a.btn.btn-default.check_out"), 15);
        clickElement(placeOrderButton);
        waitForUrlContains("/payment", 15);
    }

    protected String uniqueEmail() {
        return "automationuser" + System.currentTimeMillis() + "@example.com";
    }

    protected void loginAs(String email, String password) {
        driver.manage().deleteAllCookies();
        driver.get(baseUrl + "/logout");
        driver.get(baseUrl + "/login");

        WebElement emailInput = waitForElement(By.cssSelector("input[data-qa='login-email']"), 30);
        emailInput.clear();
        emailInput.sendKeys(email);
        driver.findElement(By.cssSelector("input[data-qa='login-password']")).sendKeys(password);
        
        WebElement loginButton = driver.findElement(By.cssSelector("button[data-qa='login-button']"));
        clickElement(loginButton);

        waitForElement(By.cssSelector("a[href='/logout']"), 30);
    }

    protected String createAccountViaSignup(String name, String email, String password) {
        driver.get(baseUrl + "/login");

        waitForElement(By.cssSelector("input[data-qa='signup-name']"), 15).sendKeys(name);
        driver.findElement(By.cssSelector("input[data-qa='signup-email']")).sendKeys(email);
        clickElement(waitForElement(By.cssSelector("button[data-qa='signup-button']"), 15));

        WebElement passwordInput = waitForElement(By.cssSelector("input#password"), 15);
        
        WebElement genderRadio = waitForElement(By.cssSelector("input#id_gender1"), 15);
        clickElement(genderRadio);
        
        passwordInput.sendKeys(password);

        WebElement nameInput = driver.findElement(By.cssSelector("input#name"));
        nameInput.clear();
        nameInput.sendKeys(name);

        driver.findElement(By.cssSelector("input#first_name")).sendKeys("Teste");
        driver.findElement(By.cssSelector("input#last_name")).sendKeys("Usuario");
        driver.findElement(By.cssSelector("input#address1")).sendKeys("Rua Teste, 123");

        Select countrySelect = new Select(driver.findElement(By.cssSelector("select[data-qa='country']")));
        countrySelect.selectByVisibleText("United States");

        driver.findElement(By.cssSelector("input#state")).sendKeys("SP");
        driver.findElement(By.cssSelector("input#city")).sendKeys("Sao Paulo");
        driver.findElement(By.cssSelector("input#zipcode")).sendKeys("01000000");
        driver.findElement(By.cssSelector("input#mobile_number")).sendKeys("11999999999");

        WebElement createButton = driver.findElement(By.cssSelector("button[data-qa='create-account']"));
        clickElement(createButton);

        waitForElement(By.cssSelector("h2[data-qa='account-created']"), 15);
        return email;
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            try {
                driver.quit();
            } catch (Exception ignored) {
            }
        }
    }
}
