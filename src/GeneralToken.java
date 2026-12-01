public class GeneralToken extends QueueToken {
    public GeneralToken(int tokenNumber, String personName, String serviceDescription) {
        super(tokenNumber, personName, serviceDescription);
    }

    @Override
    public String getTokenCategory() {
        return "General";
    }

    @Override
    public String getServiceDescription() {
        return "General: " + getBaseServiceDescription();
    }
}
