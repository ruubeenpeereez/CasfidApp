package es.ruben.casfidapp;

import android.app.Application;

import dagger.hilt.android.HiltAndroidApp;

@HiltAndroidApp
public class CasfidApp extends Application {
    private static  CasfidApp instance;

    @Override
    public void onCreate() {
        super.onCreate();
        instance = this;
    }
}
