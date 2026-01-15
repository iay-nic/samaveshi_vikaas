package rural.samaveshi_vikaas;

import android.app.Application;
import android.content.Context;
import android.content.Intent;

import rural.samaveshi_vikaas.SharedPreference.GramSwarajPreference;
import rural.samaveshi_vikaas.Util.GlobalLocationService;
import rural.samaveshi_vikaas.Util.LocaleUtils;
//Created by Ajit Ranjan on    16/05/2023_time 04:23P

public class GramSwarajAbhiyan extends Application {
    private static GramSwarajAbhiyan instance = null;
//    private static GramSwarajAbhiyan applicationInstance;

    private static GramSwarajPreference preferenceManager;

    public synchronized static GramSwarajAbhiyan getInstance() {
        return instance;
    }

    public static GramSwarajPreference getPreferenceManager() {
        return preferenceManager;
    }


    @Override
    public void onCreate() {
        super.onCreate();
        instance = this;

        preferenceManager = new GramSwarajPreference(getApplicationContext());
        startService(new Intent(instance, GlobalLocationService.class));
    }
    public void initAppLanguage(Context context) {
        LocaleUtils.initialize(context, LocaleUtils.getSelectedLanguageId());
    }



}
