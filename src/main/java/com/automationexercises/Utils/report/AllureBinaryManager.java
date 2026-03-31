package com.automationexercises.Utils.report;


import com.automationexercises.Utils.OsUtils;
import com.automationexercises.Utils.TerminalUtils;
import com.automationexercises.Utils.logs.LogsManager;
import org.jsoup.Jsoup;

import java.io.BufferedInputStream;
import java.io.OutputStream;
import java.net.URI;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;




public class AllureBinaryManager {

    private static class LazyHolder {
        static final String VERSION = resolveVersion();
        private static String resolveVersion() {
            try {
                String url = Jsoup.connect("https://github.com/allure-framework/allure2/releases/latest")
                        .followRedirects(true).execute().url().toString();
                return url.split("/tag/")[1];
            } catch (Exception e) {
                throw new RuntimeException("Failed to fetch latest Allure version", e);
            }
        }
    }

    public static void downloadAndExtract() {
        try {
            String version = LazyHolder.VERSION;
            Path extractionDir = Paths.get(AllureConstants.EXTRACTION_DIR.toString(), "allure-" + version);
            if (Files.exists(extractionDir)) {
                LogsManager.logInfo("Allure binary already exists. Skipping download.");
                return;
            }
            if (!OsUtils.getOperatingSystem().equals(OsUtils.OS.WINDOWS)) {
                TerminalUtils.runCommand("chmod", "u+x"  , AllureConstants.USER_DIR.toString());
            }
            Path zipPath = downloadZip(version);
            extractZip(zipPath);

            LogsManager.logInfo("Allure binary downloaded and extracted successfully.");

            if (!OsUtils.getOperatingSystem().equals(OsUtils.OS.WINDOWS)) {
                TerminalUtils.runCommand("chmod", "u+x", getExecutable().toString());
            }
        } catch (Exception e) {
            LogsManager.logError("Error in AllureBinaryManager: " + e.getMessage());
        }
    }
    public static Path getExecutable() {
        String version = LazyHolder.VERSION;
        Path extractionDir = Paths.get(AllureConstants.EXTRACTION_DIR.toString(), "allure-" + version , "bin" , "allure");
        return OsUtils.getOperatingSystem()==OsUtils.OS.WINDOWS
                ? extractionDir.resolveSibling(extractionDir.getFileName()+ ".bat")
                : extractionDir;

    }


    private static Path downloadZip(String version) {
try {
    String downloadUrl = AllureConstants.ALLURE_ZIP_BASE_URL + version + "/allure-commandline-" + version + ".zip";
    Path zipPath = Paths.get(AllureConstants.EXTRACTION_DIR.toString(), "allure-" + version + ".zip");
    if (!Files.exists(zipPath)) {
        Files.createDirectories(AllureConstants.EXTRACTION_DIR);
        try
            (BufferedInputStream in = new BufferedInputStream(new URI(downloadUrl).toURL().openStream());
            OutputStream out = Files.newOutputStream(zipPath)) {
                in.transferTo(out);
            }
    catch (Exception e) {
            LogsManager.logError("Failed to download Allure binary: " + e.getMessage());
        }
    }
    return zipPath;

} catch (Exception e) {
    LogsManager.logError("Error preparing Allure binary: " + e.getMessage());
}
        return Paths.get("");
}
    private static void extractZip(Path zipPath) {
        try
                (ZipInputStream zis = new ZipInputStream(Files.newInputStream(zipPath))){
            ZipEntry entry;
            while ((entry = zis.getNextEntry()) != null) {
                Path entryPath = Paths.get(AllureConstants.EXTRACTION_DIR.toString(), entry.getName());
                if (entry.isDirectory()) {
                    Files.createDirectories(entryPath);
                } else {
                    Files.createDirectories(entryPath.getParent());
                    Files.copy(zis, entryPath);
                }
            }
        } catch (Exception e) {
            LogsManager.logError("Failed to extract Allure ZipFile: " + e.getMessage());
        }
}

    }

