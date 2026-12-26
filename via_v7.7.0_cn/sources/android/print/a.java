package android.print;

import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import defpackage.he3;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class a {
    public final PrintAttributes a;

    /* JADX INFO: renamed from: android.print.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class C0001a extends PrintDocumentAdapter.LayoutResultCallback {
        public final /* synthetic */ PrintDocumentAdapter a;
        public final /* synthetic */ File b;
        public final /* synthetic */ String c;

        /* JADX INFO: renamed from: android.print.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
        public class C0002a extends PrintDocumentAdapter.WriteResultCallback {
            public C0002a() {
            }

            @Override // android.print.PrintDocumentAdapter.WriteResultCallback
            public void onWriteFinished(PageRange[] pageRangeArr) {
                super.onWriteFinished(pageRangeArr);
            }
        }

        public C0001a(PrintDocumentAdapter printDocumentAdapter, File file, String str) {
            this.a = printDocumentAdapter;
            this.b = file;
            this.c = str;
        }

        @Override // android.print.PrintDocumentAdapter.LayoutResultCallback
        public void onLayoutFinished(PrintDocumentInfo printDocumentInfo, boolean z) {
            this.a.onWrite(new PageRange[]{PageRange.ALL_PAGES}, a.this.b(this.b, this.c), new CancellationSignal(), new C0002a());
        }
    }

    public a(PrintAttributes printAttributes) {
        this.a = printAttributes;
    }

    public final ParcelFileDescriptor b(File file, String str) {
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, str);
        try {
            file2.createNewFile();
            return ParcelFileDescriptor.open(file2, 805306368);
        } catch (Exception e) {
            he3.f(e, "Failed to open ParcelFileDescriptor", new Object[0]);
            return null;
        }
    }

    public void c(PrintDocumentAdapter printDocumentAdapter, File file, String str) {
        printDocumentAdapter.onLayout(null, this.a, null, new C0001a(printDocumentAdapter, file, str), null);
    }
}
