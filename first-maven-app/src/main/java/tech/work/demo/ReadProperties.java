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
                properties.forEach((k, v) -> System.out.println(k + "=" + v));

            } else {
                System.out.println("File config.properties is not found");
            }
        }
    }

}
