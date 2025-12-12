package utils;

import com.microsoft.playwright.Page;

import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil {

    public static String takeScreenshot(Page page, String testName){
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String relativePath = "screenshots/" + testName + "_" + timestamp + ".jpg";
        String fullPath = "test-output/" + relativePath;
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(fullPath)).setFullPage(false));
        return relativePath;
    }

}
