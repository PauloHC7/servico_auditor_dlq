# Serviço de Auditoria de DLQ (Dead Letter Queue)

Este microserviço consome eventos que falharam e caíram na DLQ, aplicando uma regra de triagem de severidade baseada no volume de itens, persistindo essas informações em um banco de dados.

## Decisão Arquitetural: Arquitetura Hexagonal

Para este serviço, optei por utilizar a **Arquitetura Hexagonal**. O objetivo principal é garantir o **isolamento absoluto do Domínio**. 

**Justificativa e Organização:**
1. **Proteção da Regra de Negócio:** A lógica de triagem (definição de prioridade HIGH, MEDIUM, LOW) e a entidade `AuditLog` estão contidas no núcleo da aplicação (`application/domain`). Este núcleo é feito puramente em Java, sem nenhuma anotação de framework (JPA, Spring ou AWS).
2. **Inversão de Dependência:** O domínio não chama o banco de dados diretamente. Ele define uma porta de saída (`SaveAuditLogPort`). Quem implementa essa porta é o adaptador de persistência. Isso garante que o banco de dados dependa do domínio, e não o contrário.
3. **Flexibilidade de Infraestrutura:** Se amanhã o serviço deixar de ler do SQS e passar a ler do Kafka, ou se trocar o banco H2 por MongoDB, o núcleo da aplicação permanecerá intocado. Apenas os adaptadores (`adapters/in` e `adapters/out`) precisarão ser reescritos.

A estrutura foi dividida em três grandes blocos:
* **Domain:** Contém o domínio.
* **Application** Contém as regras de negócio (Services) e as interfaces (Ports).
* **Infastucture:** Contém as implementações técnicas que interagem com o mundo externo (SQS SQS Listener, Spring Data JPA, DTOs).

auditoria/
├── AuditoriaApplication.java
│
├── application/
│   ├── ports/
│   │   ├── in/
│   │   │   ├── DeadLetterCommand.java
│   │   │   └── ProcessDeadLetterUseCase.java
│   │   └── out/
│   │       └── SaveAuditLogPort.java
│   └── services/ 
│       ├── ProcessDeadLetterService.java
│       └── UseCaseConfig.java
│
├── domain/
│   └── AuditLog.java
│
└── infrastructure
    └──adapters/
        ├── in/
        │   │   
        │   └── dto/
        │       ├── DlqListenerAdapter.java
        │       ├── OrderMessageDto.java
        │       └── OrderItemDto.java
        └── out/
            └── persistence/
                ├── AuditLogJpaEntity.java
                ├── AuditLogRepository.java
                └── AuditLogPersistenceAdapter.java
