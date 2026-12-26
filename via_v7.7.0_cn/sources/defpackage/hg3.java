package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.Base64;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class hg3 {
    public static String a(Context context) {
        String strG0 = sg1.j().G0();
        if (!TextUtils.isEmpty(strG0)) {
            Configuration configuration = new Configuration(context.getResources().getConfiguration());
            ro1.p(context, configuration, strG0);
            context = context.createConfigurationContext(configuration);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("panelTitle", context.getString(dc2.Ke));
        linkedHashMap.put("targetLanguage", context.getString(dc2.qe));
        linkedHashMap.put("provider", context.getString(dc2.Le));
        linkedHashMap.put("autoTranslateSite", context.getString(dc2.h0));
        linkedHashMap.put("translate", context.getString(dc2.Je));
        linkedHashMap.put("cancel", context.getString(dc2.U0));
        linkedHashMap.put("restoreOriginal", context.getString(dc2.Fb));
        linkedHashMap.put("translationStartFailed", context.getString(dc2.Ze));
        linkedHashMap.put("translationFailed", context.getString(dc2.Pe));
        linkedHashMap.put("translationPaused", context.getString(dc2.Te));
        linkedHashMap.put("openTranslationSettings", context.getString(dc2.r9));
        linkedHashMap.put("settingsDragHint", context.getString(dc2.Ye));
        linkedHashMap.put("providerTestIdle", context.getString(dc2.Ve));
        linkedHashMap.put("providerTestTesting", context.getString(dc2.Xe));
        linkedHashMap.put("providerTestSuccess", context.getString(dc2.We));
        linkedHashMap.put("providerTestError", context.getString(dc2.Ue));
        linkedHashMap.put("translationLoading", context.getString(dc2.Re));
        linkedHashMap.put("translationComplete", context.getString(dc2.Ne));
        linkedHashMap.put("displayMode", context.getString(dc2.Oe));
        linkedHashMap.put("translationOnly", context.getString(dc2.Se));
        linkedHashMap.put("bilingual", context.getString(dc2.Me));
        return Base64.encodeToString(new JSONObject(linkedHashMap).toString().getBytes(StandardCharsets.UTF_8), 2);
    }

    public static String b(Context context) {
        return new JSONObject(rf3.a.e(a(context))).toString();
    }
}
