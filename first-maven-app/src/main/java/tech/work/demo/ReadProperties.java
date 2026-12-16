package tech.work.demo;

import java.io.IOException;
import java.util.Properties;

public class ReadProperties {
    static void main() throws IOException {
        readProperties();
    }

    private static void readProperties() throws IOException {
        var inputStream = ReadProperties.class.getClassLoader().getResourceAsStream("config.properties");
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
