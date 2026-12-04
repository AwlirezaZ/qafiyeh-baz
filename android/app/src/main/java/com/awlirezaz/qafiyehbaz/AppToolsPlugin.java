package com.awlirezaz.qafiyehbaz;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.view.WindowManager;

import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

/**
 * Small app helpers for the web code (js/native.js):
 *   AppTools.keepAwake({ on: true|false })  keep the screen on while a game runs
 *   AppTools.rateOnBazaar()                 open this app's rating page in Cafe Bazaar
 *                                           (falls back to the Bazaar website if the store app isn't installed)
 */
@CapacitorPlugin(name = "AppTools")
public class AppToolsPlugin extends Plugin {

    @PluginMethod
    public void keepAwake(final PluginCall call) {
        final boolean on = Boolean.TRUE.equals(call.getBoolean("on", true));
        getActivity().runOnUiThread(new Runnable() {
            @Override
            public void run() {
                if (on) getActivity().getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
                else getActivity().getWindow().clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
                call.resolve();
            }
        });
    }

    @PluginMethod
    public void rateOnBazaar(PluginCall call) {
        String pkg = getContext().getPackageName();
        Intent rate = new Intent(Intent.ACTION_EDIT);
        rate.setData(Uri.parse("bazaar://details?id=" + pkg));
        rate.setPackage("com.farsitel.bazaar");
        rate.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        try {
            getContext().startActivity(rate);
        } catch (ActivityNotFoundException e) {
            Intent web = new Intent(Intent.ACTION_VIEW, Uri.parse("https://cafebazaar.ir/app/" + pkg));
            web.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            try { getContext().startActivity(web); }
            catch (ActivityNotFoundException e2) { call.reject("No app can open Bazaar"); return; }
        }
        call.resolve();
    }
}
