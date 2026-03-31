package com.automationexercises.Utils.dataReader;

import com.automationexercises.Utils.logs.LogsManager;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.util.Properties;
import java.util.Collection;

public class PropertyReader {

    public static Properties loadProperties(){
       try {
              Properties properties = new Properties();
              Collection<File> PropertiesFiles ;
           PropertiesFiles = FileUtils.listFiles(new File("src/main/resources"), new String[]{"properties"}, true);
              PropertiesFiles.forEach(file -> {
                  try {
                      properties.load(FileUtils.openInputStream(file));
                  } catch (Exception e) {
                      LogsManager.logError("Failed to load properties from file:" , file.getName()  , e.getMessage());
                  }
                  properties.putAll(System.getProperties());
                  System.getProperties().putAll(properties);
              });
              return properties;
       } catch (Exception e) {
                LogsManager.logError("Failed to load properties: " , e.getMessage());
           return null;
       }
    }


    public static String getProperty(String key) {
        try {
            return System.getProperty(key);

        } catch (Exception e) {
            LogsManager.logError("Failed to get property for key: " , key , e.getMessage());
            return "";
        }
    }
}
