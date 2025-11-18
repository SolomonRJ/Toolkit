package com.example.toolkit;

public class AppItem {
    public String name;
    public String desc;
    public Class<?> activityClass;

    public AppItem(String name, String desc, Class<?> activityClass) {
        this.name = name;
        this.desc = desc;
        this.activityClass = activityClass;
    }
}
