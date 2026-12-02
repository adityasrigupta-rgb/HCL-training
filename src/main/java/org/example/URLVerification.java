package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.net.URI;
import java.util.List;

public class URLVerification {

    public static void main(String[] args) {
        //String url = "https://www.facebook.com/";
        String url = "https://newerp.kluniversity.in/";

        // Validate URL
        try {
            URI uri = new URI(url);

            if (uri.getScheme() == null || uri.getHost() == null) {
                System.out.println("Invalid URL");
                return;
            }

            System.out.println("URL is valid");

        } catch (Exception e) {
            System.out.println("Invalid URL");
            return;
        }

        // Setup ChromeDriver
        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        try {

            // Open website
            driver.get(url);

            System.out.println("Website opened successfully");

            // Handle multiple cookie popups
            for (int i = 0; i < 5; i++) {

                List<WebElement> cookies = driver.findElements(
                        By.xpath("//button[contains(translate(normalize-space(.),"
                                + "'ABCDEFGHIJKLMNOPQRSTUVWXYZ',"
                                + "'abcdefghijklmnopqrstuvwxyz'),'accept')]")
                );

                if (cookies.isEmpty()) {
                    break;
                }

                try {
                    cookies.get(0).click();
                    System.out.println("Cookie popup handled");
                    Thread.sleep(1000);

                } catch (Exception e) {
                    System.out.println("Cookie popup requires attention");
                    break;
                }
            }

            // Detect CAPTCHA
            List<WebElement> captchaImage = driver.findElements(
                    By.id("loginFormCaptcha-image")
            );

            List<WebElement> captchaInput = driver.findElements(
                    By.id("loginFormCaptcha")
            );

            if (!captchaImage.isEmpty() && !captchaInput.isEmpty()) {

                System.out.println("CAPTCHA detected");

            } else {

                System.out.println("CAPTCHA not detected");
            }

            System.out.println("URL verification completed");

        } catch (Exception e) {

            System.out.println("Unable to access website");

        }
    }
}