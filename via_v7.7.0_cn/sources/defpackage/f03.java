package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class f03 implements Comparator {
    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(String str, String str2) {
        int length = str == null ? 0 : str.length();
        int length2 = str2 == null ? 0 : str2.length();
        int i = length2;
        int i2 = length;
        while (length > 0 && length2 > 0) {
            int iLastIndexOf = str.lastIndexOf(46, length);
            int i3 = iLastIndexOf + 1;
            int iLastIndexOf2 = str2.lastIndexOf(46, length2);
            int i4 = iLastIndexOf2 + 1;
            int i5 = length - i3;
            int iMin = Math.min(i5, length2 - i4);
            for (int i6 = 0; i6 < iMin; i6++) {
                int iCharAt = str.charAt(i3 + i6) - str2.charAt(i4 + i6);
                if (iCharAt != 0) {
                    return iCharAt;
                }
            }
            int i7 = (i5 - length2) + i4;
            if (i7 != 0) {
                return i7;
            }
            length = iLastIndexOf - 1;
            length2 = iLastIndexOf2 - 1;
            i2 = i3;
            i = i4;
        }
        return i2 - i;
    }
}
