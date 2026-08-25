package utils;

import core.DriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ScreenshotUtil {
    public static String capture(String name){
        TakesScreenshot ts = (TakesScreenshot) DriverManager.getDriver();
        File src = ts.getScreenshotAs(OutputType.FILE);
        String safeName = name.replaceAll("[^a-zA-Z0-9-_\\.]+","_");
        Path dir = Paths.get("target", "screenshot");
        try{
            Files.createDirectories(dir);
            String fileName = safeName + "_" + System.currentTimeMillis() + ".png";
            Path dest = dir.resolve(fileName);
            Files.copy(src.toPath(), dest);
            return dest.toString();
        }catch (IOException e){
            e.printStackTrace();
            return src.getAbsolutePath();
        }
    }
}
