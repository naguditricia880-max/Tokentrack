public class AcademicToken extends QueueToken {
    public AcademicToken(int tokenNumber, String personName, String serviceDescription) {
        super(tokenNumber, personName, serviceDescription);
    }

    @Override
    public String getTokenCategory() {
        return "Academic";
    }

    @Override
    public String getServiceDescription() {
        return "Academic: " + getBaseServiceDescription();
    }
}
