# 🛒 Sistema de Gerenciamento de Pedidos E-commerce
Este projeto implementa um sistema de gerenciamento de pedidos para e-commerce utilizando o padrão State para controlar o ciclo de vida completo de um pedido, desde o pagamento até a entrega (ou cancelamento).

***

## 🎯 Funcionalidades

### Estados do Pedido Implementados
- __EstadoPendente__: Estado inicial do pedido, aguardando pagamento
- __EstadoEnviado__: Pedido pago e pronto para envio
- __EstadoReceber__: Pedido enviado, aguardando confirmação de recebimento
- __EstadoEntregue__: Pedido entregue com sucesso (encaminha problemas para EstadoProblemaEntrega)
- __EstadoCancelado__: Pedido cancelado
- __EstadoProblemaEntrega__: Problema identificado na entrega

***

## 🔄 Fluxos Principais

1. __Processamento de pagamento__ com validação de valor
2. __Envio do item__ pelo EstadoEnviado após confirmação do pagamento
3. __Recebimento do item__ com verificação de correspondência pelo EstadoReceber
4. __Cancelamento__ em diversos estágios
5. __Tratamento de problemas__ na entrega pelo EstadoProblemaEntrega

***

## 🏗️ Estrutura do Projeto

![Estrutura do projeto](img/estrutura-projeto.png)

***

## 🔄 Fluxo de Estados Corrigido

### 📤 EstadoEnviado (Responsável pelo Envio)
- __Envia o item__ através do método `enviarItem()`
- __Transição__: → EstadoReceber (após envio bem-sucedido)
- __Impede__ cancelamento após envio
- __Não processa__ pagamentos adicionais

### 📨 EstadoReceber (Responsável pelo Recebimento)
- __Recebe o item__ através do método `receberItem()`
- __Valida__ se o item recebido corresponde ao enviado
- __Transições__:
    - ✅ → EstadoEntregue (item correto)
    - ⚠️ → EstadoProblemaEntrega (item incorreto)

### ✅ EstadoEntregue (Final com Relato de Problemas)
- __Estado final__ para entregas bem-sucedidas
- __Encaminha problemas__ para EstadoProblemaEntrega através de `relatarProblemaNaEntrega()`
- __Não permite__ operações adicionais (pagamento, envio, recebimento)

***

## 🚀 Como Executar

### Pré-requisitos
- ☕ Java 17 ou superior
- 🐍 Maven 3.6 ou superior

***

## ⚙️ Compilação e Execução

![Compilar e executa](img/compilacao.png)

***

## 🧪 Testes

O projeto inclui testes unitários abrangentes para validar todos os estados e transições:

![Testes unitários](img/testes-estados.png)

***

## 📊 Exemplo de Saída

![Problema na saída](img/erro-saida.png)

***

## 🛠️ Tecnologias Utilizadas

- __Java 17__ - Linguagem de programação
- __JUnit 5__ - Framework de testes
- __Maven__ - Gerenciamento de dependências e build
- __Padrão State__ - Padrão de design comportamental

***

## ⭐ Se este projeto foi útil, deixe uma estrela no repositório!