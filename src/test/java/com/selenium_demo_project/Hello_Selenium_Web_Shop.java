//package com.selenium_maven_demo_project;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.Select;
//import java.time.Duration;
//
//public class Hello_Selenium_Web_Shop {
//    static WebDriver driver;
//
//    public static void main(String[] args) throws InterruptedException {
//        driver = new ChromeDriver();
//        
//        // GLOBAL WAIT: Tells Selenium to wait up to 10 seconds for any element before crashing
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//        
//        driver.navigate().to("https://demowebshop.tricentis.com/");
//        driver.manage().window().maximize();
//
//        // Login Module
//        driver.findElement(By.linkText("Log in")).click();
//        driver.findElement(By.id("Email")).sendKeys("vaishnavidethe02@gmail.com");
//        driver.findElement(By.id("Password")).sendKeys("Vaishu@123");
//        driver.findElement(By.id("RememberMe")).click();
//        driver.findElement(By.xpath("//input[@value='Log in']")).click();
//
//        // Search and Add to Cart
//        driver.findElement(By.id("small-searchterms")).sendKeys("Build your own cheap computer");
//        driver.findElement(By.xpath("//input[@value='Search']")).click();
//        driver.findElement(By.linkText("Build your own cheap computer")).click();
//
//        // Quantity (Clear existing value first, then send keys)
//        WebElement qty = driver.findElement(By.xpath("//input[contains(@id,'EnteredQuantity')]"));
//        qty.clear();
//        qty.sendKeys("3");
//        driver.findElement(By.xpath("//input[contains(@id,'add-to-cart-button')]")).click();
//
//        // Go to Cart
//        driver.findElement(By.className("cart-label")).click();
//
//        // Estimate Shipping
//        WebElement country = driver.findElement(By.id("CountryId"));
//        new Select(country).selectByVisibleText("India");
//        driver.findElement(By.id("ZipPostalCode")).sendKeys("413304");
//        
//        // Terms and Checkout
//        driver.findElement(By.id("termsofservice")).click();
//        driver.findElement(By.id("checkout")).click();
//
//        // --- CHECKOUT STEPS (Where the errors usually happen) ---
//
//        // 1. Billing Address Continue
//        driver.findElement(By.xpath("//div[@id='billing-buttons-container']/input")).click();
//        
//        // 2. Shipping Address (If present, click continue)
//        // Note: Sometimes the site skips this if you only have one address. 
//        // Adding a small sleep to allow the AJAX animation to finish.
//        Thread.sleep(1000); 
//        driver.findElement(By.xpath("//div[@id='shipping-buttons-container']/input")).click();
//
//        // 3. Shipping Method (THE CHECKBOX/RADIO STEP)
//        Thread.sleep(1000); 
//        // Select the first radio button (Ground)
//        driver.findElement(By.id("shippingoption_0")).click(); 
//        
//        // Click Continue for Shipping Method
//        driver.findElement(By.xpath("//div[@id='shipping-method-buttons-container']/input")).click();
//
//        System.out.println("Navigation to Payment Method successful!");
//    }
//
//		
//		
//		
//		//CompanyName
//	driver.findElement(By.xpath("//*[@id=\"BillingNewAddress_Company\"]")).sendKeys("Acer");
//		
//		//Country name
//	WebElement coun = driver.findElement(By.xpath("//*[@id=\"BillingNewAddress_CountryId\"]"));
//	Select s2 = new Select(coun);
//		s2.selectByVisibleText("India");
//		//City
//	driver.findElement(By.xpath("//*[@id=\"BillingNewAddress_City\"]")).sendKeys("Pandharpur");
//		//Street
//	driver.findElement(By.xpath("//*[@id=\"BillingNewAddress_Address1\"]")).sendKeys("Near Vitthal Rukhmini Temple");
//		//Postal
//		driver.findElement(By.xpath("//*[@id=\"BillingNewAddress_ZipPostalCode\"]")).sendKeys("413304");
//		//Phone Number
//	driver.findElement(By.xpath("//*[@id=\"BillingNewAddress_PhoneNumber\"]")).sendKeys("7709284323");
//		
//		// continue button
//		driver.findElement(By.xpath("//*[@id=\"billing-buttons-container\"]/input")).click();
//		// Continue button
//		driver.findElement(By.xpath("//*[@id=\"billing-buttons-container\"]/input")).click();
//		
//		// Checkbox 2
//		driver.findElement(By.xpath("//*[@id=\"PickUpInStore\"]")).click();
//		
//		//continue2 button
//		driver.findElement(By.xpath("//*[@id=\"shipping-buttons-container\"]/input")).click();
//		//Continue1 button 
//		driver.findElement(By.xpath("//*[@id=\"shipping-buttons-container\"]/input")).click();
//		//Continue2 button
//		driver.findElement(By.xpath("/html/body/div[4]/div[1]/div[4]/div/div/div[2]/ol/li[1]/div[2]/div/input")).click();
////		driver.quit();
//}
//}








package com.selenium_demo_project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import java.time.Duration;

public class Hello_Selenium_Web_Shop {
    static WebDriver driver;

    //public static void main(String[] args) throws InterruptedException {
       
    @Test
    public void tricentis_demo_webshop() throws Exception {
    driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        driver.navigate().to("https://demowebshop.tricentis.com/");
        driver.manage().window().maximize();

        // 1. LOGIN
        driver.findElement(By.linkText("Log in")).click();
        Thread.sleep(1000);
        driver.findElement(By.id("Email")).sendKeys("vaishnavidethe02@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("Vaishu@123");
        driver.findElement(By.xpath("//input[@value='Log in']")).click();
        Thread.sleep(1000);

        // 2. ADD TO CART
        driver.findElement(By.id("small-searchterms")).sendKeys("Build your own cheap computer");
        driver.findElement(By.xpath("//input[@value='Search']")).click();
        driver.findElement(By.linkText("Build your own cheap computer")).click();
        
        WebElement qty = driver.findElement(By.xpath("//input[contains(@id,'EnteredQuantity')]"));
        qty.clear();
        Thread.sleep(2000);
        qty.sendKeys("3");
        Thread.sleep(3000);
        driver.findElement(By.xpath("//input[contains(@id,'add-to-cart-button')]")).click();
        Thread.sleep(2000);
        
        // 3. GO TO CART & CHECKOUT
        driver.findElement(By.xpath("//a[@href='/cart']")).click();
        driver.findElement(By.id("termsofservice")).click();
        driver.findElement(By.id("checkout")).click();
        Thread.sleep(1000);
        
        // 4. BILLING ADDRESS STEP
        // If a new address form is visible, fill it. Otherwise, just click continue.
        try {
            if (driver.findElement(By.id("BillingNewAddress_City")).isDisplayed()) {
                driver.findElement(By.id("BillingNewAddress_Company")).sendKeys("Acer");
                new Select(driver.findElement(By.id("BillingNewAddress_CountryId"))).selectByVisibleText("India");
                driver.findElement(By.id("BillingNewAddress_City")).sendKeys("Pandharpur");
                driver.findElement(By.id("BillingNewAddress_Address1")).sendKeys("Near Vitthal Rukhmini Temple");
                driver.findElement(By.id("BillingNewAddress_ZipPostalCode")).sendKeys("413304");
                driver.findElement(By.id("BillingNewAddress_PhoneNumber")).sendKeys("7709284323");
            }
        } catch (Exception e) {
            // Address might already be selected
        }
        
        driver.findElement(By.xpath("//div[@id='billing-buttons-container']/input")).click();
        Thread.sleep(1000);
        
        // 5. SHIPPING ADDRESS STEP
        Thread.sleep(1500); // Wait for accordion animation
        // Check "Pick up in store"
        driver.findElement(By.id("PickUpInStore")).click();
        driver.findElement(By.xpath("//div[@id='shipping-buttons-container']/input")).click();

        // 6. PAYMENT METHOD STEP
        Thread.sleep(1500);
        driver.findElement(By.xpath("//div[@id='payment-method-buttons-container']/input")).click();

        // 7. PAYMENT INFORMATION STEP
        Thread.sleep(1000);
        driver.findElement(By.xpath("//div[@id='payment-info-buttons-container']/input")).click();

        // 8. CONFIRM ORDER
        Thread.sleep(1000);
        driver.findElement(By.xpath("//div[@id='confirm-order-buttons-container']/input")).click();

        System.out.println("Order Placed Successfully!");
        // driver.quit();
    }
}