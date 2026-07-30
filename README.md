# Padrões de Projeto com Java e Spring

Projeto desenvolvido como desafio prático do curso "Design Patterns com Java: Dos Clássicos (GoF) ao Spring Framework" (DIO). O objetivo foi aplicar três padrões de projeto clássicos em uma API REST simples de pedidos.

## 🎯 Padrões aplicados

- **Singleton** — `EstoqueManager` garante uma única instância controlando o estoque disponível em toda a aplicação.
- **Strategy** — `EstrategiaPagamento` define um contrato comum para diferentes formas de pagamento (Pix, Cartão, Boleto), cada uma com sua própria regra de cálculo de valor final.
- **Facade** — `PedidoFacade` centraliza a lógica de negócio, orquestrando o estoque e o pagamento por trás de uma interface simples.

## 🛠️ Tecnologias

- Java 21
- Spring Boot
- Maven

## 📦 Estrutura
com.example.pedidos
├── controller/ → PedidoController (API REST)
├── estoque/ → EstoqueManager (Singleton)
├── pagamento/ → EstrategiaPagamento + Pix, Cartão, Boleto (Strategy)
└── pedido/ → PedidoFacade (Facade)


## ▶️ Como executar

```bash
./mvnw spring-boot:run
```

A API sobe em `http://localhost:8080`.

## 🧪 Exemplo de uso

POST /pedidos?quantidade=5&valorUnitario=100&metodoPagamento=pix


Retorna algo como:

Pedido confirmado! Método: PIX | Valor final: R$ 475,00 | Estoque restante: 45


Métodos de pagamento aceitos: `pix`, `cartao`, `boleto`.

## ✍️ Autora

Desenvolvido por Mikaeli Veiga como parte dos estudos em direção à carreira de Technical Artist.
