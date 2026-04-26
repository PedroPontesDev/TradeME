# 📄 Documento de Levantamento Funcional
## Sistema: Marketplace de Trocas (TrocaFácil)

---

# 🎯 1. VISÃO GERAL

O sistema será uma plataforma web desenvolvida com Spring Boot que permite que usuários realizem trocas de itens entre si.

Diferente de um marketplace tradicional:
- ❌ Não há venda direta
- ✅ Há negociação e troca entre usuários

O sistema poderá futuramente incluir:
- Chat em tempo real (WebSocket)
- Integração com WhatsApp
- Assinatura mensal (plano premium)

---

# 🧠 2. OBJETIVO DO SISTEMA

Permitir que usuários:
- Cadastrem itens
- Procurem itens
- Façam propostas de troca
- Negociem
- Finalizem trocas
- Avaliem outros usuários

---

# 👥 3. ATORES DO SISTEMA

## Usuário comum
- Pode cadastrar conta
- Pode anunciar itens
- Pode enviar propostas
- Pode avaliar outros usuários

## Admin (futuro)
- Gerenciar usuários
- Moderar conteúdo
- Gerenciar denúncias

---

# 📦 4. DOMÍNIO PRINCIPAL

## Entidades principais

### Usuario
Representa o usuário da plataforma

### ItemAnunciado
Item disponível para troca

### PropostaTroca
Proposta feita entre usuários

### MatchTroca
Representa uma troca aceita

### Avaliacao
Avaliação entre usuários após troca

---

# 🔄 5. CASOS DE USO (MVP)

## 5.1 Cadastro de usuário
- Usuário cria conta
- Sistema valida dados

## 5.2 Login
- Usuário autentica via JWT

## 5.3 Criar anúncio
- Usuário cadastra item
- Pode adicionar fotos

## 5.4 Listar anúncios
- Buscar por categoria
- Buscar por palavra-chave

## 5.5 Fazer proposta
- Usuário oferece um item em troca

## 5.6 Aceitar proposta
- Dono do item aceita proposta
- Sistema cria um Match

## 5.7 Recusar proposta
- Proposta é rejeitada

## 5.8 Avaliar usuário
- Após troca concluída
- Uma avaliação por match

---

# ⚖️ 6. REGRAS DE NEGÓCIO

## Usuario
- Email único
- Username único
- Usuário ativo/inativo

## Item
- Pertence a um usuário
- Não pode receber proposta se inativo

## Proposta
- Não pode propor para si mesmo
- Item oferecido deve pertencer ao usuário
- Não duplicar proposta ativa

## Match
- Só existe após proposta aceita
- Deve estar concluído para permitir avaliação

## Avaliação
- Um usuário só pode avaliar uma vez por match
- Não pode avaliar a si mesmo
- Deve participar do match

---

# ⭐ 7. REPUTAÇÃO

## Estratégia
- Média das avaliações recebidas

## Fórmula
media = soma das notas / quantidade de avaliações

---

# 🗂️ 8. ESTRUTURA DO PROJETO (SPRING)

```
controllers
services
repositories
dtos
entities
enums
exceptions
validators
config
```

---

# 🧪 9. MVP DEFINIDO

## Versão 1
- Cadastro e login
- CRUD de itens
- Propostas
- Aceitar/recusar proposta
- Avaliação

---

# 🚀 10. EVOLUÇÃO FUTURA

## Fase 2
- Match completo
- Avaliações avançadas

## Fase 3
- Chat (WebSocket)

## Fase 4
- Integração WhatsApp

## Fase 5
- Assinatura e cobrança

---

# 🧩 11. OBSERVAÇÕES IMPORTANTES

- Avaliação sempre ligada ao Match
- Separar regras de negócio no Service
- Evitar lógica no Controller

---

# ✅ 12. PRÓXIMOS PASSOS

1. Modelar entidades JPA
2. Criar DTOs
3. Implementar Services
4. Criar Controllers
5. Testar via Postman

---

# 📌 CONCLUSÃO

Este documento define a base funcional do sistema.

A partir daqui, o desenvolvimento deve seguir focando primeiro no domínio antes de integrações externas.

