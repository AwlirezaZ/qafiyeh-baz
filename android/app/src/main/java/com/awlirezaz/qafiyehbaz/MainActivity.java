package com.awlirezaz.qafiyehbaz;

import android.os.Bundle;

import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        // our own small plugin: puts recorded videos into the gallery (see GallerySaverPlugin)
        registerPlugin(GallerySaverPlugin.class);
        // keep-awake during games + "rate us on Bazaar" (see AppToolsPlugin)
        registerPlugin(AppToolsPlugin.class);
        super.onCreate(savedInstanceState);
    }
}
