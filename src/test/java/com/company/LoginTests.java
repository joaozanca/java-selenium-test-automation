package com.company;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

class LoginTests extends BaseTest {

    @Test
    void shouldShowLoginPage() {
        driver.get(baseUrl + "/login");

        WebElement loginEmail = waitForElement(By.cssSelector("input[data-qa='login-email']"), 15);
        WebElement loginPassword = waitForElement(By.cssSelector("input[data-qa='login-password']"), 15);

        Assertions.assertTrue(loginEmail.isDisplayed(), "Login form should be visible");
        Assertions.assertEquals("Email Address", loginEmail.getAttribute("placeholder"));
        Assertions.assertEquals("Password", loginPassword.getAttribute("placeholder"));
    }

    @Test
    void shouldLoginWithValidCredentials() {
        String email = uniqueEmail();
        String password = "Senha123";
        createAccountViaSignup("Teste Usuario", email, password);

        loginAs(email, password);

        Assertions.assertFalse(driver.getCurrentUrl().contains("/login"), "URL não deve permanecer em /login após login válido");
        WebElement logoutLink = driver.findElement(By.cssSelector("a[href='/logout']"));
        Assertions.assertTrue(logoutLink.isDisplayed(), "Deve exibir link de logout após login válido");
    }

}
