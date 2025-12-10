package utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class PropertiesReader {

    public static String getProperty(String fileName, String key){
        Properties properties = new Properties();
        String resourcePath = "/properties/" + fileName;
        try (InputStream is = PropertiesReader.class.getResourceAsStream(resourcePath)) {
            if (is != null) {
                properties.load(is);
                return properties.getProperty(key);
            }
        } catch (IOException e) {
            System.out.println("Failed to load properties from classpath: " + resourcePath);
            e.printStackTrace();
        }

        String fsPath = "src" + File.separator + "test" + File.separator
                + "resources" + File.separator + "properties" + File.separator + fileName;
        try (FileInputStream fis = new FileInputStream(fsPath)) {
            properties.load(fis);
            return properties.getProperty(key);
        } catch (IOException e) {
            System.out.println("Failed to load properties from file: " + fsPath);
            e.printStackTrace();
            return null;
        }
    }
}
