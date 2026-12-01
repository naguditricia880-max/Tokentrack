public abstract class QueueToken {
    private final int tokenNumber;
    private final String personName;
    private final String serviceDescription;
    private TokenStatus status;

    public QueueToken(int tokenNumber, String personName, String serviceDescription) {
        if (tokenNumber <= 0) {
            throw new IllegalArgumentException("Token number must be a positive integer.");
        }
        if (personName == null || personName.trim().isEmpty()) {
            throw new IllegalArgumentException("Person name cannot be blank.");
        }
        if (serviceDescription == null || serviceDescription.trim().isEmpty()) {
            throw new IllegalArgumentException("Service description cannot be blank.");
        }

        this.tokenNumber = tokenNumber;
        this.personName = personName.trim();
        this.serviceDescription = serviceDescription.trim();
        this.status = TokenStatus.WAITING;
    }

    public int getTokenNumber() {
        return tokenNumber;
    }

    public String getPersonName() {
        return personName;
    }

    public final String getBaseServiceDescription() {
        return serviceDescription;
    }

    public abstract String getServiceDescription();

    public TokenStatus getStatus() {
        return status;
    }

    public abstract String getTokenCategory();

    public void callForService() {
        if (status != TokenStatus.WAITING) {
            throw new IllegalStateException("Only a waiting token can be called.");
        }
        status = TokenStatus.CALLED;
    }

    public void markServed() {
        if (status != TokenStatus.CALLED) {
            throw new IllegalStateException("Only a called token can be marked as served.");
        }
        status = TokenStatus.SERVED;
    }

    public void markSkipped() {
        if (status != TokenStatus.CALLED) {
            throw new IllegalStateException("Only a called token can be skipped.");
        }
        status = TokenStatus.SKIPPED;
    }

    @Override
    public String toString() {
        return "Token #" + tokenNumber
                + " | " + personName
                + " | " + serviceDescription
                + " | " + status;
    }
}
