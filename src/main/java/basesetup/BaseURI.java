package basesetup;

import io.restassured.RestAssured;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class BaseURI {

    public static void setup()
    {
        Properties properties=new Properties();

        try {
            FileInputStream file=new FileInputStream("src/main/resources/Config.properties");
            properties.load(file);
            RestAssured.baseURI= properties.getProperty("BaseURI");
            file.close();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    }

