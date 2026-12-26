package defpackage;

import android.content.Context;
import com.tuyafeng.blocker.utils.FilterUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ah1 implements a21 {
    public final Context a;

    public ah1(Context context) {
        this.a = context;
    }

    @Override // defpackage.a21
    public List a() throws Throwable {
        BufferedReader bufferedReader;
        IOException e;
        ArrayList arrayList = new ArrayList();
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(this.a.getAssets().open("simple.txt"), "UTF-8"));
            while (true) {
                try {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            FilterUtils.a(bufferedReader);
                            return arrayList;
                        }
                        x11 x11VarW = FilterUtils.w(line);
                        if (x11VarW != null) {
                            arrayList.add(x11VarW);
                        }
                    } catch (IOException e2) {
                        e = e2;
                        e.printStackTrace();
                        FilterUtils.a(bufferedReader);
                        return arrayList;
                    }
                } catch (Throwable th) {
                    th = th;
                    bufferedReader2 = bufferedReader;
                }
                th = th;
                bufferedReader2 = bufferedReader;
                FilterUtils.a(bufferedReader2);
                throw th;
            }
        } catch (IOException e3) {
            bufferedReader = null;
            e = e3;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
