package com.bparvej.muslimummah.utils;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;

import com.bparvej.muslimummah.config.AppConfig;

import java.util.Locale;

public class LocaleHelper {

    public static Context setLocale(Context context, String language) {
        AppConfig.getInstance(context).setSelectedLanguage(language);
        return updateResources(context, language);
    }

    public static Context onAttach(Context context) {
        String lang = AppConfig.getInstance(context).getSelectedLanguage();
        return updateResources(context, lang);
    }

    private static Context updateResources(Context context, String language) {
        Locale locale = new Locale(language);
        Locale.setDefault(locale);

        Resources res = context.getResources();
        Configuration config = new Configuration(res.getConfiguration());

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            config.setLocale(locale);
            context = context.createConfigurationContext(config);
        } else {
            config.locale = locale;
            res.updateConfiguration(config, res.getDisplayMetrics());
        }
        return context;
    }
}
