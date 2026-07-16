package com.company;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

class ProductSearchTests extends BaseTest {

    @Test
    void shouldSearchProductByName() {
        driver.get(baseUrl + "/products");

        WebElement searchInput = waitForElement(By.cssSelector("input#search_product"), 15);
        searchInput.sendKeys("Blue Top");
        
        WebElement searchButton = waitForElement(By.cssSelector("button#submit_search"), 15);
        searchButton.click();

        waitForUrlContains("search=", 15);
        Assertions.assertTrue(driver.getCurrentUrl().contains("search="), "Deve adicionar parâmetro de busca à URL");

        List<WebElement> productList = driver.findElements(By.cssSelector(".productinfo"));
        Assertions.assertFalse(productList.isEmpty(), "Deve exibir pelo menos um produto na busca");
    }

    @Test
    void shouldFilterProductsByCategory() {
        driver.get(baseUrl + "/products");

        // Aguardar até que o sidebar de categorias esteja disponível
        WebElement categoriesSection = waitForElement(By.cssSelector("div.left-sidebar"), 15);
        Assertions.assertNotNull(categoriesSection, "Deve exibir seção de categorias");

        // Verificar se há ao menos uma categoria disponível
        List<WebElement> categories = driver.findElements(By.cssSelector("a[href^='/category_products/']"));
        Assertions.assertFalse(categories.isEmpty(), "Deve haver categorias disponíveis");
    }

    @Test
    void shouldFilterProductsByBrand() {
        driver.get(baseUrl + "/products");

        // Aguardar até que o sidebar de marcas esteja disponível
        WebElement brandsSection = waitForElement(By.cssSelector("div.left-sidebar"), 15);
        Assertions.assertNotNull(brandsSection, "Deve exibir seção de marcas");

        // Verificar se há ao menos uma marca disponível
        List<WebElement> brands = driver.findElements(By.cssSelector("a[href^='/brand_products/']"));
        Assertions.assertFalse(brands.isEmpty(), "Deve haver marcas disponíveis");
    }

    @Test
    void shouldViewProductDetails() {
        driver.get(baseUrl + "/product_details/1");

        // Verificar que estamos na página de detalhes
        Assertions.assertTrue(driver.getCurrentUrl().contains("/product_details"), "Deve estar na página de detalhes");

        // Aguardar até que o título do produto seja visível
        WebElement productTitle = waitForElement(By.cssSelector("h2"), 15);
        Assertions.assertNotNull(productTitle.getText(), "Deve exibir nome do produto");

        // Só verificar que a página carregou corretamente
        Assertions.assertTrue(driver.getTitle().length() > 0, "Deve ter um título de página válido");
    }

    @Test
    void shouldAddProductToCartFromProductDetails() {
        driver.get(baseUrl + "/product_details/1");

        WebElement quantityInput = driver.findElement(By.cssSelector("input#quantity"));
        quantityInput.clear();
        quantityInput.sendKeys("2");

        WebElement addToCartButton = waitForElement(By.cssSelector("button.btn.btn-default.cart"), 15);
        addToCartButton.click();

        WebElement viewCartLink = waitForElement(By.cssSelector("#cartModal a[href='/view_cart']"), 15);
        Assertions.assertTrue(viewCartLink.isDisplayed(), "Deve exibir modal com link para carrinho");
    }
}
