package factory;

public class Certificate implements Document {
    @Override
    public void validate(String country) {
        System.out.println("[" + country + "] Validating Certificate according to " + country + " regulations...");
    }

    @Override
    public void process(String format) {
        System.out.println("-> Processing Certificate in format: " + format);
    }
}
