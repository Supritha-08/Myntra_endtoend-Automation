package stepdefinitions;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import io.cucumber.java.en.*;
import org.testng.Assert;
import utilities.DriverFactory;


import java.time.Duration;

public class myntraSteps {

    WebDriver driver = DriverFactory.getDriver();
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    String originalWindow;

    @Given("I open the browser")
    public void i_open_the_browser() {
        // Driver initialized in DriverFactory.getDriver()
    }

    @When("I navigate to {string}")
    public void i_navigate_to(String url) {
        driver.get(url);
    }

    
    @When("I log in with phone number {string} and OTP {string}")
    public void i_log_in_with_phone_and_otp(String phoneNumber, String otp) {
        try {
            WebElement profileBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Profile']")));
            profileBtn.click();

            WebElement loginLink = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='login / Signup']")));
            loginLink.click();

            WebElement phoneInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[placeholder='Phone number']")));
            phoneInput.sendKeys(phoneNumber);

            WebElement nextBtn = driver.findElement(By.xpath("//button[text()='Next']"));
            nextBtn.click();

            WebElement otpInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[placeholder='Enter OTP']")));
            otpInput.sendKeys(otp);

            WebElement verifyBtn = driver.findElement(By.xpath("//button[text()='Verify']"));
            verifyBtn.click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(),'Hi')]")));
        } catch (TimeoutException e) {
            throw new RuntimeException("Login failed or elements not found. Check locators or page state.");
        }
    }
    private String fetchOtpFromExternalSource(String phoneNumber) {
        // TODO: Add your logic to fetch OTP for the given phone number
        // This could be:
        // - reading SMS via API
        // - reading email via API
        // - querying a database
        // For now, you can hardcode a dummy OTP for testing:
        return "123456"; 
    }
    @When("I log in with phone number {string}")
    public void i_log_in_with_phone_number(String phoneNumber) {
        // Enter phone number and click next
        // Fetch OTP from SMS gateway or email API
        String otp = fetchOtpFromExternalSource(phoneNumber);
        // Enter OTP and verify
    }

    /**
     * Helper method to check if element is present on page
     */
    private boolean isElementPresent(By locator) {
        try {
            driver.findElement(locator);
            return true;
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    /**
     * Stub: Implement OTP retrieval here as per your test environment.
     */
    private String getOTPFromSomeSource() {
        // For manual test, you can hardcode a dummy OTP here
        // For real tests, integrate with an API or SMS reading service
        return "123456";
    }


    @When("I search for {string}")
    public void i_search_for(String product) {
        WebElement searchBox = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("input[placeholder='Search for products, brands and more']")));
        searchBox.sendKeys(product);
        searchBox.sendKeys(Keys.ENTER);
    }

    @When("I add the first product to wishlist")
    public void i_add_the_first_product_to_wishlist() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("ul.results-base")));

            WebElement firstProduct = driver.findElement(By.cssSelector("li.product-base"));
            new org.openqa.selenium.interactions.Actions(driver).moveToElement(firstProduct).perform();

            WebElement wishlistIcon = firstProduct.findElement(By.cssSelector("span.product-actions-wishlist"));
            wishlistIcon.click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".desktop-toast")));
        } catch (Exception e) {
            throw new RuntimeException("Failed to add product to wishlist.");
        }
    }

    @When("I add the first product to cart")
    public void i_add_the_first_product_to_cart() {
        try {
            WebElement firstProduct = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("li.product-base")));
            firstProduct.click();

            originalWindow = driver.getWindowHandle();
            for (String handle : driver.getWindowHandles()) {
                if (!handle.equals(originalWindow)) {
                    driver.switchTo().window(handle);
                    break;
                }
            }

            WebElement sizeOption = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("div.size-buttons-size")));
            sizeOption.click();

            WebElement addToBagBtn = driver.findElement(By.xpath("//button[contains(text(),'ADD TO BAG')]"));
            addToBagBtn.click();
        } catch (Exception e) {
            throw new RuntimeException("Failed to add product to cart.");
        }
    }

    @When("I proceed to checkout")
    public void i_proceed_to_checkout() {
        try {
            driver.findElement(By.xpath("//a[@href='/cart']")).click();

            WebElement placeOrderBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'PLACE ORDER')]")));
            placeOrderBtn.click();
        } catch (Exception e) {
            throw new RuntimeException("Failed to proceed to checkout.");
        }
    }

    @When("I fill the shipping address")
    public void i_fill_the_shipping_address() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("shipping-address")));

            driver.findElement(By.id("name")).sendKeys("John Doe");
            driver.findElement(By.id("phone")).sendKeys("9876543210");
            driver.findElement(By.id("pincode")).sendKeys("560001");
            driver.findElement(By.id("address")).sendKeys("123, MG Road, Bangalore");
            driver.findElement(By.id("city")).sendKeys("Bangalore");
            driver.findElement(By.id("state")).sendKeys("Karnataka");

            WebElement saveBtn = driver.findElement(By.xpath("//button[contains(text(),'Save & Continue')]"));
            saveBtn.click();
        } catch (Exception e) {
            throw new RuntimeException("Failed to fill shipping address.");
        }
    }
  

    @When("I enter payment details")
    public void i_enter_payment_details() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("payment-section")));

            driver.findElement(By.id("cardNumber")).sendKeys("4111111111111111");
            driver.findElement(By.id("expiryDate")).sendKeys("12/25");
            driver.findElement(By.id("cvv")).sendKeys("123");

            driver.findElement(By.xpath("//button[contains(text(),'Pay')]")).click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[contains(text(),'Thank you')]")));
        } catch (Exception e) {
            throw new RuntimeException("Failed to enter payment details or payment page not found.");
        }
    }

    @Then("the order should be placed successfully")
    public void the_order_should_be_placed_successfully() {
        WebElement confirmationMsg = driver.findElement(By.xpath("//h1[contains(text(),'Thank you')]"));
        Assert.assertTrue(confirmationMsg.isDisplayed(), "Order confirmation not displayed.");
    }

    @Then("I close the browser")
    public void i_close_the_browser() {
        DriverFactory.quitDriver();
    }
}
