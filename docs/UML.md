# TokenTrack UML Class Diagram

```mermaid
classDiagram
    class QueueToken {
        <<abstract>>
        -int tokenNumber
        -String personName
        -String serviceDescription
        -TokenStatus status
        +QueueToken(int tokenNumber, String personName, String serviceDescription)
        +getTokenNumber() int
        +getPersonName() String
        +getServiceDescription() String
        +getStatus() TokenStatus
        +getTokenCategory() String
        +callForService() void
        +markServed() void
        +markSkipped() void
    }

    class GeneralToken {
        +GeneralToken(int tokenNumber, String personName, String serviceDescription)
        +getServiceDescription() String
        +getTokenCategory() String
    }

    class TechnicalToken {
        +TechnicalToken(int tokenNumber, String personName, String serviceDescription)
        +getServiceDescription() String
        +getTokenCategory() String
    }

    class AcademicToken {
        +AcademicToken(int tokenNumber, String personName, String serviceDescription)
        +getServiceDescription() String
        +getTokenCategory() String
    }

    class HelpDeskQueue {
        -ArrayList~QueueToken~ tokens
        -LinkedList~QueueToken~ waitingQueue
        -QueueToken currentToken
        -int nextTokenNumber
        +assignToken(String personName, String serviceDescription, String category) QueueToken
        +callNextToken() QueueToken
        +markCurrentTokenServed() void
        +skipCurrentToken() void
        +findToken(int tokenNumber) QueueToken
        +getPosition(int tokenNumber) int
        +getWaitingCount() int
        +getWaitingQueue() ArrayList~QueueToken~
        +getCurrentToken() QueueToken
    }

    class TokenStatus {
        <<enumeration>>
        WAITING
        CALLED
        SERVED
        SKIPPED
    }

    class Main {
        +main(String[] args) void
        -printMenu() void
    }

    QueueToken <|-- GeneralToken
    QueueToken <|-- TechnicalToken
    QueueToken <|-- AcademicToken
    HelpDeskQueue "1" o-- "0..*" QueueToken : stores
    HelpDeskQueue "1" --> "0..1" QueueToken : current
    QueueToken --> TokenStatus : has
    Main ..> HelpDeskQueue : uses
```

## Relationship explanations

- **Inheritance:** `GeneralToken`, `TechnicalToken`, and `AcademicToken` extend `QueueToken`. This is appropriate because all represent queue tokens and share a number, person name, service description, status, and lifecycle methods. Subclasses add category-specific information and behaviour.
- **Aggregation:** `HelpDeskQueue` stores and manages zero or many `QueueToken` objects. The history collection and waiting queue both contain token objects. UML aggregation also represents that token objects are meaningful domain objects managed by the queue.
- **Association:** Each `QueueToken` has exactly one `TokenStatus` value at a time.
- **Dependency:** `Main` calls public methods on `HelpDeskQueue` and does not access its internal collections.
- **Multiplicity:** The queue contains zero or many tokens, while at most one token can be referenced as the current token.

## Visibility

- `-` means private.
- `+` means public.
- Protected fields are deliberately avoided: private attributes keep data controlled and subclasses are not given direct access to mutable data.
