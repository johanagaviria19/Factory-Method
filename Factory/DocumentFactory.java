package factory;

public class DocumentFactory {
    public static Document createDocument(String type) {
        switch (type.toLowerCase()) {
            case "invoice": return new Invoice();
            case "contract": return new Contract();
            case "financial report": return new FinancialReport();
            case "certificate": return new Certificate();
            case "tax declaration": return new TaxDeclaration();
            default: throw new IllegalArgumentException("❌ Unknown document type: " + type);
        }
    }
}
