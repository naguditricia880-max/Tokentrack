# TokenTrack Presentation Guide

## 1. Problem

People in a reception or office waiting line often do not know their position or who will be called next. TokenTrack gives each person a unique token and lets an attendant control the FIFO queue.

## 2. Objectives

Explain that the system registers people, assigns unique tokens, records service requests, shows positions and waiting counts, calls the next person, and safely serves or skips tokens.

## 3. UML and main classes

- `QueueToken`: shared token data and legal lifecycle operations
- `GeneralToken`, `TechnicalToken`, `AcademicToken`: category-specific subclasses
- `TokenStatus`: allowed lifecycle states
- `HelpDeskQueue`: queue storage and operations
- `Main`: console menu
- `TokenTrackTest`: PASS/FAIL verification

Point out the inheritance arrow, the queue aggregation, the status association, and the one-current-token relationship.

## 4. Encapsulation and abstraction

Token fields are private and final where they must not change. The status is changed only by `callForService()`, `markServed()`, and `markSkipped()`. Callers use `assignToken()`, `callNextToken()`, `markCurrentTokenServed()`, `skipCurrentToken()`, `findToken()`, and `getPosition()` instead of editing the collections.

## 5. Inheritance and code reuse

`QueueToken` owns shared fields and lifecycle methods. Subclasses share a constructor initialized by `super(...)` and override `getTokenCategory()` and `getServiceDescription()`. This avoids duplicate identity and status code.

## 6. Polymorphism

`HelpDeskQueue` stores objects in `ArrayList<QueueToken>`. When a single loop calls `getServiceDescription()`, Java invokes the override belonging to the actual object. This is dynamic method dispatch.

For example, adding `InternationalStudentToken` requires a new class and one category branch in `assignToken()`; the waiting queue does not need to learn the new type field-by-field.

## 7. Data integrity

The lifecycle is:

```text
WAITING -> CALLED -> SERVED
                  -> SKIPPED
```

Only one token can be called. Serving or skipping clears the current token. Final statuses cannot return to waiting. Positions are calculated from the linked FIFO queue.

## 8. Testing

Compile and run the test class:

```powershell
javac -d out src\*.java
java -cp out TokenTrackTest
```

Show the PASS summary and explain that tests cover FIFO, positions, lifecycle transitions, invalid input, duplicate prevention, and polymorphism.

## 9. Short live demonstration

Register two or three people, display the queue, call the head, serve or skip the current token, search a token, and display statistics.

## Lecturer questions and answers

**Why is `QueueToken` abstract?**

It represents shared common behaviour, while a category object should always be a concrete subclass.

**How does encapsulation protect data?**

Fields are private, identity is final, and status changes use checked methods. External code cannot directly change the internal queue or status.

**How is FIFO achieved?**

Tokens are added at the end of a `LinkedList` and removed from the front with `removeFirst()`.

**What prevents duplicate token numbers?**

`nextTokenNumber` increases after every successful registration. An unsuccessful category or validation attempt does not create a token.

**What happens if the queue is empty?**

`callNextToken()` throws an `IllegalStateException`, and `Main` catches it and displays an understandable message.

**How does polymorphism work here?**

The collection uses `QueueToken` references, but each element contains a subclass object. Java calls the matching subclass override at runtime.

**What is one risk of inheritance?**

Subclasses can become too specialized or create a deep hierarchy. The project avoids this with only three simple siblings under one parent and no unrelated inherited behaviour.

**Why does a served or skipped token stay searchable?**

The queue keeps all assigned tokens in `tokens`, while only `waitingQueue` controls waiting positions.
