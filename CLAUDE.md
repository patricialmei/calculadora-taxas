# Calculadora de Taxas de Marketplace — regras do projeto

## Quem é a pessoa usuária
- Analista de requisitos, **nunca programou**, está aprendendo a desenvolver com IA.
- No trabalho (hub de integração com marketplaces) o sistema é **Java + Maven no Tomcat 9**.
  Este projeto é um treino para isso.

## O que é o projeto
Calculadora de taxas de marketplace: recebe o **preço de venda** e o **marketplace**
(Mercado Livre, Amazon, Shopee, Magalu) e devolve a **comissão**, a **tarifa fixa** e o
**valor líquido** para o vendedor. As taxas podem ser inventadas (é só treino).

## Etapas (uma por vez, nesta ordem)
1. Projeto Maven básico rodando um "olá"
2. Repositório Git e primeiro commit
3. Regra de cálculo de cada marketplace
4. Testes automáticos
5. Página web rodando no Tomcat 9
6. Subir pro GitHub com branch e pull request

## Como trabalhar
- O Claude escreve o código, mas **explica em português simples** o que fez e por quê,
  como para quem nunca viu Java (sem jargão sem explicação).
- **Uma etapa por vez.** Não adiantar etapas seguintes sem pedido explícito.
- No fim de cada etapa, dizer **como conferir se funcionou** (comando exato e o que
  deve aparecer na tela).
- Responder sempre em português.

## Ambiente
- Windows 11, PowerShell
- Java 21 (Temurin), Maven 3.10.2, Git 2.56
- Tomcat 9.0.124 em `C:\apache-tomcat-9.0.124`
- IntelliJ instalado
- Tomcat 9 usa `javax.servlet` (não `jakarta.servlet`) — importante na etapa 5.
- **Acentos no terminal do usuário:** rodar o `java` normalmente, SEM `-Dstdout.encoding=UTF-8`.
  No PowerShell do usuário essa opção é que quebra os acentos; sem ela o "Olá" aparece certo.
  Não sugerir essa opção. (Na captura de saída do Claude os acentos podem aparecer
  quebrados — isso é só da captura, não do terminal do usuário.)
