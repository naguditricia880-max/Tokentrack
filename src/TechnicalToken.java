public class TechnicalToken extends QueueToken {
    public TechnicalToken(int tokenNumber, String personName, String serviceDescription) {
        super(tokenNumber, personName, serviceDescription);
    }

    @Override
    public String getTokenCategory() {
        return "Technical";
    }

    @Override
    public String getServiceDescription() {
        return "Technical: " + getBaseServiceDescription();
    }
}
