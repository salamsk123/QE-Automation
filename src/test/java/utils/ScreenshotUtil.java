package utils;

import core.DriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class ScreenshotUtil {
    public static String capture(String name){
        TakesScreenshot ts = (TakesScreenshot) DriverManager.getDriver();
        File src = ts.getScreenshotAs(OutputType.FILE);
        String path = "target/screenshot/"+name+".png";
        try{
            Files.copy(src.toPath(), Paths.get(path));
        }catch (IOException e){
            e.printStackTrace();
        }
    return path;
    }
}
