package utility;

import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {

    @Test
    public String getPropertyData(String key) throws IOException {
        FileInputStream fis = new FileInputStream("./src/main/resources/loginCred.txt");
        Properties prop = new Properties();
        prop.load(fis);
        return prop.getProperty(key);
    }
}
