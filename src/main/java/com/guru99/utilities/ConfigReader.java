
package com.guru99.utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    // Properties object
    private static Properties prop;

    // Static block to load configuration file
    static {

        try {

            FileInputStream fis =
                new FileInputStream("src/main/resources/config.properties");

            prop = new Properties();

            prop.load(fis);

            fis.close();

        } catch (IOException e) {

            throw new RuntimeException(
                "Unable to load config.properties", e
            );
        }
    }

    // Method to retrieve configuration values
    public static String getProperty(String key) {

        return prop.getProperty(key);
    }
}
