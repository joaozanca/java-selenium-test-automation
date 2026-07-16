# 📋 Plano de Testes - Automationexercise.com

## ✅ Implementados

### LoginTests (2 testes)
- [x] shouldShowLoginPage - Verifica página de login
- [x] shouldLoginWithValidCredentials - Testa login com conta criada

### CartTests (4 testes)
- [x] shouldAddProductToCartAndVerifyCartPage - Adicionar produto
- [x] shouldShowCheckoutModalForGuestAfterAddingProductToCart - Checkout para visitante
- [x] shouldCheckoutAfterLoginAndAddProductToCart - Checkout logado
- [x] shouldPlaceOrderWithAnyPaymentData - Processamento de pagamento

### AccountTests (2 testes)
- [x] shouldCreateNewAccountViaSignupAndConfirmAccountCreated - Criar conta
- [x] shouldDeleteLoggedInAccountAndShowAccountDeletedMessage - Deletar conta

### ProductSearchTests (5 testes) - NOVA CLASSE
- [x] shouldSearchProductByName - Buscar por nome
- [x] shouldFilterProductsByCategory - Filtrar por categoria
- [x] shouldFilterProductsByBrand - Filtrar por marca
- [x] shouldViewProductDetails - Ver detalhes do produto
- [x] shouldAddProductToCartFromProductDetails - Adicionar do detalhe

### CartAdvancedTests (5 testes) - NOVA CLASSE
- [x] shouldRemoveProductFromCart - Remover produto
- [x] shouldUpdateProductQuantityInCart - Atualizar quantidade
- [x] shouldCalculateCartTotalCorrectly - Validar total
- [x] shouldViewEmptyCartMessage - Carrinho vazio
- [x] shouldProceedFromCartToCheckout - Ir para checkout

### CheckoutAdvancedTests (5 testes) - NOVA CLASSE
- [x] shouldCheckoutWithBillingAddressDifferentFromShipping - Endereço diferente
- [x] shouldValidateCheckoutRequiredFields - Validar campos obrigatórios
- [x] shouldSelectDifferentCountryOnCheckout - Selecionar país
- [x] shouldPlaceOrderAndReceiveConfirmation - Confirmação de pedido
- [x] (Extra) Placeholders para teste de cupom

---

## 🔄 Para Implementar Futuramente

### ReviewTests (Média Prioridade)
- [ ] shouldAddReviewToProduct - Adicionar avaliação/review
- [ ] shouldDisplayReviewOnProductPage - Exibir review adicionado
- [ ] shouldRateProductWithStars - Rating de 1-5 estrelas
- [ ] shouldLoadProductReviewsSection - Carregar seção de reviews

**Funcionalidades necessárias:**
- Seletores para botão "Write a Review"
- Campos: nome, email, título review, texto review, rating
- Validação que review aparece na página

---

### ContactTests (Baixa Prioridade)
- [ ] shouldFillContactForm - Preencher formulário de contato
- [ ] shouldSubmitContactForm - Enviar formulário
- [ ] shouldShowSuccessMessageOnContactSubmit - Mensagem de sucesso
- [ ] shouldValidateContactFormValidation - Validação de campos

**Funcionalidades necessárias:**
- URL: `/contact_us`
- Campos: name, email, subject, message
- Botão submit
- Mensagem de sucesso

---

### WishlistTests (Baixa Prioridade)
- [ ] shouldAddProductToWishlist - Adicionar aos favoritos
- [ ] shouldRemoveProductFromWishlist - Remover dos favoritos
- [ ] shouldViewWishlistPage - Exibir página de wishlist
- [ ] shouldAddWishlistProductToCart - Adicionar wishlist ao carrinho

**Funcionalidades necessárias:**
- Botão "Add to Wishlist" em produto
- Página de wishlist
- Ícone do coração no produto

---

### PasswordRecoveryTests (Média Prioridade)
- [ ] shouldAccessForgotPasswordPage - Acessar página
- [ ] shouldRequestPasswordReset - Solicitar reset
- [ ] shouldReceiveResetEmail - Validar email (mock)
- [ ] shouldResetPasswordWithNewPassword - Resetar senha

**Funcionalidades necessárias:**
- Link "Forgot password?" na página de login
- Formulário com email
- Página de reset de senha

---

### OrderHistoryTests (Média Prioridade)
- [ ] shouldViewOrderHistory - Ver histórico de pedidos
- [ ] shouldViewOrderDetails - Ver detalhes de um pedido
- [ ] shouldDownloadInvoice - Download de nota fiscal
- [ ] shouldReorderPreviousOrder - Repetir pedido anterior

**Funcionalidades necessárias:**
- Página de "My Orders" após login
- Detalhes de cada pedido
- Botão download/imprimir

---

### CategoryNavigationTests (Baixa Prioridade)
- [ ] shouldNavigateToWomenCategory - Categoria Mulheres
- [ ] shouldNavigateToMenCategory - Categoria Homens
- [ ] shouldNavigateToKidsCategory - Categoria Crianças
- [ ] shouldShowSubcategories - Subcategorias por categoria

**Funcionalidades necessárias:**
- Menu de categorias
- Links para cada categoria
- Filtros de subcategoria

---

### PromotionalCodeTests (Alta Prioridade)
- [ ] shouldApplyValidCoupon - Aplicar cupom válido
- [ ] shouldRejectInvalidCoupon - Rejeitar cupom inválido
- [ ] shouldShowDiscountOnTotal - Exibir desconto no total
- [ ] shouldRemoveCoupon - Remover cupom aplicado

**Funcionalidades necessárias:**
- Campo de cupom no carrinho
- Validação de cupom
- Cálculo do desconto

---

### PaymentMethodTests (Média Prioridade)
- [ ] shouldProcessVisa - Visa
- [ ] shouldProcessMastercard - Mastercard
- [ ] shouldProcessAmex - American Express
- [ ] shouldHandleDeclinedCard - Cartão recusado

**Funcionalidades necessárias:**
- Diferentes tipos de cartão
- Validação de número
- Tratamento de erros

---

### BrandFilterTests (Baixa Prioridade)
- [ ] shouldFilterByMultipleBrands - Filtrar por múltiplas marcas
- [ ] shouldClearBrandFilter - Limpar filtro
- [ ] shouldShowProductCountByBrand - Contar produtos

---

### SortTests (Média Prioridade)
- [ ] shouldSortByPrice - Ordenar por preço
- [ ] shouldSortByRating - Ordenar por avaliação
- [ ] shouldSortAscending - Ordem crescente
- [ ] shouldSortDescending - Ordem decrescente

**Funcionalidades necessárias:**
- Select/Dropdown de ordenação
- Validação da ordem

---

## 📊 Resumo de Cobertura

### Atual: 16 testes ✅
- Login: 2 testes
- Carrinho: 4 testes
- Conta: 2 testes
- Busca: 5 testes
- Carrinho Avançado: 5 testes
- Checkout Avançado: 5 testes

### Futuro: ~50+ testes possíveis
- Review Tests: 4
- Contact Tests: 4
- Wishlist Tests: 4
- Password Recovery: 4
- Order History: 4
- Category Navigation: 4
- Promotional Codes: 4
- Payment Methods: 4
- Brand Filter: 3
- Sort Tests: 4

---

## 🎯 Próximos Passos Recomendados

1. **Validar testes atuais** (ProductSearchTests, CartAdvancedTests, CheckoutAdvancedTests)
2. **Implementar PromotionalCodeTests** (Alta prioridade)
3. **Implementar ReviewTests** (Média prioridade, alta valor)
4. **Implementar PasswordRecoveryTests** (Média prioridade)
5. **Implementar OrderHistoryTests** (Médio impacto)

---

## 📝 Notas

- Todos os testes usam helpers de `BaseTest.java`
- Emails únicos são gerados com `uniqueEmail()`
- Contas são criadas com `createAccountViaSignup()`
- Login é feito com `loginAs()`
- Use `waitForElement()` para waits explícitos
