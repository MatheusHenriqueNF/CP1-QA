# Checkpoint - Automação de Testes Web com Java, JUnit e Selenium

## Descrição
Este projeto foi desenvolvido com o objetivo de realizar a automação de testes web utilizando **Java**, **JUnit** e **Selenium WebDriver**.

A aplicação escolhida para os testes foi o site **SauceDemo**, bastante utilizado para práticas de automação por simular um sistema real de login e navegação.

O checkpoint contempla **4 cenários de teste**, sendo:

- **1 cenário de sucesso**
- **3 cenários de exceção**

---

## Tecnologias utilizadas

- Java
- JUnit
- Selenium WebDriver
- Google Chrome
- ChromeDriver

---

## Site utilizado nos testes

- [https://www.saucedemo.com/](https://www.saucedemo.com/)

---

## Cenários automatizados

### 1. Cenário de sucesso: login válido
Neste teste, o sistema deve permitir o acesso do usuário quando forem informadas credenciais válidas.

**Dados utilizados:**
- Usuário: `standard_user`
- Senha: `secret_sauce`

**Resultado esperado:**
- O login é realizado com sucesso
- O usuário é redirecionado para a página de produtos
- O carrinho de compras fica visível na tela

---

### 2. Cenário de exceção: usuário inválido
Neste teste, é informado um nome de usuário incorreto com uma senha válida.

**Dados utilizados:**
- Usuário: `usuario_invalido`
- Senha: `secret_sauce`

**Resultado esperado:**
- O sistema não permite o login
- Uma mensagem de erro é exibida ao usuário
- O usuário permanece na tela inicial

---

### 3. Cenário de exceção: senha inválida
Neste teste, é informado um usuário válido com senha incorreta.

**Dados utilizados:**
- Usuário: `standard_user`
- Senha: `senha_errada`

**Resultado esperado:**
- O sistema não permite o login
- Uma mensagem de erro é exibida ao usuário
- O usuário permanece na tela inicial

---

### 4. Cenário de exceção: campos vazios
Neste teste, o botão de login é acionado sem preencher os campos obrigatórios.

**Resultado esperado:**
- O sistema não permite o login
- Uma mensagem de erro é exibida informando a obrigatoriedade do preenchimento
- O usuário permanece na página de login

---

## Estrutura dos testes
Os testes foram implementados em uma classe de automação contendo métodos anotados com `@Test`, cada um representando um cenário específico.

Também foram utilizados:
- `@Before` para abrir o navegador antes de cada teste

---

## Autor
Matheus Henrique Nascimento de Freitas - RM 560442
