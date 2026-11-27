
package com.guru99.utilities;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtils {

    public static String captureScreenshot(
            WebDriver driver, String screenshotName) {

        try {

            // Capture screenshot
            File source = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            // Create screenshots folder if it doesn't exist
            Files.createDirectories(Paths.get("screenshots"));

            // Generate timestamp
            String timestamp = LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")
            );

            // Create file path
            String filePath = "screenshots/" +
                    screenshotName + "_" +
                    timestamp + ".png";

            // Save screenshot
            Files.copy(
                    source.toPath(),
                    Paths.get(filePath),
                    StandardCopyOption.REPLACE_EXISTING
            );

            System.out.println("Screenshot saved: " + filePath);

            return filePath;

        } catch (IOException e) {

            throw new RuntimeException(
                    "Unable to capture screenshot", e
            );
        }
    }
}
