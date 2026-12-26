package defpackage;

import android.R;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class f5 extends WebView {
    public int c;
    public int e;
    public String m;
    public boolean n;
    public int o;
    public int p;
    public boolean q;
    public String r;
    public String s;
    public ActionMode t;
    public List u;
    public sy1 v;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a implements MenuItem.OnMenuItemClickListener {
        public final /* synthetic */ i1 a;

        public a(i1 i1Var) {
            this.a = i1Var;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            f5.this.i(this.a);
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class b implements MenuItem.OnMenuItemClickListener {
        public final /* synthetic */ i1 a;

        public b(i1 i1Var) {
            this.a = i1Var;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            f5.this.i(this.a);
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class c implements ValueCallback {
        public final /* synthetic */ i1 a;

        public c(i1 i1Var) {
            this.a = i1Var;
        }

        @Override // android.webkit.ValueCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(String str) {
            f5.this.v.a(this.a, (str == null || str.length() <= 2 || str.charAt(0) != '\"') ? "" : str.substring(1, str.length() - 1).replace("\\\"", "\"").replace("\\\\", "\\"));
            f5.this.n();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class d implements Runnable {
        public final /* synthetic */ WeakReference c;

        public d(WeakReference weakReference) {
            this.c = weakReference;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.c.get() == null) {
                return;
            }
            f5.this.n();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface e {
        f5 a(Context context);
    }

    public f5(Context context) {
        super(context);
        this.c = 0;
        this.e = Integer.MAX_VALUE;
        this.m = null;
        this.n = false;
        this.o = 0;
        this.p = 0;
        this.q = false;
        this.r = null;
        this.u = null;
    }

    @Override // android.webkit.WebView
    public boolean canGoForward() {
        return this.e > 0 && super.canGoForward();
    }

    public int getAccentColor() {
        return this.o;
    }

    public int getFlags() {
        return this.c;
    }

    public String getReferer() {
        return this.m;
    }

    public int getTabId() {
        return this.p;
    }

    @Override // android.webkit.WebView
    public String getUrl() {
        String url = super.getUrl();
        return url != null ? url : this.s;
    }

    @Override // android.webkit.WebView
    public void goBack() {
        if (this.e < Integer.MAX_VALUE && canGoBack()) {
            this.e++;
        }
        super.goBack();
    }

    @Override // android.webkit.WebView
    public void goForward() {
        if (canGoForward()) {
            this.e--;
        }
        super.goForward();
    }

    public void h(int i) {
        this.c = i | this.c;
    }

    public final void i(i1 i1Var) {
        if (this.v == null || i1Var == null) {
            return;
        }
        evaluateJavascript("javascript:(function(){var win=window;try{while(true){var doc=win.document,active=doc.activeElement;if(active&&(active.tagName==='IFRAME'||active.tagName==='FRAME')){win=active.contentWindow;continue;}return win.getSelection?win.getSelection().toString():doc.getSelection?doc.getSelection().toString():doc.selection?doc.selection.createRange().text:'';}}catch(e){return '';}})();", new c(i1Var));
        postDelayed(new d(new WeakReference(this.t)), 100L);
    }

    public void j(int i) {
        this.c = (~i) & this.c;
    }

    public void k() {
        n();
    }

    public final boolean l(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str) {
        if (this.c == 0 && this.m == null && this.r == null) {
            super.loadUrl(str);
            return;
        }
        HashMap map = new HashMap();
        if ((this.c & 1) == 1) {
            map.put("DNT", "1");
        }
        if ((this.c & 2) == 2) {
            map.put("Save-Data", "on");
        }
        if ((this.c & 4) == 4) {
            map.put("Sec-GPC", "1");
        }
        if (this.n && this.m != null) {
            if (!str.contains(".aliyundrive.net/")) {
                map.put("Referer", this.m);
            }
            this.n = false;
        }
        if ((this.c & 8) == 8) {
            map.put("X-Requested-With", "");
            map.put("X-Wap-Profile", "");
        }
        String str2 = this.r;
        if (str2 != null) {
            map.put("Accept-Language", str2);
        }
        super.loadUrl(str, map);
    }

    public boolean m() {
        return this.q;
    }

    public final void n() {
        ActionMode actionMode = this.t;
        if (actionMode == null) {
            return;
        }
        actionMode.finish();
        this.t = null;
    }

    public void o() {
        this.e = 0;
    }

    @Override // android.webkit.WebView, android.view.View
    public void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        if (z && getParent() != null) {
            this.q = true;
        }
        super.onOverScrolled(i, i2, z, z2);
    }

    @Override // android.webkit.WebView
    public void onPause() {
        super.onPause();
    }

    @Override // android.webkit.WebView
    public void onResume() {
        super.onResume();
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (getParent() != null && motionEvent.getAction() == 0) {
            this.q = getUrl() == null;
        }
        return super.onTouchEvent(motionEvent);
    }

    public final ActionMode p(ActionMode actionMode) {
        List list;
        Menu menu;
        this.t = actionMode;
        if (actionMode != null && (list = this.u) != null && !list.isEmpty() && getSettings().getJavaScriptEnabled() && (menu = actionMode.getMenu()) != null) {
            boolean z = false;
            int order = 0;
            for (int size = menu.size() - 1; size >= 0; size--) {
                MenuItem item = menu.getItem(size);
                String string = item.getTitle() == null ? null : item.getTitle().toString();
                if (string != null) {
                    if (string.equalsIgnoreCase(getContext().getString(R.string.selectAll))) {
                        order = item.getOrder();
                    } else if (string.equalsIgnoreCase(getContext().getString(R.string.copy))) {
                        z = true;
                    }
                    for (i1 i1Var : this.u) {
                        if (i1Var.c() != 0 && string.equalsIgnoreCase(i1Var.b())) {
                            if (i1Var.c() == 1) {
                                item.setVisible(false);
                            } else if (i1Var.c() == 2) {
                                item.setOnMenuItemClickListener(new a(i1Var));
                            }
                        }
                    }
                }
            }
            for (i1 i1Var2 : this.u) {
                if (z && i1Var2.c() == 0) {
                    menu.add(0, i1Var2.a(), order, i1Var2.b()).setOnMenuItemClickListener(new b(i1Var2));
                }
            }
            if (Build.VERSION.SDK_INT >= 23) {
                actionMode.invalidateContentRect();
            }
        }
        return actionMode;
    }

    public void q() {
        this.e = Integer.MAX_VALUE;
    }

    @Override // android.webkit.WebView
    public void reload() {
        String str;
        String url = super.getUrl();
        if (url == null && (str = this.s) != null) {
            loadUrl(str);
            return;
        }
        if (this.s == null) {
            this.s = url;
        }
        super.reload();
    }

    @Override // android.webkit.WebView
    public WebBackForwardList restoreState(Bundle bundle) {
        setAccentColor(bundle.getInt("COLOR", this.o));
        return super.restoreState(bundle);
    }

    @Override // android.webkit.WebView
    public WebBackForwardList saveState(Bundle bundle) {
        WebBackForwardList webBackForwardListSaveState = super.saveState(bundle);
        if (webBackForwardListSaveState != null) {
            bundle.putInt("COLOR", getAccentColor());
        }
        return webBackForwardListSaveState;
    }

    public void setAccentColor(int i) {
        this.o = i;
    }

    public void setAcceptLanguageLocales(String str) {
        if (TextUtils.isEmpty(str)) {
            this.r = null;
            return;
        }
        if (!str.contains("en-US")) {
            str = str.concat(",en-US");
        }
        String[] strArrSplit = str.split(",");
        StringBuilder sb = new StringBuilder();
        HashSet hashSet = new HashSet();
        float fMax = 1.0f;
        for (int i = 0; i < strArrSplit.length; i++) {
            String str2 = strArrSplit[i];
            if (str2 != null && !str2.isEmpty() && !hashSet.contains(str2)) {
                hashSet.add(str2);
                fMax = Math.max(0.1f, fMax - 0.1f);
                sb.append(',');
                sb.append(str2);
                int iIndexOf = str2.indexOf(45);
                String strSubstring = iIndexOf > 0 ? str2.substring(0, iIndexOf) : str2;
                if (!str2.equals(strSubstring) && !hashSet.contains(strSubstring)) {
                    hashSet.add(strSubstring);
                    if (i == 0) {
                        sb.append(',');
                        sb.append(strSubstring);
                    } else {
                        sb.append(";q=");
                        sb.append(String.format(Locale.ROOT, "%.1f", Float.valueOf(fMax)));
                        sb.append(',');
                        sb.append(strSubstring);
                        fMax = Math.max(0.1f, fMax - 0.1f);
                    }
                }
                sb.append(";q=");
                sb.append(String.format(Locale.ROOT, "%.1f", Float.valueOf(fMax)));
            }
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(0);
            this.r = sb.toString();
        }
    }

    public void setActionItems(List<i1> list) {
        this.u = list;
    }

    public void setFlags(int i) {
        this.c = i;
    }

    public void setOnActionItemClickListener(sy1 sy1Var) {
        this.v = sy1Var;
    }

    public void setReferer(String str) {
        if (!URLUtil.isNetworkUrl(str)) {
            str = null;
        }
        this.m = str;
        this.n = str != null;
    }

    public void setTabId(int i) {
        this.p = i;
    }

    @Override // android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback) {
        return p(super.startActionMode(callback));
    }

    @Override // android.webkit.WebView
    public void stopLoading() {
        String url = super.getUrl();
        if (url != null) {
            this.s = url;
        }
        super.stopLoading();
    }

    @Override // android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback, int i) {
        return p(super.startActionMode(callback, i));
    }
}
