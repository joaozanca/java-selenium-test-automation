# Automation Exercise Test Suite

Este projeto contém uma suíte de testes automatizados de interface web para o site [Automation Exercise](https://automationexercise.com), desenvolvida com Java, Maven, JUnit 5 e Selenium.

## Objetivo

Validar cenários principais de usuário no site, incluindo:

- cadastro e login
- busca e navegação de produtos
- adição de produtos ao carrinho
- fluxo de checkout e pagamento
- validação de páginas de conta

## Tecnologias

- Java 21
- Maven
- JUnit 5
- Selenium WebDriver
- WebDriverManager

## Estrutura do projeto

- src/test/java/com/company: classes de teste
- BaseTest.java: setup comum, helpers e utilidades de navegação
- pom.xml: configuração do Maven e dependências

## Como executar

Na pasta do projeto, rode:

```bash
mvn test
```

Para executar uma classe específica:

```bash
mvn -Dtest=LoginTests test
```

Para executar um método específico:

```bash
mvn -Dtest=LoginTests#shouldLoginWithValidCredentials test
```

## Observações

Os testes usam o navegador Chrome. Se o ChromeDriver não estiver disponível localmente, o projeto tenta baixá-lo automaticamente via WebDriverManager.

## Próximos passos

- melhorar a estabilidade dos testes em CI
- refatorar para Page Object Model
- adicionar cobertura para reviews, wishlist, recuperação de senha e cupons
