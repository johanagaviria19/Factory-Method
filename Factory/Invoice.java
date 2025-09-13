package factory;

public class Invoice implements Document {
    @Override
    public void validate(String country) {
        System.out.println("[" + country + "] Validating Invoice according to " + country + " regulations...");
    }

    @Override
    public void process(String format) {
        System.out.println("-> Processing Invoice in format: " + format);
    }
}
