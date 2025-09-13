import java.util.*;
import factory.*;

public class Main {
    public static void main(String[] args) {
        // Lista de documentos [tipo, formato, país]
        List<String[]> documents = Arrays.asList(
            new String[]{"Invoice", "pdf", "Colombia"},
            new String[]{"Contract", "docx", "Mexico"},
            new String[]{"Financial Report", "xlsx", "Argentina"},
            new String[]{"Certificate", "csv", "Chile"},
            new String[]{"Tax Declaration", "txt", "Colombia"},
            new String[]{"Invoice", "md", "Mexico"}
        );

        // Formatos soportados según la guía
        Set<String> supportedFormats = new HashSet<>(Arrays.asList(
            "pdf", "doc", "docx", "md", "csv", "txt", "xlsx"
        ));

        System.out.println("=== Document Processing System ===");

        for (String[] docData : documents) {
            String type = docData[0];
            String format = docData[1];
            String country = docData[2];

            try {
                if (supportedFormats.contains(format.toLowerCase())) {
                    Document document = DocumentFactory.createDocument(type);
                    document.validate(country);
                    document.process(format);
                    System.out.println("✔ Document processed successfully!\n");
                } else {
                    System.out.println("❌ ERROR: Format '" + format + "' is not supported for document: " + type + "\n");
                }
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage() + "\n");
            }
        }
    }
}
