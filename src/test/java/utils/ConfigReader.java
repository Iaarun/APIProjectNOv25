package utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {
  static Properties properties ;
    static {
        try{
            FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
            properties = new Properties();
            properties.load(fis);

        }catch (Exception e){
            e.printStackTrace();
        }
    }

  public static String get(String key){
        return properties.getProperty(key);

  }

    public static void main(String[] args) {
        System.out.println(ConfigReader.get("baseUrl"));
    }
}
