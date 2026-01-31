package com.eternal.xdsdk;

import android.app.Application;
import android.content.Context;
import android.util.Log;

public class GameBlasterApplication extends Application {
    private static final String TAG = "GameBlasterApp";
    private static Context appContext;

    @Override
    public void onCreate() {
        super.onCreate();
        appContext = getApplicationContext();
        Log.d(TAG, "GameBlaster Application started");
        initializeApp();
    }

    private void initializeApp() {
        Log.d(TAG, "Initializing GameBlaster components");
    }

    public static Context getAppContext() {
        return appContext;
    }
}
