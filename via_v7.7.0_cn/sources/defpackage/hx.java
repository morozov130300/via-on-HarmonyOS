package defpackage;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class hx {
    public char[] a;
    public int b;

    public hx(int i) {
        if (i >= 0) {
            this.a = new char[i];
        } else {
            py1.a("Buffer capacity may not be negative");
            throw null;
        }
    }

    public void a(String str) {
        if (str == null) {
            str = "null";
        }
        int length = str.length();
        int i = this.b + length;
        if (i > this.a.length) {
            c(i);
        }
        str.getChars(0, length, this.a, this.b);
        this.b = i;
    }

    public char b(int i) {
        return this.a[i];
    }

    public final void c(int i) {
        char[] cArr = new char[Math.max(this.a.length << 1, i)];
        System.arraycopy(this.a, 0, cArr, 0, this.b);
        this.a = cArr;
    }

    public String d(int i, int i2) {
        if (i < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i2 > this.b) {
            throw new IndexOutOfBoundsException();
        }
        if (i <= i2) {
            return new String(this.a, i, i2 - i);
        }
        throw new IndexOutOfBoundsException();
    }

    public String e(int i, int i2) {
        if (i < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i2 > this.b) {
            throw new IndexOutOfBoundsException();
        }
        if (i > i2) {
            throw new IndexOutOfBoundsException();
        }
        while (i < i2 && wa1.a(this.a[i])) {
            i++;
        }
        while (i2 > i && wa1.a(this.a[i2 - 1])) {
            i2--;
        }
        return new String(this.a, i, i2 - i);
    }

    public String toString() {
        return new String(this.a, 0, this.b);
    }
}
