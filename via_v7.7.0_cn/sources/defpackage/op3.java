package defpackage;

import android.content.pm.PackageInfo;
import android.os.Build;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class op3 {
    public static final v4.b a = new v4.b("VISUAL_STATE_CALLBACK", "VISUAL_STATE_CALLBACK");
    public static final v4.b b = new v4.b("OFF_SCREEN_PRERASTER", "OFF_SCREEN_PRERASTER");
    public static final v4.f c = new v4.f("SAFE_BROWSING_ENABLE", "SAFE_BROWSING_ENABLE");
    public static final v4.c d = new v4.c("DISABLED_ACTION_MODE_MENU_ITEMS", "DISABLED_ACTION_MODE_MENU_ITEMS");
    public static final v4.g e = new v4.g("START_SAFE_BROWSING", "START_SAFE_BROWSING");
    public static final v4.g f = new v4.g("SAFE_BROWSING_WHITELIST", "SAFE_BROWSING_WHITELIST");
    public static final v4.g g = new v4.g("SAFE_BROWSING_WHITELIST", "SAFE_BROWSING_ALLOWLIST");
    public static final v4.g h = new v4.g("SAFE_BROWSING_ALLOWLIST", "SAFE_BROWSING_WHITELIST");
    public static final v4.g i = new v4.g("SAFE_BROWSING_ALLOWLIST", "SAFE_BROWSING_ALLOWLIST");
    public static final v4.g j = new v4.g("SAFE_BROWSING_PRIVACY_POLICY_URL", "SAFE_BROWSING_PRIVACY_POLICY_URL");
    public static final v4.c k = new v4.c("SERVICE_WORKER_BASIC_USAGE", "SERVICE_WORKER_BASIC_USAGE");
    public static final v4.c l = new v4.c("SERVICE_WORKER_CACHE_MODE", "SERVICE_WORKER_CACHE_MODE");
    public static final v4.c m = new v4.c("SERVICE_WORKER_CONTENT_ACCESS", "SERVICE_WORKER_CONTENT_ACCESS");
    public static final v4.c n = new v4.c("SERVICE_WORKER_FILE_ACCESS", "SERVICE_WORKER_FILE_ACCESS");
    public static final v4.c o = new v4.c("SERVICE_WORKER_BLOCK_NETWORK_LOADS", "SERVICE_WORKER_BLOCK_NETWORK_LOADS");
    public static final v4.c p = new v4.c("SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST", "SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST");
    public static final v4.b q = new v4.b("RECEIVE_WEB_RESOURCE_ERROR", "RECEIVE_WEB_RESOURCE_ERROR");
    public static final v4.b r = new v4.b("RECEIVE_HTTP_ERROR", "RECEIVE_HTTP_ERROR");
    public static final v4.c s = new v4.c("SHOULD_OVERRIDE_WITH_REDIRECTS", "SHOULD_OVERRIDE_WITH_REDIRECTS");
    public static final v4.g t = new v4.g("SAFE_BROWSING_HIT", "SAFE_BROWSING_HIT");
    public static final v4.c u = new v4.c("WEB_RESOURCE_REQUEST_IS_REDIRECT", "WEB_RESOURCE_REQUEST_IS_REDIRECT");
    public static final v4.b v = new v4.b("WEB_RESOURCE_ERROR_GET_DESCRIPTION", "WEB_RESOURCE_ERROR_GET_DESCRIPTION");
    public static final v4.b w = new v4.b("WEB_RESOURCE_ERROR_GET_CODE", "WEB_RESOURCE_ERROR_GET_CODE");
    public static final v4.g x = new v4.g("SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY", "SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY");
    public static final v4.g y = new v4.g("SAFE_BROWSING_RESPONSE_PROCEED", "SAFE_BROWSING_RESPONSE_PROCEED");
    public static final v4.g z = new v4.g("SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL", "SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL");
    public static final v4.b A = new v4.b("WEB_MESSAGE_PORT_POST_MESSAGE", "WEB_MESSAGE_PORT_POST_MESSAGE");
    public static final v4.b B = new v4.b("WEB_MESSAGE_PORT_CLOSE", "WEB_MESSAGE_PORT_CLOSE");
    public static final v4.d C = new v4.d("WEB_MESSAGE_ARRAY_BUFFER", "WEB_MESSAGE_ARRAY_BUFFER");
    public static final v4.b D = new v4.b("WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK", "WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK");
    public static final v4.b E = new v4.b("CREATE_WEB_MESSAGE_CHANNEL", "CREATE_WEB_MESSAGE_CHANNEL");
    public static final v4.b F = new v4.b("POST_WEB_MESSAGE", "POST_WEB_MESSAGE");
    public static final v4.b G = new v4.b("WEB_MESSAGE_CALLBACK_ON_MESSAGE", "WEB_MESSAGE_CALLBACK_ON_MESSAGE");
    public static final v4.f H = new v4.f("GET_WEB_VIEW_CLIENT", "GET_WEB_VIEW_CLIENT");
    public static final v4.f I = new v4.f("GET_WEB_CHROME_CLIENT", "GET_WEB_CHROME_CLIENT");
    public static final v4.i J = new v4.i("GET_WEB_VIEW_RENDERER", "GET_WEB_VIEW_RENDERER");
    public static final v4.i K = new v4.i("WEB_VIEW_RENDERER_TERMINATE", "WEB_VIEW_RENDERER_TERMINATE");
    public static final v4.h L = new v4.h("TRACING_CONTROLLER_BASIC_USAGE", "TRACING_CONTROLLER_BASIC_USAGE");
    public static final q43.b M = new q43.b("STARTUP_FEATURE_SET_DATA_DIRECTORY_SUFFIX", "STARTUP_FEATURE_SET_DATA_DIRECTORY_SUFFIX");
    public static final q43.a N = new q43.a("STARTUP_FEATURE_SET_DIRECTORY_BASE_PATHS", "STARTUP_FEATURE_SET_DIRECTORY_BASE_PATH");
    public static final q43.a O = new q43.a("STARTUP_FEATURE_CONFIGURE_PARTITIONED_COOKIES", "STARTUP_FEATURE_CONFIGURE_PARTITIONED_COOKIES");
    public static final v4.i P = new v4.i("WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE", "WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE");
    public static final v4.j Q = new a("ALGORITHMIC_DARKENING", "ALGORITHMIC_DARKENING");
    public static final v4.d R = new v4.d("PROXY_OVERRIDE", "PROXY_OVERRIDE:3");
    public static final v4.d S = new v4.d("MULTI_PROCESS", "MULTI_PROCESS_QUERY");
    public static final v4.i T = new v4.i("FORCE_DARK", "FORCE_DARK");
    public static final v4.d U = new v4.d("FORCE_DARK_STRATEGY", "FORCE_DARK_BEHAVIOR");
    public static final v4.d V = new v4.d("WEB_MESSAGE_LISTENER", "WEB_MESSAGE_LISTENER");
    public static final v4.d W = new v4.d("DOCUMENT_START_SCRIPT", "DOCUMENT_START_SCRIPT:1");
    public static final v4.d X = new v4.d("PROXY_OVERRIDE_REVERSE_BYPASS", "PROXY_OVERRIDE_REVERSE_BYPASS");
    public static final v4.d Y = new v4.d("GET_VARIATIONS_HEADER", "GET_VARIATIONS_HEADER");
    public static final v4.d Z = new v4.d("ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY", "ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY");
    public static final v4.d a0 = new v4.d("GET_COOKIE_INFO", "GET_COOKIE_INFO");
    public static final v4.d b0 = new v4.d("REQUESTED_WITH_HEADER_ALLOW_LIST", "REQUESTED_WITH_HEADER_ALLOW_LIST");
    public static final v4.d c0 = new v4.d("USER_AGENT_METADATA", "USER_AGENT_METADATA");
    public static final v4.d d0 = new b("USER_AGENT_METADATA_FORM_FACTORS", "USER_AGENT_METADATA");
    public static final v4.d e0 = new c("MULTI_PROFILE", "MULTI_PROFILE");
    public static final v4.d f0 = new v4.d("ATTRIBUTION_REGISTRATION_BEHAVIOR", "ATTRIBUTION_BEHAVIOR");
    public static final v4.d g0 = new v4.d("WEBVIEW_MEDIA_INTEGRITY_API_STATUS", "WEBVIEW_INTEGRITY_API_STATUS");
    public static final v4.d h0 = new v4.d("MUTE_AUDIO", "MUTE_AUDIO");
    public static final v4.d i0 = new v4.d("WEB_AUTHENTICATION", "WEB_AUTHENTICATION");
    public static final v4.d j0 = new v4.d("SPECULATIVE_LOADING_STATUS", "SPECULATIVE_LOADING");
    public static final v4.d k0 = new v4.d("BACK_FORWARD_CACHE", "BACK_FORWARD_CACHE");
    public static final v4.d l0 = new v4.d("BACK_FORWARD_CACHE_SETTINGS", "BACK_FORWARD_CACHE_SETTINGS");
    public static final v4.d m0 = new v4.d("BACK_FORWARD_CACHE_SETTINGS_EXPERIMENTAL_V3", "BACK_FORWARD_CACHE_SETTINGS_V3");
    public static final v4.d n0 = new v4.d("BACK_FORWARD_CACHE_SETTINGS_EXPERIMENTAL_V4", "BACK_FORWARD_CACHE_SETTINGS_V4");
    public static final v4.d o0 = new v4.d("DELETE_BROWSING_DATA", "WEB_STORAGE_DELETE_BROWSING_DATA");
    public static final v4.d p0 = new d("PREFETCH_URL_V5", "PREFETCH_URL_V5");
    public static final v4.e q0 = new v4.e("ASYNC_WEBVIEW_STARTUP_V2");
    public static final v4.e r0 = new v4.e("ASYNC_WEBVIEW_STARTUP");
    public static final v4.e s0 = new v4.e("ASYNC_WEBVIEW_STARTUP_ASYNC_STARTUP_LOCATIONS");
    public static final v4.d t0 = new v4.d("DEFAULT_TRAFFICSTATS_TAGGING", "DEFAULT_TRAFFICSTATS_TAGGING");
    public static final v4.d u0 = new v4.d("PRERENDER_URL_V2", "PRERENDER_URL_V3");
    public static final v4.d v0 = new v4.d("SPECULATIVE_LOADING_CONFIG_V2", "SPECULATIVE_LOADING_CONFIG_V2");
    public static final v4.d w0 = new v4.d("PREFETCH_CACHE_V1", "PREFETCH_CACHE_V1");
    public static final v4.d x0 = new v4.d("SET_MAX_PRERENDERS_V1", "SET_MAX_PRERENDERS_V1");
    public static final v4.d y0 = new v4.d("SAVE_STATE", "SAVE_STATE");
    public static final v4.d z0 = new v4.d("NAVIGATION_GET_WEB_RESOURCE_ERROR", "NAVIGATION_GET_WEB_RESOURCE_ERROR");
    public static final v4.d A0 = new v4.d("NAVIGATION_LISTENER", "PAGE_GET_URL");
    public static final v4.d B0 = new v4.d("PROVIDER_WEAKLY_REF_WEBVIEW", "PROVIDER_WEAKLY_REF_WEBVIEW");
    public static final v4.d C0 = new v4.d("PAYMENT_REQUEST", "PAYMENT_REQUEST");
    public static final v4.d D0 = new v4.d("WEBVIEW_BUILDER_EXPERIMENTAL_V1", "WEBVIEW_BUILDER_V1");
    public static final v4.d E0 = new v4.d("WEBVIEW_BUILDER_EXPERIMENTAL_V2", "WEBVIEW_BUILDER_V2");
    public static final v4.d F0 = new v4.d("COOKIE_INTERCEPT", "COOKIE_INTERCEPT");
    public static final v4.d G0 = new v4.d("WARM_UP_RENDERER_PROCESS", "WARM_UP_RENDERER_PROCESS");
    public static final v4.d H0 = new v4.d("ORIGIN_MATCHED_HEADERS", "EXTRA_HEADER_FOR_ORIGINS");
    public static final v4.d I0 = new v4.d("CUSTOM_REQUEST_HEADERS", "CUSTOM_REQUEST_HEADERS");
    public static final q43.a J0 = new q43.a("STARTUP_FEATURE_SET_PROFILES_TO_LOAD", "STARTUP_FEATURE_SET_PROFILES_TO_LOAD");
    public static final q43.a K0 = new q43.a("STARTUP_FEATURE_SET_UI_THREAD_STARTUP_MODE", "STARTUP_FEATURE_SET_UI_THREAD_STARTUP_MODE");
    public static final q43.a L0 = new q43.a("STARTUP_FEATURE_SET_UI_THREAD_STARTUP_MODE_V2", "STARTUP_FEATURE_SET_UI_THREAD_STARTUP_MODE_V2");
    public static final v4.d M0 = new v4.d("PRECONNECT", "PRECONNECT");
    public static final v4.d N0 = new v4.d("ADD_QUIC_HINTS", "ADD_QUIC_HINTS_V1");
    public static final v4.d O0 = new v4.d("HYPERLINK_CONTEXT_MENU_ITEMS", "HYPERLINK_CONTEXT_MENU_ITEMS");
    public static final v4.d P0 = new v4.d("JS_INJECTION_IN_FRAME_AND_WORLD", "JS_INJECTION_IN_FRAME_AND_WORLD");

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends v4.j {
        public final Pattern d;

        public a(String str, String str2) {
            super(str, str2);
            this.d = Pattern.compile("\\A\\d+");
        }

        @Override // defpackage.v4
        public boolean d() {
            boolean zD = super.d();
            if (!zD || Build.VERSION.SDK_INT >= 29) {
                return zD;
            }
            PackageInfo packageInfoC = mp3.c();
            if (packageInfoC == null) {
                return false;
            }
            Matcher matcher = this.d.matcher(packageInfoC.versionName);
            return matcher.find() && Integer.parseInt(packageInfoC.versionName.substring(matcher.start(), matcher.end())) >= 105;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b extends v4.d {
        public b(String str, String str2) {
            super(str, str2);
        }

        @Override // defpackage.v4
        public boolean d() {
            PackageInfo packageInfoC;
            return super.d() && (packageInfoC = mp3.c()) != null && n12.a(packageInfoC) >= 636700000;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c extends v4.d {
        public c(String str, String str2) {
            super(str, str2);
        }

        @Override // defpackage.v4
        public boolean d() {
            if (super.d() && np3.a("MULTI_PROCESS")) {
                return mp3.g();
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class d extends v4.d {
        public d(String str, String str2) {
            super(str, str2);
        }

        @Override // defpackage.v4
        public boolean d() {
            if (np3.a("MULTI_PROFILE")) {
                return super.d();
            }
            return false;
        }
    }

    public static UnsupportedOperationException a() {
        return new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
    }

    public static boolean b(String str) {
        return c(str, v4.e());
    }

    public static boolean c(String str, Collection collection) {
        HashSet hashSet = new HashSet();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            x10 x10Var = (x10) it.next();
            if (x10Var.a().equals(str)) {
                hashSet.add(x10Var);
            }
        }
        if (hashSet.isEmpty()) {
            throw new RuntimeException("Unknown feature " + str);
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            if (((x10) it2.next()).b()) {
                return true;
            }
        }
        return false;
    }
}
