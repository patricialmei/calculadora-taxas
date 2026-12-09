# Calculadora de Taxas de Marketplace

Projeto de estudo: uma calculadora que mostra quanto o vendedor recebe de fato ao vender
um produto num marketplace, depois de descontadas a **comissão** e a **tarifa fixa**.

Você informa o **preço de venda** e o **marketplace**, e a calculadora devolve:

- a **comissão** (uma porcentagem do preço);
- a **tarifa fixa** (um valor cobrado por venda);
- o **valor líquido**, ou seja, o que sobra para o vendedor.

```
líquido = preço de venda − comissão − tarifa fixa
```

Ela funciona de dois jeitos: pelo **terminal** e por uma **página web** rodando no Tomcat.

## Marketplaces e taxas

> ⚠️ **As taxas são inventadas**, apenas parecidas com as reais. Não use para cálculos de verdade.

| Marketplace   | Comissão | Tarifa fixa |
|---------------|:--------:|:-----------:|
| Mercado Livre |   13%    |   R$ 6,00   |
| Amazon        |   15%    |   R$ 5,00   |
| Shopee        |   14%    |   R$ 4,00   |
| Magalu        |   16%    |   R$ 5,00   |

Exemplo com um produto de **R$ 100,00**:

| Marketplace   | Comissão | Tarifa fixa | Líquido   |
|---------------|---------:|------------:|----------:|
| Mercado Livre | R$ 13,00 |     R$ 6,00 | R$ 81,00  |
| Amazon        | R$ 15,00 |     R$ 5,00 | R$ 80,00  |
| Shopee        | R$ 14,00 |     R$ 4,00 | R$ 82,00  |
| Magalu        | R$ 16,00 |     R$ 5,00 | R$ 79,00  |

## Regras

1. **Preço zero ou negativo dá erro.** A calculadora não faz a conta e mostra a mensagem
   *"O preço de venda precisa ser maior que zero"*. Na página web, campo vazio ou texto que
   não é número (como `abc`) também mostram uma mensagem de erro.
2. **Líquido negativo dá aviso.** Se as taxas forem maiores que o preço, o valor é mostrado
   normalmente, mas com o aviso *"o vendedor está pagando pra vender"*.
   Exemplo: um produto de **R$ 5,00** no Mercado Livre deixa um líquido de **R$ -1,65**.
3. **Valores em reais, com 2 casas decimais.** A comissão é arredondada para centavos
   (de 0,5 para cima, sobe). A página aceita vírgula ou ponto: `10,50`, `10.50` e
   `1.234,56` funcionam.

## Tecnologias

| Tecnologia               | Para que serve no projeto                                     |
|--------------------------|---------------------------------------------------------------|
| **Java 21**              | Linguagem do projeto                                           |
| **Maven**                | Compila, roda os testes e gera o pacote `.war`                 |
| **JUnit 5**              | Testes automáticos da regra de cálculo                         |
| **Servlet 4.0 + JSP**    | Página web (padrão `javax`, compatível com o Tomcat 9)         |
| **JSTL 1.2** (Apache 1.2.5) | Comandos prontos usados na página JSP (`c:if`, `c:forEach`, `c:out`) |
| **Tomcat 9**             | Servidor que roda a página web                                 |

## Como o código está organizado

```
src/
├── main/
│   ├── java/br/com/treino/calculadora/
│   │   ├── Marketplace.java          → lista dos marketplaces e suas taxas
│   │   ├── CalculadoraTaxas.java     → a regra de cálculo (inclusive o erro de preço ≤ 0)
│   │   ├── ResultadoCalculo.java     → o resultado: comissão, tarifa, líquido e o aviso
│   │   ├── FormatoMoeda.java         → formata valores como R$ 1.234,56
│   │   ├── App.java                  → versão de terminal (mostra exemplos)
│   │   └── web/CalculadoraServlet.java → recebe o formulário e chama a calculadora
│   └── webapp/WEB-INF/calculadora.jsp  → a página web
└── test/java/br/com/treino/calculadora/
    └── CalculadoraTaxasTest.java     → testes automáticos
```

A regra de cálculo fica em um lugar só (`CalculadoraTaxas`). O terminal e a página web
usam a mesma regra. Para incluir um marketplace novo, basta uma linha no `Marketplace.java`:
ele aparece sozinho no terminal e na página.

## Como rodar

### Pré-requisitos

- Java 21
- Maven 3.9 ou mais novo
- Tomcat 9 (apenas para a página web)

Os comandos abaixo são para o PowerShell, no Windows, dentro da pasta do projeto.

### Testes automáticos

```powershell
mvn test
```

O resultado esperado no fim é:

```
Tests run: 10, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

Os testes conferem o cálculo de cada marketplace com R$ 100,00 e R$ 5,00, o aviso de líquido
negativo e o erro para preço zero e negativo.

### Versão de terminal

```powershell
mvn compile
java -cp target/classes br.com.treino.calculadora.App
```

Mostra o resultado dos marketplaces para R$ 100,00 e R$ 5,00.

### Página web no Tomcat 9

1. Gere o pacote `.war` (os testes rodam junto):

   ```powershell
   mvn clean package
   ```

2. Copie o arquivo gerado para a pasta `webapps` do Tomcat. Aqui, `CATALINA_HOME` é a
   variável que aponta para a pasta onde o Tomcat está instalado:

   ```powershell
   Copy-Item target\calculadora-taxas.war "$env:CATALINA_HOME\webapps\" -Force
   ```

3. Ligue o Tomcat e espere aparecer `Server startup in [...] milliseconds`:

   ```powershell
   & "$env:CATALINA_HOME\bin\startup.bat"
   ```

4. Abra no navegador: **http://localhost:8080/calculadora-taxas/**

5. Para desligar o Tomcat:

   ```powershell
   & "$env:CATALINA_HOME\bin\shutdown.bat"
   ```

## Sobre o projeto

Projeto de treino para aprender desenvolvimento Java com Maven e Tomcat, feito com a ajuda
do [Claude Code](https://claude.com/claude-code).
