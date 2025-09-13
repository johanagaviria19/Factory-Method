package factory;

public class Contract implements Document {
    @Override
    public void validate(String country) {
        System.out.println("[" + country + "] Validating Contract according to " + country + " regulations...");
    }

    @Override
    public void process(String format) {
        System.out.println("-> Processing Contract in format: " + format);
    }
}
