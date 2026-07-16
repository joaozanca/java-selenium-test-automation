package com.company;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

class AccountTests extends BaseTest {

    @Test
    void shouldCreateNewAccountViaSignupAndConfirmAccountCreated() {
        String email = uniqueEmail();
        String password = "Senha123";

        createAccountViaSignup("Teste Usuario", email, password);

        WebElement accountCreatedHeading = waitForElement(By.cssSelector("h2[data-qa='account-created']"), 15);
        Assertions.assertEquals("ACCOUNT CREATED!", accountCreatedHeading.getText().trim(), "Deve exibir mensagem de conta criada");
    }

    @Test
    void shouldDeleteLoggedInAccountAndShowAccountDeletedMessage() {
        String email = uniqueEmail();
        String password = "Senha123";

        createAccountViaSignup("Teste Usuario", email, password);

        driver.get(baseUrl + "/delete_account");

        WebElement accountDeletedHeading = waitForElement(By.cssSelector("h2[data-qa='account-deleted']"), 15);
        Assertions.assertEquals("ACCOUNT DELETED!", accountDeletedHeading.getText().trim(), "Deve exibir mensagem de conta deletada");
    }
}
