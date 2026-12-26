package defpackage;

import android.R;
import android.os.Build;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class l60 implements ActionMode.Callback {
    public final WeakReference a;
    public List b;
    public b c;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static class a {
        public final int a;
        public final String b;

        public a(int i, String str) {
            this.a = i;
            this.b = str;
        }

        public int a() {
            return this.a;
        }

        public String b() {
            return this.b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public interface b {
        void a(a aVar, CharSequence charSequence);
    }

    public l60(TextView textView) {
        this.a = new WeakReference(textView);
    }

    public void a(List list) {
        this.b = list;
    }

    public void b(b bVar) {
        this.c = bVar;
    }

    @Override // android.view.ActionMode.Callback
    public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        List list = this.b;
        if (list != null && !list.isEmpty() && this.c != null) {
            int itemId = menuItem.getItemId();
            for (a aVar : this.b) {
                if (itemId == aVar.a()) {
                    WeakReference weakReference = this.a;
                    TextView textView = weakReference == null ? null : (TextView) weakReference.get();
                    if (textView == null) {
                        return true;
                    }
                    this.c.a(aVar, textView.getText().subSequence(Math.max(0, textView.getSelectionStart()), Math.max(0, textView.getSelectionEnd())));
                    actionMode.finish();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ActionMode.Callback
    public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        List list = this.b;
        if (list != null && !list.isEmpty()) {
            int size = menu.size();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                if (menu.getItem(i2).getItemId() == 16908321) {
                    i = i2;
                }
            }
            for (a aVar : this.b) {
                menu.add(0, aVar.a(), i, aVar.b());
            }
        }
        return true;
    }

    @Override // android.view.ActionMode.Callback
    public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        List list = this.b;
        if (list != null && !list.isEmpty()) {
            menu.removeItem(R.id.selectAll);
            menu.removeItem(R.id.cut);
            if (Build.VERSION.SDK_INT >= 23) {
                menu.removeItem(R.id.shareText);
            }
        }
        return true;
    }

    @Override // android.view.ActionMode.Callback
    public void onDestroyActionMode(ActionMode actionMode) {
    }
}
