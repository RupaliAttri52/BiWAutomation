package com.biworldwide.nopcommerce.utils;


import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private static Properties prop;

    public static Properties getProperties() {
        if (prop == null) {
            prop = new Properties();
            String env=System.getProperty("environment");
            System.out.println(env);
            try {
                FileInputStream fis = new FileInputStream(
                        System.getProperty("user.dir") + "/src/test/resources/config_"+env+".properties");

                prop.load(fis);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return prop;
    }

    public static String get(String key) {
        return getProperties().getProperty(key);
    }
}

