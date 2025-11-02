# Projeto: App de Gestão para Oficina "Martelinho de Ouro"

**Status do Projeto:** _Conceitual (Em Desenvolvimento Acadêmico)_

Este repositório contém o planejamento e a modelagem de dados inicial para um aplicativo Android focado na gestão de fluxo de trabalho (workflow) para pequenas e médias oficinas de funilaria e pintura.

O projeto está sendo desenvolvido como parte de um trabalho acadêmico, utilizando a empresa fictícia "Martelinho de Ouro - Funilaria e Pintura" (Curitiba-PR) como estudo de caso.

## 1. O Problema (Situação-Problema)

A "Martelinho de Ouro", como muitas oficinas do setor, sofre com problemas de gestão operacional devido ao uso de métodos manuais (pranchetas, Ordens de Serviço em papel, planilhas não integradas).

Isso leva a:
* **Desorganização do Fluxo:** Dificuldade em saber o status exato de cada veículo (na funilaria, na pintura, aguardando peça, etc.).
* **Gestão de Materiais Ineficiente:** Compras emergenciais e paradas de serviço por falta de insumos (tintas, vernizes, lixas).
* **Falha na Comunicação:** Informações se perdem entre a recepção (Sr. Sidney) e os técnicos.
* **Atrasos na Entrega:** A falta de previsibilidade afeta o cumprimento de prazos com os clientes.

## 2. A Solução Proposta

O objetivo deste projeto é desenvolver um protótipo funcional (MVP) de um aplicativo **Android Nativo** que centraliza as informações e digitaliza o "chão de fábrica" da oficina.

O aplicativo permitirá que o gestor (Sr. Sidney) e os técnicos acompanhem em tempo real o andamento de todos os serviços.

### Funcionalidades Planejadas (MVP)
* **Cadastro de Clientes e Veículos:** Manter um histórico dos clientes e seus carros.
* **Criação de Ordem de Serviço (OS):** Digitalizar a entrada do veículo, com descrição dos serviços.
* **Tracking de Status (Kanban):** Atualizar o status da OS com um toque (ex: "Em Funilaria" -> "Em Preparação").
* **Controle de Estoque Básico:** Dar baixa em materiais usados em uma OS específica.
* **Sincronização em Nuvem:** Todos os dados são salvos em tempo real, acessíveis de múltiplos dispositivos.

## 3. Pilha de Tecnologia (Stack)

* **Plataforma:** Android Nativo
* **Linguagem:** Kotlin
* **Backend (BaaS):** Google Firebase
    * **Banco de Dados:** Cloud Firestore (para dados NoSQL em tempo real)
    * **Autenticação:** Firebase Authentication (para login de funcionários)
* **Design e Prototipação:** Figma
* **Metodologia:** Ágil (Scrum) com práticas de TDD (Test-Driven Development)

## 4. Modelagem de Código (Kotlin Data Classes)

A estrutura central da aplicação é baseada na modelagem de dados. Utilizamos `data class` em Kotlin por sua capacidade de armazenar estado de forma concisa e imutável, facilitando a integração com o Firebase Firestore.

Abaixo está a modelagem de dados inicial:

### `StatusOS.kt`
Um `enum` é usado para controlar os estágios do serviço. Isso é crucial para evitar "magic strings" (strings de texto soltas) no código, garantindo consistência no fluxo de trabalho.

```kotlin
/**
 * Enum para controlar os estágios do serviço.
 * Isso evita o uso de 'Strings mágicas' (ex: "em pintura") e previne erros.
 */
enum class StatusOS {
    AGUARDANDO_APROVACAO, // Orçamento enviado ao cliente
    AGUARDANDO_PECA,      // Peça necessária pedida
    EM_FUNILARIA,         // Serviço de lataria em andamento
    EM_PREPARACAO,        // Preparação para pintura (massa, lixamento)
    EM_PINTURA,           // Na cabine de pintura
    EM_MONTAGEM,          // Montagem e polimento
    FINALIZADO,           // Pronto para entrega
    CANCELADO             // Serviço cancelado
}
