package com.automationexercises.Utils;


import java.text.SimpleDateFormat;

public class TimeManager {

    public static String getTimeStamp() {
        return new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new java.util.Date());
    }

//unique timestamp for Each Data
    public static String getSimpleTimeStamp() {
        return Long.toString(System.currentTimeMillis());
    }

}
