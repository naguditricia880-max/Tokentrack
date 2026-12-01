# Requirements Traceability Table

| Examination requirement | Implementation evidence | Verification |
|---|---|---|
| Problem statement, objectives, scope | `docs/PROJECT_DOCUMENTATION.md` | Milestone One review |
| Assumptions | `docs/PROJECT_DOCUMENTATION.md` | Milestone One review |
| Main classes and responsibilities | `docs/PROJECT_DOCUMENTATION.md` class responsibility table | Milestone One review |
| UML class names and visibility | `docs/UML.md` | Milestone One review |
| UML inheritance and multiplicity | `docs/UML.md` | Milestone One review |
| Private attributes and getters | `QueueToken` private fields and public getters | Compile and source review |
| Controlled status changes | `QueueToken.callForService()`, `markServed()`, `markSkipped()` | Illegal-transition tests |
| Public queue abstraction | `HelpDeskQueue.assignToken()`, `callNextToken()`, `markCurrentTokenServed()`, `skipCurrentToken()`, `findToken()`, `getPosition()` | Test and console menu |
| Blank name/service validation | Constructor and `HelpDeskQueue.assignToken()` checks | Invalid-input tests |
| Invalid token number | `findToken()` and `getPosition()` positive-number checks | Invalid-input test |
| Duplicate token prevention | Monotonic `nextTokenNumber` | Duplicate test |
| Empty queue handling | `HelpDeskQueue.callNextToken()` | Empty queue test |
| Serving only called token | `QueueToken.markServed()` and `HelpDeskQueue` current-token guard | Illegal-transition test |
| Skipping only called token | `QueueToken.markSkipped()` and `HelpDeskQueue` current-token guard | Illegal-transition test |
| Abstract parent | `QueueToken` declared abstract | Compile and source review |
| `extends` and `super(...)` | General, Technical, and Academic subclasses | Compile |
| Method overriding | `getTokenCategory()` and `getServiceDescription()` | Polymorphism tests |
| Polymorphic collection | `ArrayList<QueueToken>` in `HelpDeskQueue` and test array | Polymorphism tests |
| Uniform loop | `Main.displayWaitingQueue()` and test description loop | Source review |
| FIFO queue order | `LinkedList` add-last/remove-first behavior | FIFO tests |
| Queue position | `HelpDeskQueue.getPosition()` | Position tests |
| Search | `HelpDeskQueue.findToken()` | Search tests |
| Current token | `HelpDeskQueue.currentToken` | Serving/skipping tests |
| Served/skipped remain final | Status transitions in `QueueToken` | Illegal-transition tests |
| Waiting statistics | `HelpDeskQueue.getWaitingCount()` | Empty/count tests |
| Menu and invalid input | `Main` and `readInt()` | Console smoke test |
| Dependency-free tests | `src/TokenTrackTest.java` | 39 PASS, 0 FAIL |
| Instructions | `README.md` | Compile/run commands |
| Presentation guide | `docs/PRESENTATION_GUIDE.md` | Presentation review |
