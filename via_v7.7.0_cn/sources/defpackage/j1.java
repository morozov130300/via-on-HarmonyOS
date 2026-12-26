package defpackage;

import android.graphics.drawable.Drawable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class j1 extends jc3 {
    public Drawable g;
    public String h;
    public boolean i;

    public j1(int i, String str, String str2, Drawable drawable, String str3, boolean z, boolean z2) {
        super(i, str, str2, z2);
        this.g = drawable;
        this.h = str3;
        this.i = z;
    }

    @Override // defpackage.jc3, defpackage.rb
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        j1 j1Var = (j1) obj;
        return Objects.equals(this.g, j1Var.g) && Objects.equals(this.h, j1Var.h);
    }

    @Override // defpackage.jc3, defpackage.rb
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), this.g, this.h);
    }

    public String j() {
        return this.h;
    }

    public Drawable k() {
        return this.g;
    }

    public boolean l() {
        return this.i;
    }
}
