package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.LocaleList;
import android.text.TextUtils;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ro1 {

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class a {
        public static LocaleList a(String str, LocaleList localeList) {
            return LocaleList.forLanguageTags(String.format("%1$s,%2$s", str, localeList.toLanguageTags().replaceFirst(String.format("(^|,)%1$s$|%1$s,", str), "")));
        }

        public static void b(Context context, Configuration configuration, String str) {
            configuration.setLocales(a(str, context.getResources().getConfiguration().getLocales()));
        }

        public static void c(Configuration configuration) {
            LocaleList.setDefault(configuration.getLocales());
        }
    }

    public static Locale a(String str) {
        return (str == null || str.isEmpty()) ? Locale.ROOT : j(Locale.forLanguageTag(str));
    }

    public static String b(Context context) {
        return m(n(c(context)));
    }

    public static Locale c(Context context) {
        return Build.VERSION.SDK_INT >= 24 ? context.getResources().getConfiguration().getLocales().get(0) : context.getResources().getConfiguration().locale;
    }

    public static String d() {
        return e(System.currentTimeMillis());
    }

    public static String e(long j) {
        String str;
        Locale locale = Locale.getDefault();
        String country = locale.getCountry();
        if ("US".equals(country)) {
            str = "MMddyyyy";
        } else {
            str = "UK".equals(country) ? "ddMMyyyy" : "yyyyMMdd";
        }
        return new SimpleDateFormat(str, locale).format(new Date(j));
    }

    public static String f() {
        return Build.VERSION.SDK_INT >= 24 ? o(LocaleList.getAdjustedDefault()) : g();
    }

    public static String g() {
        return Build.VERSION.SDK_INT >= 24 ? n(LocaleList.getAdjustedDefault().get(0)) : n(Locale.getDefault());
    }

    public static String h(String str) {
        if (str == null || str.isEmpty()) {
            return "";
        }
        if (str.equals("fil")) {
            return "tl";
        }
        return !str.equals("und") ? str : "";
    }

    public static String i(String str) {
        if (str == null || str.isEmpty()) {
            return "";
        }
        switch (str) {
            case "in":
                return "id";
            case "iw":
                return "he";
            case "ji":
                return "yi";
            case "jw":
                return "jv";
            case "tl":
                return "fil";
            default:
                return str;
        }
    }

    public static Locale j(Locale locale) {
        String language = locale.getLanguage();
        String strH = h(language);
        return strH.equals(language) ? locale : new Locale.Builder().setLocale(locale).setLanguage(strH).build();
    }

    public static Locale k(Locale locale) {
        String language = locale.getLanguage();
        String strI = i(language);
        return strI.equals(language) ? locale : new Locale.Builder().setLocale(locale).setLanguage(strI).build();
    }

    public static void l(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 24) {
            a.c(configuration);
        } else {
            Locale.setDefault(configuration.locale);
        }
    }

    public static String m(String str) {
        if (str == null || str.isEmpty()) {
            return "";
        }
        int iIndexOf = str.indexOf(45);
        return iIndexOf < 0 ? str : str.substring(0, iIndexOf);
    }

    public static String n(Locale locale) {
        if (locale == null) {
            return "";
        }
        String strI = i(locale.getLanguage());
        String country = locale.getCountry();
        if (strI.equals("no") && country.equals("NO") && locale.getVariant().equals("NY")) {
            return "nn-NO";
        }
        if (country.isEmpty()) {
            return strI;
        }
        return strI + "-" + country;
    }

    public static String o(LocaleList localeList) {
        if (localeList == null || localeList.isEmpty()) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < localeList.size(); i++) {
            arrayList.add(n(k(localeList.get(i))));
        }
        return TextUtils.join(",", arrayList);
    }

    public static void p(Context context, Configuration configuration, String str) {
        if (Build.VERSION.SDK_INT >= 24) {
            a.b(context, configuration, str);
        } else {
            configuration.setLocale(a(str));
        }
    }
}
