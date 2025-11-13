package stepDefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;

public class LoginStep {
    private WebDriver driver;

    @Given("the user is on the login page")
    public void userOnLoginPage() {
        // 自动管理ChromeDriver版本
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");

        // 无头模式（无界面运行，速度最快，适合纯自动化）
//        options.addArguments("--headless=new");
        // 禁用GPU渲染（减少资源占用）
        options.addArguments("--disable-gpu");
        // 禁用沙箱（Windows环境提速关键）
        options.addArguments("--no-sandbox");
        // 禁用扩展程序（避免加载多余插件）
        options.addArguments("--disable-extensions");
        // 忽略证书错误（减少校验耗时）
        options.addArguments("--ignore-certificate-errors");

        driver = new ChromeDriver(options);
        driver.get("https://practicetestautomation.com/practice-test-login/");
    }

    @When("the user enters the {string} and {string}")
    public void userEntersCredentialsOutline(String username, String password) {
        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
    }

    @And("clicks on the submit button")
    public void userClicksSubmit() {
        WebElement submitButton = driver.findElement(By.id("submit"));
        submitButton.click();
    }

    @Then("the user should see the {string}")
    public void userRedirectedToDashboard(String result) {
        String currentUrl = driver.getCurrentUrl();
        System.out.println("currentUrl --> "+currentUrl);
        if (currentUrl.contains(result)) {
            assert true;
        }else
            assert false;
        driver.quit();
    }
}
