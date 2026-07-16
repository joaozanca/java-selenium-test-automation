package com.company;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

class SignupTests extends BaseTest {

    @Test
    void shouldShowSignupForm() {
        driver.get(baseUrl + "/login");

        WebElement signupForm = driver.findElement(By.cssSelector(".signup-form"));
        WebElement signupName = driver.findElement(By.cssSelector("input[data-qa='signup-name']"));
        WebElement signupEmail = driver.findElement(By.cssSelector("input[data-qa='signup-email']"));

        Assertions.assertTrue(signupForm.isDisplayed(), "Signup form should be visible");
        Assertions.assertEquals("Name", signupName.getAttribute("placeholder"));
        Assertions.assertEquals("Email Address", signupEmail.getAttribute("placeholder"));
    }

    @Test
    void shouldRemainOnSignupAfterDuplicateEmail() {
        driver.get(baseUrl + "/login");

        driver.findElement(By.cssSelector("input[data-qa='signup-name']")).sendKeys("Teste Automatizado");
        driver.findElement(By.cssSelector("input[data-qa='signup-email']")).sendKeys("teste@teste.com");
        driver.findElement(By.cssSelector("button[data-qa='signup-button']")).click();

        WebElement signupForm = waitForElement(By.cssSelector(".signup-form"), 10);
        Assertions.assertTrue(signupForm.isDisplayed(), "Deve continuar na página de signup se email já existir");
        Assertions.assertTrue(
                driver.getTitle().contains("Signup") || driver.getTitle().contains("Login") || driver.getCurrentUrl().contains("/login"),
                "Deve permanecer na página de login/signup após tentativa de signup duplicado"
        );
    }
}
