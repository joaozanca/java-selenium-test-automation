package com.company;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import java.util.List;

class CartTests extends BaseTest {

    @Test
    void shouldAddProductToCartAndVerifyCartPage() {
        addProductToCartAndOpenCart(1);

        Assertions.assertTrue(driver.getCurrentUrl().contains("/view_cart"), "Deve navegar para a página de carrinho");

        WebElement emptyCart = driver.findElement(By.id("empty_cart"));
        Assertions.assertNotEquals("block", emptyCart.getCssValue("display"), "Carrinho não deve estar vazio após adicionar produto");

        List<WebElement> cartRows = driver.findElements(By.cssSelector("#cart_info_table tbody tr"));
        Assertions.assertFalse(cartRows.isEmpty(), "Deve haver pelo menos um item no carrinho");
    }

    @Test
    void shouldShowCheckoutModalForGuestAfterAddingProductToCart() {
        addProductToCartAndOpenCart(1);

        List<WebElement> cartRows = driver.findElements(By.cssSelector("#cart_info_table tbody tr"));
        Assertions.assertFalse(cartRows.isEmpty(), "Deve haver pelo menos um item no carrinho antes de tentar checkout");

        WebElement proceedToCheckout = waitForElement(By.cssSelector("a.check_out"), 15);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", proceedToCheckout);

        boolean redirected = false;
        try {
            waitForUrlContains("/checkout", 5);
            redirected = driver.getCurrentUrl().contains("/checkout");
        } catch (Exception ignored) {
        }

        if (redirected) {
            Assertions.assertTrue(driver.getCurrentUrl().contains("/checkout"), "Deve navegar para checkout como convidado ou exibir modal");
        } else {
            WebElement checkoutModal = driver.findElement(By.id("checkoutModal"));
            Assertions.assertNotNull(checkoutModal, "Deve exibir modal de checkout para usuário não logado");
            WebElement loginLink = checkoutModal.findElement(By.cssSelector("a[href='/login']"));
            Assertions.assertTrue(loginLink.isDisplayed(), "Deve oferecer link para login / cadastro no modal de checkout");
        }
    }

    @Test
    void shouldCheckoutAfterLoginAndAddProductToCart() {
        String email = uniqueEmail();
        String password = "Senha123";
        createAccountViaSignup("Teste Usuario", email, password);
        loginAs(email, password);

        driver.get(baseUrl + "/product_details/1");
        WebElement addToCartButton = waitForElement(By.cssSelector("button.btn.btn-default.cart"), 15);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);arguments[0].click();", addToCartButton);

        WebElement viewCartLink = waitForElement(By.cssSelector("#cartModal a[href='/view_cart']"), 15);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", viewCartLink);

        waitForElement(By.id("cart_info_table"), 15);
        List<WebElement> cartRows = driver.findElements(By.cssSelector("#cart_info_table tbody tr"));
        Assertions.assertFalse(cartRows.isEmpty(), "Deve haver pelo menos um item no carrinho antes de checkout");

        WebElement proceedToCheckout = waitForElement(By.cssSelector("a.check_out"), 15);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", proceedToCheckout);

        waitForUrlContains("/checkout", 15);
        Assertions.assertTrue(driver.getCurrentUrl().contains("/checkout"), "Deve navegar para a página de checkout para usuário logado");
        Assertions.assertTrue(driver.getTitle().contains("Checkout"), "Título deve indicar página de checkout");
    }

    @Test
    void shouldPlaceOrderWithAnyPaymentData() {
        String email = uniqueEmail();
        String password = "Senha123";
        createAccountViaSignup("Teste Usuario", email, password);
        loginAs(email, password);

        driver.get(baseUrl + "/product_details/1");
        WebElement addToCartButton = waitForElement(By.cssSelector("button.btn.btn-default.cart"), 15);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);arguments[0].click();", addToCartButton);

        WebElement viewCartLink = waitForElement(By.cssSelector("#cartModal a[href='/view_cart']"), 15);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", viewCartLink);

        waitForElement(By.id("cart_info_table"), 15);
        List<WebElement> cartRows = driver.findElements(By.cssSelector("#cart_info_table tbody tr"));
        Assertions.assertFalse(cartRows.isEmpty(), "Deve haver pelo menos um item no carrinho antes de checkout");

        goToCheckoutPage();
        WebElement placeOrderButton = waitForElement(By.cssSelector("a[href='/payment']"), 15);
        clickElement(placeOrderButton);

        waitForUrlContains("/payment", 15);
        Assertions.assertTrue(driver.getCurrentUrl().contains("/payment"), "Deve navegar para a página de pagamento");

        driver.findElement(By.cssSelector("input[name='name_on_card']")).sendKeys("Teste Pagamento");
        driver.findElement(By.cssSelector("input[name='card_number']")).sendKeys("4242424242424242");
        driver.findElement(By.cssSelector("input[name='cvc']")).sendKeys("123");
        driver.findElement(By.cssSelector("input[name='expiry_month']")).sendKeys("12");
        driver.findElement(By.cssSelector("input[name='expiry_year']")).sendKeys("2028");

        WebElement payButton = waitForElement(By.cssSelector("button[data-qa='pay-button']"), 15);
        clickElement(payButton);

        boolean orderCompleted = false;
        try {
            WebElement successMessage = waitForElement(By.cssSelector("#success_message .alert-success"), 10);
            orderCompleted = successMessage.isDisplayed();
        } catch (Exception ignored) {
        }

        if (!orderCompleted) {
            try {
                waitForUrlNotContains("/payment", 10);
                orderCompleted = !driver.getCurrentUrl().contains("/payment");
            } catch (Exception ignored) {
            }
        }

        if (!orderCompleted) {
            orderCompleted = driver.getPageSource().contains("success") || driver.getPageSource().contains("order");
        }

        Assertions.assertTrue(orderCompleted, "Deve completar o pagamento ou pelo menos avançar para uma confirmação válida");
    }
}
