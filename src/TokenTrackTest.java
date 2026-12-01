public class TokenTrackTest {
    private static int passed;
    private static int failed;

    public static void main(String[] args) {
        testTokenGeneration();
        testRegisterMultipleAndFifo();
        testQueuePosition();
        testCallServeAndSkip();
        testSearch();
        testEmptyQueueAndInvalidInput();
        testDuplicatePrevention();
        testIllegalTransitions();
        testPolymorphism();

        System.out.println("\nTest summary: " + passed + " PASS, "
                + failed + " FAIL");
    }

    private static void testTokenGeneration() {
        HelpDeskQueue queue = new HelpDeskQueue();
        QueueToken token = queue.assignToken("Alice", "ID card", "General");
        check(token.getTokenNumber() == 1, "Token generation starts at 1");
        check(token.getStatus() == TokenStatus.WAITING,
                "New token starts in WAITING status");
    }

    private static void testRegisterMultipleAndFifo() {
        HelpDeskQueue queue = new HelpDeskQueue();
        QueueToken first = queue.assignToken("Alice", "Enquiry", "General");
        QueueToken second = queue.assignToken("Bob", "Laptop issue", "Technical");
        QueueToken third = queue.assignToken("Carol", "Course advice", "Academic");

        check(first.getTokenNumber() == 1, "First registered token is #1");
        check(second.getTokenNumber() == 2, "Second registered token is #2");
        check(third.getTokenNumber() == 3, "Third registered token is #3");
        check(queue.callNextToken() == first, "FIFO calls first registered token");
        queue.markCurrentTokenServed();
        check(queue.callNextToken() == second, "FIFO continues with second token");
        queue.markCurrentTokenServed();
        check(queue.callNextToken() == third, "FIFO continues with third token");
    }

    private static void testQueuePosition() {
        HelpDeskQueue queue = new HelpDeskQueue();
        QueueToken first = queue.assignToken("Alice", "Enquiry", "General");
        queue.assignToken("Bob", "Wi-Fi", "Technical");

        check(queue.getPosition(first.getTokenNumber()) == 1,
                "First waiting token has position 1");
        check(queue.getPosition(2) == 2,
                "Second waiting token has position 2");

        queue.callNextToken();
        queue.markCurrentTokenServed();
        check(queue.getPosition(1) == -1,
                "Served token does not report a waiting position");
    }

    private static void testCallServeAndSkip() {
        HelpDeskQueue queue = new HelpDeskQueue();
        QueueToken served = queue.assignToken("Alice", "Enquiry", "General");
        QueueToken skipped = queue.assignToken("Bob", "Hardware", "Technical");

        check(queue.callNextToken() == served,
                "Call next returns the waiting head");
        queue.markCurrentTokenServed();
        check(served.getStatus() == TokenStatus.SERVED,
                "Called token becomes SERVED");
        check(queue.getCurrentToken() == null,
                "No token remains active after serving");

        check(queue.callNextToken() == skipped,
                "Second waiting token can be called");
        queue.skipCurrentToken();
        check(skipped.getStatus() == TokenStatus.SKIPPED,
                "Called token becomes SKIPPED");
        check(queue.getWaitingCount() == 0,
                "Skipped token leaves waiting queue");
    }

    private static void testSearch() {
        HelpDeskQueue queue = new HelpDeskQueue();
        queue.assignToken("Alice", "Advice", "Academic");
        QueueToken found = queue.findToken(1);
        check(found != null && found.getPersonName().equals("Alice"),
                "Search finds the token by number");
        check(queue.findToken(99) == null,
                "Unknown token number returns null");
    }

    private static void testEmptyQueueAndInvalidInput() {
        HelpDeskQueue queue = new HelpDeskQueue();
        check(queue.getWaitingCount() == 0,
                "New queue has zero waiting people");
        check(queue.getCurrentToken() == null,
                "New queue has no current token");

        checkThrows(IllegalStateException.class,
                () -> queue.callNextToken(),
                "Calling from an empty queue throws an exception");
        checkThrows(IllegalArgumentException.class,
                () -> queue.assignToken("  ", "Service", "General"),
                "Blank name is rejected");
        checkThrows(IllegalArgumentException.class,
                () -> queue.assignToken("Alice", " ", "General"),
                "Blank service is rejected");
        checkThrows(IllegalArgumentException.class,
                () -> queue.assignToken("Alice", "Service", "Unknown"),
                "Unknown category is rejected");
        checkThrows(IllegalArgumentException.class,
                () -> queue.findToken(0),
                "Invalid token number is rejected");
    }

    private static void testDuplicatePrevention() {
        HelpDeskQueue queue = new HelpDeskQueue();
        QueueToken first = queue.assignToken("Alice", "One", "General");
        QueueToken second = queue.assignToken("Alice", "Two", "General");

        check(first.getTokenNumber() != second.getTokenNumber(),
                "Active registrations receive different token numbers");

        int matches = 0;
        if (queue.findToken(first.getTokenNumber()) == first) {
            matches++;
        }
        if (queue.findToken(second.getTokenNumber()) == second) {
            matches++;
        }
        check(matches == 2,
                "No duplicate token numbers exist in the queue");
    }

    private static void testIllegalTransitions() {
        HelpDeskQueue queue = new HelpDeskQueue();
        QueueToken waiting = queue.assignToken("Alice", "Enquiry", "General");

        checkThrows(IllegalStateException.class,
                waiting::markServed,
                "Waiting token cannot be served");
        checkThrows(IllegalStateException.class,
                waiting::markSkipped,
                "Waiting token cannot be skipped");

        QueueToken called = queue.callNextToken();
        check(called == waiting,
                "Waiting token becomes the called token");
        called.markServed();
        checkThrows(IllegalStateException.class,
                called::markSkipped,
                "Served token cannot change to SKIPPED");
        checkThrows(IllegalStateException.class,
                queue::skipCurrentToken,
                "No token can be skipped after current token is cleared");
    }

    private static void testPolymorphism() {
        HelpDeskQueue queue = new HelpDeskQueue();
        queue.assignToken("Alice", "Enquiry", "General");
        queue.assignToken("Bob", "Network issue", "Technical");
        queue.assignToken("Carol", "Course advice", "Academic");

        QueueToken[] tokens = {
            queue.findToken(1),
            queue.findToken(2),
            queue.findToken(3)
        };

        check(tokens[0] instanceof GeneralToken,
                "General category creates a GeneralToken");
        check(tokens[1] instanceof TechnicalToken,
                "Technical category creates a TechnicalToken");
        check(tokens[2] instanceof AcademicToken,
                "Academic category creates an AcademicToken");

        String[] descriptions = new String[tokens.length];
        for (int i = 0; i < tokens.length; i++) {
            descriptions[i] = tokens[i].getServiceDescription();
        }

        check(descriptions[0].equals("General: Enquiry"),
                "General type uses its polymorphic override");
        check(descriptions[1].equals("Technical: Network issue"),
                "Technical type uses its polymorphic override");
        check(descriptions[2].equals("Academic: Course advice"),
                "Academic type uses its polymorphic override");
    }

    private static void check(boolean condition, String description) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + description);
        } else {
            failed++;
            System.out.println("FAIL: " + description);
        }
    }

    private static void checkThrows(
            Class<? extends RuntimeException> exceptionType,
            Runnable operation,
            String description
    ) {
        try {
            operation.run();
            check(false, description);
        } catch (RuntimeException exception) {
            check(exceptionType.isInstance(exception), description);
        }
    }
}
