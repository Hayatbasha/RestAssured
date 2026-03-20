package org.example.utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

public class ConfigReader {

    public static  String readProperty(String key) {
        Properties prop = new Properties();
        try{
            FileInputStream stream = new FileInputStream("src/test/resources/config.properties");

           prop.load(stream);
            return prop.getProperty(key);
        }
        catch (Exception e){
            e.printStackTrace();
        }
return null;
    }



}
