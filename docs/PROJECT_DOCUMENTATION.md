# TokenTrack — Project Documentation

## MILESTONE ONE: OBJECT-ORIENTED DESIGN AND UML MODELLING

### Problem statement

Reception areas often need to manage several people waiting for different services. TokenTrack provides a local Java console application that assigns tokens and maintains their FIFO position, status, and service category. It allows an attendant to call, serve, or skip people without direct access to the queue collection.

### Project objectives

1. Assign a unique token to each registered person.
2. Record a person's name and requested service.
3. Display waiting people in FIFO order.
4. Report a token's current queue position.
5. Call the next waiting token.
6. Mark the current token as served or skipped.
7. Search for a token and show its status.
8. Prevent invalid operations and illegal status changes.
9. Demonstrate inheritance and runtime polymorphism.
10. Provide repeatable terminal tests.

### Scope

The application is limited to a local console session. It stores all token and queue data in memory. There is no database, networking, authentication, graphical interface, or persistence after the program exits.

### Assumptions

- Token numbers start at 1 and increase for each registration.
- Registration creates exactly one active waiting token.
- `WAITING` tokens appear in FIFO order.
- `CALLED` means that exactly one person is currently being served or has just been called.
- `SERVED` and `SKIPPED` are final statuses; neither token can return to the waiting queue.
- A waiting token may not be served or skipped unless it is the current called token.
- Names and service descriptions must contain at least one non-whitespace character.
- Token numbers must be positive integers.
- The program stores completed and skipped tokens so they remain searchable.
- A token number is not reused during one program run.

### Class responsibility table

| Class | Responsibility | Important data or behaviour |
|---|---|---|
| `QueueToken` | Defines shared token state and lifecycle validation | Token number, person name, service, status, common getters, status transitions |
| `GeneralToken` | Represents general enquiries or office services | Category and specialized service description |
| `TechnicalToken` | Represents technical support services | Category and specialized service description |
| `AcademicToken` | Represents academic assistance services | Category and specialized service description |
| `TokenStatus` | Defines legal token states | `WAITING`, `CALLED`, `SERVED`, `SKIPPED` |
| `HelpDeskQueue` | Owns token collections and queue operations | Assignment, FIFO waiting, searching, positions, current token, statistics |
| `Main` | Provides the console interface | Menu, input parsing, screen output |
| `TokenTrackTest` | Verifies behaviour | Explicit PASS/FAIL test checks |

### Proposed class structure

`QueueToken` is an abstract parent because every token shares required identity and lifecycle behaviour, but category-specific subclasses remain separate. `HelpDeskQueue` aggregates tokens in an `ArrayList` for history/search and a `LinkedList` for FIFO waiting operations. `TokenStatus` is an enum so invalid status strings are not accepted. `Main` depends on `HelpDeskQueue` instead of manipulating collections.

### Milestone checklist

| Milestone | Required evidence |
|---|---|
| MILESTONE ONE: OBJECT-ORIENTED DESIGN AND UML MODELLING | Problem, objectives, scope, assumptions, responsibility table, UML diagram, relationship and multiplicity explanations |
| MILESTONE TWO: ENCAPSULATION AND ABSTRACTION | Private fields, controlled transitions, public queue operations, validation |
| MILESTONE THREE: INHERITANCE AND CODE REUSABILITY | Abstract parent, meaningful subclasses, `extends`, `super`, and overrides |
| MILESTONE FOUR: POLYMORPHISM AND FLEXIBLE BEHAVIOUR | Parent-type collections, uniform loops, dynamic dispatch |
| MILESTONE FIVE: TESTING, DATA INTEGRITY AND PRESENTATION | Explicit tests, menu, README, traceability, presentation guide |

## MILESTONE TWO: ENCAPSULATION AND ABSTRACTION

### Encapsulation

`QueueToken` stores identity and mutable status in private fields. `tokenNumber`, `personName`, and `serviceDescription` are final because registration data does not need to be edited after creation. `status` is private and changes only through status methods that validate the current state.

`HelpDeskQueue` hides both the linked waiting queue and the complete token list. A console or test caller does not obtain mutable collection state; `getWaitingQueue()` returns a copy, so caller code cannot remove or reorder the real queue.

### Abstraction

The public queue API hides collection operations. A caller asks `callNextToken()` to call a person instead of removing an item from a linked list manually. The same idea applies to searching, position checking, and serving or skipping.

### Validation

The implementation rejects blank names, blank service descriptions, blank or unknown categories, non-positive token numbers, and illegal status transitions. It rejects calls from an empty queue or while another token is called. It rejects serving or skipping without a current called token.

### Why this protects data

Private data and public methods create a small, controlled interface. This prevents the current token, waiting order, and status from being changed accidentally by code outside `HelpDeskQueue` and `QueueToken`.

## MILESTONE THREE: INHERITANCE AND CODE REUSABILITY

### Parent and subclasses

`QueueToken` is an abstract parent containing the token number, person name, service description, status, status-transition methods, and `getTokenCategory()` requirement. `GeneralToken`, `TechnicalToken`, and `AcademicToken` are meaningful siblings because all are queue tokens but belong to different service categories.

Each subclass constructor calls `super(...)`, initializes the shared parent fields, and supplies category-specific overrides.

### Code reuse

There is only one implementation of token number storage, person name storage, status, and lifecycle transitions. This removes repeated fields and methods from the subclasses.

### Inheritance risk

An inheritance hierarchy can become difficult to maintain if subclasses are added for differences that do not represent real shared behaviour. The project avoids that risk by keeping the hierarchy shallow and limiting inheritance to genuine token categories. Specialized behaviour is small and explicit.

## MILESTONE FOUR: POLYMORPHISM AND FLEXIBLE BEHAVIOUR

`HelpDeskQueue` stores token objects using `QueueToken` references. The test and console code also use parent-type variables or collections when processing tokens.

For example:

```java
ArrayList<QueueToken> waiting = queue.getWaitingQueue();
for (QueueToken token : waiting) {
    System.out.println(token.getServiceDescription());
}
```

If `token` refers to a `TechnicalToken`, Java executes the technical override; if it refers to `AcademicToken`, Java executes the academic override. Java determines this from the actual object type at runtime. This is dynamic method dispatch.

A new token category can be added by creating one subclass and adding one category branch in `assignToken()`. The waiting queue loop remains unchanged because it already processes every object through the `QueueToken` interface.

## MILESTONE FIVE: TESTING, DATA INTEGRITY AND PRESENTATION

### Lifecycle

New tokens begin at `WAITING`. Calling changes the token to `CALLED`. Serving changes `CALLED` to `SERVED`; skipping changes `CALLED` to `SKIPPED`. Served and skipped tokens do not return to the waiting queue.

### Queue integrity

`waitingQueue` provides FIFO ordering. `callNextToken()` removes from the front and requires no existing current token. The `tokens` list remains a searchable history. `getPosition()` calculates a position only for tokens whose status is `WAITING`.

### Verification

`TokenTrackTest` uses explicit `PASS`/`FAIL` checks. It covers token generation, multiple registrations, FIFO order, positions, call/serve/skip operations, search, empty queues, invalid input, duplicate prevention, illegal transitions, and polymorphism.

The verified test result is 39 PASS and 0 FAIL.

### Presentation

Use `docs/PRESENTATION_GUIDE.md` for the live demonstration, UML explanation, and likely lecturer questions.
