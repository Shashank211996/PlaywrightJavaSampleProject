package common;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Playwright;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public abstract class ConfigUtil {

    private Playwright playwright;
    protected static Properties config = new Properties();
    public Browser browser;



    static {
        try (FileInputStream input = new FileInputStream("./src/main/resources/Configuration/config.properties")) {
            config.load(input);
        } catch (IOException e) {
            System.err.println("Error loading config file: " + e.getMessage());
        }
    }

    public abstract void getBrowser();

    // Method to get a property value by key
//    public static String getProperty(String key) {
//        return config.getProperty(key);
//    }
//
//    // Optional: method to get with a default value
//    public static String getProperty(String key, String defaultValue) {
//        return config.getProperty(key, defaultValue);
//    }
//
//    // Optional: convert to boolean or int
//    public static boolean getBoolean(String key) {
//        return Boolean.parseBoolean(config.getProperty(key));
//    }
//
//    public static int getInt(String key) {
//        return Integer.parseInt(config.getProperty(key));
//    }





}


