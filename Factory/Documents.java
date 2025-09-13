package factory;

public interface Document {
    void validate(String country);
    void process(String format);
}
