package com.eternal.xdsdk;

public class GameInfo {
    private String name;
    private String packageName;
    private boolean installed;
    
    public GameInfo(String name, String packageName, boolean installed) {
        this.name = name;
        this.packageName = packageName;
        this.installed = installed;
    }
    
    public String getName() {
        return name;
    }
    
    public String getPackageName() {
        return packageName;
    }
    
    public boolean isInstalled() {
        return installed;
    }
}
