package factory;

public class FinancialReport implements Document {
    @Override
    public void validate(String country) {
        System.out.println("[" + country + "] Validating Financial Report according to " + country + " regulations...");
    }

    @Override
    public void process(String format) {
        System.out.println("-> Processing Financial Report in format: " + format);
    }
}
