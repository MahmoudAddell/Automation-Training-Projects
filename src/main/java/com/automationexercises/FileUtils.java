package com.automationexercises;

import com.automationexercises.Utils.dataReader.PropertyReader;
import com.automationexercises.Utils.logs.LogsManager;

import java.io.File;
import java.io.IOException;

import static org.apache.commons.io.FileUtils.copyFile;

public class FileUtils {

   private static final String USER_DIR = PropertyReader.getProperty("user.dir") + File.separator;

   private FileUtils() {
       // private constructor to prevent instantiation
    }

    public static void createDirectory(String path){
       try
         {
              File directory = new File(USER_DIR + path);
              if (!directory.exists()) {
                directory.mkdirs();
                  LogsManager.logInfo("Directory created: " + directory.getAbsolutePath());
              }
         } catch (Exception e) {
           LogsManager.logError("Failed to create directory: " + e.getMessage());
         }
    }

    public static void ForceDeleteDirectory(File directory){
       try
       {
           org.apache.commons.io.FileUtils.forceDeleteOnExit(directory);
           LogsManager.logInfo("Directory deleted: " + directory.getAbsolutePath());
       } catch (Exception e) {
           LogsManager.logError("Failed to delete directory: " + directory.getAbsolutePath(), e.getMessage());
       }
    }

    public static void cleanDirectory(File directory){
       try
       {
           org.apache.commons.io.FileUtils.deleteQuietly(directory);
       } catch (Exception e) {
           LogsManager.logError("Failed to clean directory: "+ directory.getAbsolutePath(), e.getMessage());
       }
    }


   public static void renameDirectory(String oldname, String newname){

        //rename the directory
         try {
               var targetfile = new File(oldname);
               String fileDirectory = targetfile.getParentFile().getAbsolutePath() ;
               File newDirectory = new File(fileDirectory + File.separator + newname);
               if (!targetfile.getPath().equals(newDirectory.getPath())) {
                   copyFile(targetfile, newDirectory);
                   org.apache.commons.io.FileUtils.deleteQuietly(targetfile);
                   LogsManager.logInfo("Directory renamed from " + oldname + " to " + newname);
                } else {
                    LogsManager.logError("Failed to rename directory:" + oldname + "old name and new name are the same" + newname);
                }
            } catch (Exception e) {
                LogsManager.logError("Failed to rename directory: " + e.getMessage());
            }


   }

    public static boolean isFileDownloaded(String fileName) {
        String downloadPath = System.getProperty("user.dir") + File.separator+ "/src/test/resources/downloads/";
        File file = new File(downloadPath+ fileName );
        return file.exists();
    }
}
