package defpackage;

import android.content.Context;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.EditText;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class si3 extends EditText {
    public Runnable c;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends InputConnectionWrapper {
        public a(InputConnection inputConnection, boolean z) {
            super(inputConnection, z);
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean deleteSurroundingText(int i, int i2) {
            if (si3.this.b(i)) {
                return true;
            }
            return super.deleteSurroundingText(i, i2);
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean deleteSurroundingTextInCodePoints(int i, int i2) {
            if (si3.this.b(i)) {
                return true;
            }
            return super.deleteSurroundingTextInCodePoints(i, i2);
        }
    }

    public si3(Context context) {
        super(context);
    }

    public final boolean b(int i) {
        Runnable runnable;
        if (i <= 0 || getSelectionStart() != 0 || getSelectionEnd() != 0 || (runnable = this.c) == null) {
            return false;
        }
        post(runnable);
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public int getAutofillType() {
        return 0;
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (inputConnectionOnCreateInputConnection == null) {
            return null;
        }
        int i = editorInfo.imeOptions;
        if ((i & 255) == 2) {
            editorInfo.imeOptions = i & (-1073741825);
        }
        return new a(inputConnectionOnCreateInputConnection, false);
    }

    public void setOnDeleteAtStart(Runnable runnable) {
        this.c = runnable;
    }
}
