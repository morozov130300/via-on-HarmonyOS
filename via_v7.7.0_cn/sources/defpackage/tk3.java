package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebSettings;
import com.tuyafeng.wormhole.UserAgentPreset;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class tk3 {

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[UserAgentPreset.values().length];
            a = iArr;
            try {
                iArr[UserAgentPreset.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[UserAgentPreset.ANDROID_PHONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[UserAgentPreset.ANDROID_TABLET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[UserAgentPreset.WINDOWS_CHROME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[UserAgentPreset.WINDOWS_IE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[UserAgentPreset.OSX_CHROME.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[UserAgentPreset.IPHONE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[UserAgentPreset.IPAD.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[UserAgentPreset.SYMBIAN.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public static String a(Context context) {
        try {
            return WebSettings.getDefaultUserAgent(context);
        } catch (Exception e) {
            he3.j(e);
            return null;
        }
    }

    public static List b(Context context) {
        ArrayList arrayList = new ArrayList();
        for (UserAgentPreset userAgentPreset : UserAgentPreset.values()) {
            arrayList.add(rw2.l(userAgentPreset.getPresetId(), context.getString(k(userAgentPreset)), userAgentPreset.getUserAgent()));
        }
        return arrayList;
    }

    public static String c(int i, String str, String str2, boolean z, int i2, String str3) {
        String strC;
        if (z) {
            if (i2 == 0) {
                return UserAgentPreset.WINDOWS_CHROME.getUserAgent();
            }
            str = TextUtils.isEmpty(str3) ? UserAgentPreset.WINDOWS_CHROME.getUserAgent() : str3;
            i = i2;
        }
        if (i > 0 && (strC = oh0.d().c(i)) != null) {
            str = strC;
        }
        return j(i, str, str2);
    }

    public static String d(Context context, int i) {
        if (i <= 0) {
            UserAgentPreset userAgentPresetA = UserAgentPreset.Companion.a(i);
            return userAgentPresetA != null ? context.getString(k(userAgentPresetA)) : "";
        }
        rw2 rw2VarD = sg1.f().v().d(i);
        return (rw2VarD == null || rw2VarD.h() != 1 || rw2VarD.g() == null) ? "" : rw2VarD.g();
    }

    public static List e(Context context) {
        List listB = b(context);
        listB.addAll(sg1.f().v().c(1));
        return listB;
    }

    public static boolean f(int i) {
        return i == UserAgentPreset.WINDOWS_CHROME.getPresetId() || i == UserAgentPreset.WINDOWS_IE.getPresetId() || i == UserAgentPreset.OSX_CHROME.getPresetId();
    }

    public static boolean g(int i) {
        return i > 0 || i <= -999;
    }

    public static String h(String str) {
        return str.replaceAll("[\\t\\n\\r]+", " ").trim();
    }

    public static String i(String str) {
        int iIndexOf;
        if (str == null || str.isEmpty() || (iIndexOf = str.indexOf("; wv")) < 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str);
        sb.delete(iIndexOf, iIndexOf + 4);
        int iIndexOf2 = sb.indexOf(" Version/");
        if (iIndexOf2 >= 0) {
            int iIndexOf3 = sb.indexOf(" ", iIndexOf2 + 1);
            if (iIndexOf3 < 0) {
                iIndexOf3 = sb.length();
            }
            if (iIndexOf3 > iIndexOf2) {
                sb.delete(iIndexOf2, iIndexOf3);
            }
        }
        return sb.toString();
    }

    public static String j(int i, String str, String str2) {
        if (i == UserAgentPreset.DEFAULT.getPresetId()) {
            return str2;
        }
        UserAgentPreset userAgentPresetA = UserAgentPreset.Companion.a(i);
        return userAgentPresetA != null ? userAgentPresetA.getUserAgent() : str;
    }

    public static int k(UserAgentPreset userAgentPreset) {
        switch (a.a[userAgentPreset.ordinal()]) {
            case 1:
                return dc2.c3;
            case 2:
                return dc2.y;
            case 3:
                return dc2.z;
            case 4:
                return dc2.F;
            case 5:
                return dc2.G;
            case 6:
                return dc2.D;
            case 7:
                return dc2.C;
            case 8:
                return dc2.B;
            case 9:
                return dc2.E;
            default:
                throw new AssertionError(userAgentPreset);
        }
    }
}
