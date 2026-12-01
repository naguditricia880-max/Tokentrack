import java.util.ArrayList;
import java.util.LinkedList;

public class HelpDeskQueue {
    private final ArrayList<QueueToken> tokens = new ArrayList<>();
    private final LinkedList<QueueToken> waitingQueue = new LinkedList<>();
    private QueueToken currentToken;
    private int nextTokenNumber = 1;

    public QueueToken assignToken(String personName, String serviceDescription, String category) {
        if (personName == null || personName.trim().isEmpty()) {
            throw new IllegalArgumentException("Person name cannot be blank.");
        }
        if (serviceDescription == null || serviceDescription.trim().isEmpty()) {
            throw new IllegalArgumentException("Service description cannot be blank.");
        }
        if (category == null) {
            throw new IllegalArgumentException("Category cannot be blank.");
        }

        QueueToken token;
        String normalizedCategory = category.trim();
        if (normalizedCategory.equalsIgnoreCase("General")) {
            token = new GeneralToken(nextTokenNumber, personName, serviceDescription);
        } else if (normalizedCategory.equalsIgnoreCase("Technical")) {
            token = new TechnicalToken(nextTokenNumber, personName, serviceDescription);
        } else if (normalizedCategory.equalsIgnoreCase("Academic")) {
            token = new AcademicToken(nextTokenNumber, personName, serviceDescription);
        } else {
            throw new IllegalArgumentException(
                    "Invalid category. Use General, Technical, or Academic."
            );
        }
        nextTokenNumber++;
        tokens.add(token);
        waitingQueue.addLast(token);
        return token;
    }

    public QueueToken callNextToken() {
        if (currentToken != null) {
            throw new IllegalStateException("Another token is already being served.");
        }
        if (waitingQueue.isEmpty()) {
            throw new IllegalStateException("The waiting queue is empty.");
        }

        QueueToken token = waitingQueue.removeFirst();
        token.callForService();
        currentToken = token;
        return token;
    }

    public void markCurrentTokenServed() {
        if (currentToken == null) {
            throw new IllegalStateException("No token has been called.");
        }

        currentToken.markServed();
        currentToken = null;
    }

    public void skipCurrentToken() {
        if (currentToken == null) {
            throw new IllegalStateException("No token has been called.");
        }

        currentToken.markSkipped();
        currentToken = null;
    }

    public QueueToken findToken(int tokenNumber) {
        if (tokenNumber <= 0) {
            throw new IllegalArgumentException("Token number must be a positive integer.");
        }

        for (QueueToken token : tokens) {
            if (token.getTokenNumber() == tokenNumber) {
                return token;
            }
        }
        return null;
    }

    public int getPosition(int tokenNumber) {
        if (tokenNumber <= 0) {
            throw new IllegalArgumentException("Token number must be a positive integer.");
        }

        QueueToken token = findToken(tokenNumber);
        if (token == null) {
            throw new IllegalArgumentException("Token not found.");
        }
        if (token.getStatus() != TokenStatus.WAITING) {
            return -1;
        }

        int position = 1;
        for (QueueToken waitingToken : waitingQueue) {
            if (waitingToken.getTokenNumber() == tokenNumber) {
                return position;
            }
            position++;
        }
        return -1;
    }

    public int getWaitingCount() {
        return waitingQueue.size();
    }

    public ArrayList<QueueToken> getWaitingQueue() {
        return new ArrayList<>(waitingQueue);
    }

    public QueueToken getCurrentToken() {
        return currentToken;
    }
}
