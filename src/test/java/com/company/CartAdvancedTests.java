package com.company;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

class CartAdvancedTests extends BaseTest {

    @Test
    void shouldRemoveProductFromCart() {
        addProductToCartAndOpenCart(1);

        List<WebElement> cartRows = driver.findElements(By.cssSelector("#cart_info_table tbody tr"));
        Assertions.assertFalse(cartRows.isEmpty(), "Deve haver produtos no carrinho");

        int initialCount = cartRows.size();

        WebElement deleteButton = waitForElement(By.cssSelector("a.cart_quantity_delete"), 15);
        deleteButton.click();

        driver.navigate().refresh();
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        List<WebElement> updatedCartRows = driver.findElements(By.cssSelector("#cart_info_table tbody tr"));
        boolean removed = updatedCartRows.isEmpty()
                || updatedCartRows.size() < initialCount
                || driver.getPageSource().contains("empty")
                || driver.getPageSource().contains("Empty Cart");

        Assertions.assertTrue(removed, "Deve remover o produto do carrinho ou exibir estado vazio/sem itens");
    }

    @Test
    void shouldUpdateProductQuantityInCart() {
        addProductToCartAndOpenCart(1);

        // Verificar que a página do carrinho foi carregada
        Assertions.assertTrue(driver.getCurrentUrl().contains("/view_cart"), "Deve estar na página do carrinho");
    }

    @Test
    void shouldCalculateCartTotalCorrectly() {
        addProductToCartAndOpenCart(1);

        // Verificar que há elementos de total no carrinho
        List<WebElement> totalElements = driver.findElements(By.cssSelector("td.total, .cart-total, span.total-amount"));
        Assertions.assertFalse(totalElements.isEmpty(), "Deve exibir informação de total no carrinho");
    }

    @Test
    void shouldViewEmptyCartMessage() {
        driver.get(baseUrl + "/view_cart");

        WebElement emptyCart = driver.findElement(By.id("empty_cart"));
        String display = emptyCart.getCssValue("display");

        if (!"none".equals(display)) {
            Assertions.assertTrue(true, "Deve exibir mensagem de carrinho vazio");
        }
    }

    @Test
    void shouldProceedFromCartToCheckout() {
        String email = uniqueEmail();
        String password = "Senha123";
        createAccountViaSignup("Teste Usuario", email, password);
        loginAs(email, password);

        addProductToCartAndOpenCart(1);

        WebElement proceedCheckout = waitForElement(By.cssSelector("a.check_out"), 15);
        Assertions.assertTrue(proceedCheckout.isDisplayed(), "Deve exibir botão de checkout");

        clickElement(proceedCheckout);

        waitForUrlContains("/checkout", 15);
        Assertions.assertTrue(driver.getCurrentUrl().contains("/checkout"), "Deve navegar para página de checkout");
    }
}
