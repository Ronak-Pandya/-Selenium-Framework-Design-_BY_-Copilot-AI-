package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class ScreenshotUtils {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

    private ScreenshotUtils() {
    }

    public static String capture(WebDriver driver, String testName) {
        if (driver == null) {
            return null;
        }

        Path outputDir = Paths.get("test-output", "screenshots");
        try {
            Files.createDirectories(outputDir);
            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String fileName = sanitize(testName) + "_" + LocalDateTime.now().format(FORMATTER) + ".png";
            Path outputPath = outputDir.resolve(fileName);
            Files.copy(screenshot.toPath(), outputPath, StandardCopyOption.REPLACE_EXISTING);
            return outputPath.toString();
        } catch (IOException ex) {
            return null;
        }
    }

    private static String sanitize(String value) {
        return value == null ? "test" : value.replaceAll("[^a-zA-Z0-9_-]", "_");
    }
}

