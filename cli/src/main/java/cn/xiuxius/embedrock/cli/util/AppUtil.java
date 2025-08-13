package cn.xiuxius.embedrock.cli.util;


import cn.xiuxius.embedrock.cli.EmbedrockApplication;
import org.jetbrains.annotations.Nullable;

import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class AppUtil {

    /**
     * Get current jar app home.
     * @return jar app home Path
     */
    @Nullable
    public static Path getJarFileHome() {
        try {
            URI uri = EmbedrockApplication.class.getProtectionDomain().getCodeSource().getLocation().toURI();
            if ("jar".equals(uri.getScheme())) {
                String s = uri.getSchemeSpecificPart();
                if (s.startsWith("file:")) {
                    uri = new URI(s.substring(0, s.indexOf("!")));
                }
            }
            Path jarPath = Paths.get(uri).toAbsolutePath();
            Path dirPath = jarPath.getParent();
            if (dirPath != null && Files.exists(dirPath)) {
                return dirPath;
            } else {
                return null;
            }
        } catch (Exception e) {
            return null;
        }
    }
}
