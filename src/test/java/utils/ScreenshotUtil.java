package utils;

import io.qameta.allure.Allure;
import org.openqa.selenium.NoSuchSessionException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class ScreenshotUtil {

    private static final String DIR = "screenshots/";
    private static final DateTimeFormatter FMT =
            DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS");

    private ScreenshotUtil() {}

    public static String capture(WebDriver driver, String stepName) {
        byte[] bytes;
        try {
            bytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        } catch (NoSuchSessionException e) {
            return "";
        }

        try {
            Files.createDirectories(Paths.get(DIR));
            String filename = stepName.replaceAll("[^a-zA-Z0-9]", "_")
                    + "_" + LocalDateTime.now().format(FMT) + ".png";
            Path dest = Paths.get(DIR + filename);
            Files.write(dest, bytes);

            // Attach directly to the Allure report
            Allure.addAttachment("Failure Screenshot", "image/png",
                    new ByteArrayInputStream(bytes), "png");

            return dest.toAbsolutePath().toString();
        } catch (IOException e) {
            return "";
        }
    }
}
