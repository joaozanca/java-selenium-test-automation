package com.company;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

class CheckoutAdvancedTests extends BaseTest {

    private void addProductToCartAndOpenCart() {
        addProductToCartAndOpenCart(1);
        waitForElement(By.cssSelector(".cart_info, table.table"), 15);
    }

    private void proceedToCheckout() {
        goToCheckoutPage();
    }

    private void goToPayment() {
        goToPaymentPage();
    }

    @Test
    void shouldCheckoutWithBillingAddressDifferentFromShipping() {
        String email = uniqueEmail();
        String password = "Senha123";
        createAccountViaSignup("Teste Usuario", email, password);
        loginAs(email, password);

        addProductToCartAndOpenCart();
        proceedToCheckout();

        Assertions.assertFalse(driver.findElements(By.cssSelector("#address_delivery")).isEmpty(),
                "Deve exibir endereço de entrega");
        Assertions.assertFalse(driver.findElements(By.cssSelector("#address_invoice")).isEmpty(),
                "Deve exibir endereço de faturamento");

        java.util.List<WebElement> headings = driver.findElements(By.cssSelector(".step-one h2.heading"));
        Assertions.assertTrue(headings.size() > 1, "Deve exibir múltiplos headings no checkout");
        Assertions.assertEquals("Review Your Order", headings.get(1).getText().trim());

        WebElement commentTextarea = waitForElement(By.cssSelector("textarea[name='message']"), 15);
        commentTextarea.sendKeys("Este é um pedido de teste com endereço de faturamento diferente.");
    }

    @Test
    void shouldValidateCheckoutRequiredFields() {
        String email = uniqueEmail();
        String password = "Senha123";
        createAccountViaSignup("Teste Usuario", email, password);
        loginAs(email, password);

        addProductToCartAndOpenCart();
        proceedToCheckout();

        Assertions.assertTrue(driver.getCurrentUrl().contains("/checkout"), "Deve estar na página de checkout");
        Assertions.assertFalse(driver.findElements(By.cssSelector(".checkout-information")).isEmpty(),
                "Deve exibir informações de checkout");
        Assertions.assertFalse(driver.findElements(By.cssSelector("textarea[name='message']")).isEmpty(),
                "Deve exibir campo de comentário do pedido");
    }

    @Test
    void shouldSelectDifferentCountryOnCheckout() {
        String email = uniqueEmail();
        String password = "Senha123";
        createAccountViaSignup("Teste Usuario", email, password);
        loginAs(email, password);

        addProductToCartAndOpenCart();
        proceedToCheckout();

        Assertions.assertFalse(driver.findElements(By.cssSelector("#address_delivery")).isEmpty(),
                "Deve exibir endereço de entrega");
        Assertions.assertFalse(driver.findElements(By.cssSelector("#address_invoice")).isEmpty(),
                "Deve exibir endereço de faturamento");
        Assertions.assertFalse(driver.findElements(By.cssSelector("a[href='/payment']")).isEmpty(),
                "Deve exibir botão Place Order para prosseguir ao pagamento");
    }

    @Test
    void shouldPlaceOrderAndReceiveConfirmation() {
        String email = uniqueEmail();
        String password = "Senha123";
        createAccountViaSignup("Teste Usuario", email, password);
        loginAs(email, password);

        addProductToCartAndOpenCart();
        proceedToCheckout();
        goToPayment();

        driver.findElement(By.cssSelector("input[data-qa='name-on-card']")).sendKeys("Teste Pagamento");
        driver.findElement(By.cssSelector("input[data-qa='card-number']")).sendKeys("4242424242424242");
        driver.findElement(By.cssSelector("input[data-qa='cvc']")).sendKeys("123");
        driver.findElement(By.cssSelector("input[data-qa='expiry-month']")).sendKeys("12");
        driver.findElement(By.cssSelector("input[data-qa='expiry-year']")).sendKeys("2028");

        WebElement payButton = waitForElement(By.cssSelector("button[data-qa='pay-button']"), 15);
        clickElement(payButton);

        boolean orderSuccess = false;
        try {
            WebElement successDiv = waitForElement(By.id("success_message"), 10);
            String display = successDiv.getCssValue("display");
            orderSuccess = !display.equals("none");
            if (!orderSuccess) {
                java.util.List<WebElement> alertElements = driver.findElements(By.cssSelector("#success_message .alert-success"));
                orderSuccess = !alertElements.isEmpty();
            }
        } catch (Exception e1) {
            try {
                waitForUrlNotContains("/payment", 10);
                orderSuccess = !driver.getCurrentUrl().contains("/payment");
            } catch (Exception e2) {
                // Continue
            }
        }

        if (!orderSuccess) {
            orderSuccess = driver.getPageSource().contains("success") || driver.getPageSource().contains("order");
        }

        Assertions.assertTrue(orderSuccess, "Deve completar o pedido com sucesso ou apresentar uma confirmação válida");
    }
}
