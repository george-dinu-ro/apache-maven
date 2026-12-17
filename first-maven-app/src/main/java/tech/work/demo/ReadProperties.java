package tech.work.demo;

import java.io.IOException;
import java.util.Properties;

public class ReadProperties {
    static void main() throws IOException {
        readConfigProperties();
        readDbProperties();
    }

    private static void readConfigProperties() throws IOException {
        System.out.println("\nConfig properties");
        readProperties("config.properties");
    }

    private static void readDbProperties() throws IOException {
        System.out.println("\nDatabase properties");
        readProperties("db.properties");
    }

    private static void readProperties(String fileName) throws IOException {
        var inputStream = ReadProperties.class.getClassLoader().getResourceAsStream(fileName);
        var properties = new Properties();

        try (inputStream) {
            if (inputStream != null) {
                properties.load(inputStream);
                System.out.println(properties);

            } else {
                System.out.println("File config.properties is not found");
            }
        }
    }
}
