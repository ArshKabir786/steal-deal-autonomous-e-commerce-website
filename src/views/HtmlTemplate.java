package views;
import java.io.*;
import java.nio.charset.StandardCharsets;

public class HtmlTemplate {
    private static String cachedPage = null;

    public static String getHomePage() {
        if (cachedPage != null) return cachedPage;
        try {
            // Try loading from src/views first (dev), then classpath
            File f = new File("src/views/page.html");
            if (!f.exists()) f = new File("views/page.html");
            if (f.exists()) {
                byte[] bytes = java.nio.file.Files.readAllBytes(f.toPath());
                cachedPage = new String(bytes, StandardCharsets.UTF_8);
            } else {
                // Try classpath
                try (InputStream is = HtmlTemplate.class.getResourceAsStream("/views/page.html")) {
                    if (is != null) {
                        cachedPage = new String(is.readAllBytes(), StandardCharsets.UTF_8);
                    }
                }
            }
            if (cachedPage == null) cachedPage = "<h1>Error: page.html not found</h1>";
        } catch (Exception e) {
            cachedPage = "<h1>Error loading page: " + e.getMessage() + "</h1>";
        }
        return cachedPage;
    }
}
