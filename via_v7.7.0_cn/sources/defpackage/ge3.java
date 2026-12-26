package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.util.Size;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ge3 {
    /* JADX WARN: Code duplicated, block: B:27:0x003f  */
    /* JADX WARN: Code duplicated, block: B:36:0x004f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x0050  */
    public static Bitmap a(Context context, Uri uri) {
        ContentResolver contentResolver;
        Exception exc;
        long j;
        int columnIndex;
        if (context == null || uri == null || (contentResolver = context.getContentResolver()) == null) {
            return null;
        }
        try {
            Cursor cursorQuery = contentResolver.query(uri, new String[]{"_id"}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (!cursorQuery.moveToFirst() || (columnIndex = cursorQuery.getColumnIndex("_id")) < 0) {
                        j = 0;
                    } else {
                        j = cursorQuery.getLong(columnIndex);
                    }
                } catch (Throwable th) {
                    try {
                        cursorQuery.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } else {
                j = 0;
            }
            if (cursorQuery != null) {
                try {
                    cursorQuery.close();
                } catch (Exception e) {
                    exc = e;
                    exc.printStackTrace();
                }
            }
        } catch (Exception e2) {
            exc = e2;
            j = 0;
            exc.printStackTrace();
            if (j <= 0) {
                return null;
            }
            return MediaStore.Images.Thumbnails.getThumbnail(contentResolver, j, 1, null);
        }
        if (j <= 0) {
            return null;
        }
        return MediaStore.Images.Thumbnails.getThumbnail(contentResolver, j, 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0078 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0072 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    public static Drawable b(Context context, Uri uri) throws Throwable {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        Drawable drawable;
        ParcelFileDescriptor parcelFileDescriptor;
        String path;
        ApplicationInfo applicationInfo;
        ParcelFileDescriptor parcelFileDescriptor2 = null;
        drawableLoadIcon = null;
        drawableLoadIcon = null;
        Drawable drawableLoadIcon = null;
        ParcelFileDescriptor parcelFileDescriptor3 = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                if ("file".equals(uri.getScheme())) {
                    path = uri.getPath();
                    parcelFileDescriptor = null;
                } else {
                    parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            parcelFileDescriptor = parcelFileDescriptorOpenFileDescriptor;
                            path = "/proc/self/fd/" + parcelFileDescriptorOpenFileDescriptor.getFd();
                        } catch (Exception unused) {
                            if (parcelFileDescriptorOpenFileDescriptor != null) {
                                return null;
                            }
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                                return null;
                            } catch (Exception unused2) {
                                return null;
                            }
                        } catch (Throwable th) {
                            parcelFileDescriptor2 = parcelFileDescriptorOpenFileDescriptor;
                            th = th;
                            if (parcelFileDescriptor2 != null) {
                                try {
                                    parcelFileDescriptor2.close();
                                } catch (Exception unused3) {
                                }
                            }
                            throw th;
                        }
                    } else {
                        parcelFileDescriptor = parcelFileDescriptorOpenFileDescriptor;
                        path = null;
                    }
                }
                if (path != null) {
                    try {
                        PackageInfo packageArchiveInfo = packageManager.getPackageArchiveInfo(path, 0);
                        if (packageArchiveInfo != null && (applicationInfo = packageArchiveInfo.applicationInfo) != null) {
                            applicationInfo.sourceDir = path;
                            applicationInfo.publicSourceDir = path;
                            drawableLoadIcon = applicationInfo.loadIcon(packageManager);
                        }
                    } catch (Exception unused4) {
                        parcelFileDescriptorOpenFileDescriptor = parcelFileDescriptor;
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                            return null;
                        }
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        parcelFileDescriptor2 = parcelFileDescriptor;
                        if (parcelFileDescriptor2 != null) {
                            parcelFileDescriptor2.close();
                        }
                        throw th;
                    }
                }
                drawable = drawableLoadIcon;
                parcelFileDescriptor3 = parcelFileDescriptor;
            } else {
                drawable = null;
            }
            if (parcelFileDescriptor3 != null) {
                try {
                    parcelFileDescriptor3.close();
                } catch (Exception unused5) {
                }
            }
            return drawable;
        } catch (Exception unused6) {
            parcelFileDescriptorOpenFileDescriptor = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x003f  */
    /* JADX WARN: Code duplicated, block: B:36:0x004f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x0050  */
    public static Bitmap c(Context context, Uri uri) {
        ContentResolver contentResolver;
        Exception exc;
        long j;
        int columnIndex;
        if (context == null || uri == null || (contentResolver = context.getContentResolver()) == null) {
            return null;
        }
        try {
            Cursor cursorQuery = contentResolver.query(uri, new String[]{"_id"}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (!cursorQuery.moveToFirst() || (columnIndex = cursorQuery.getColumnIndex("_id")) < 0) {
                        j = 0;
                    } else {
                        j = cursorQuery.getLong(columnIndex);
                    }
                } catch (Throwable th) {
                    try {
                        cursorQuery.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } else {
                j = 0;
            }
            if (cursorQuery != null) {
                try {
                    cursorQuery.close();
                } catch (Exception e) {
                    exc = e;
                    exc.printStackTrace();
                }
            }
        } catch (Exception e2) {
            exc = e2;
            j = 0;
            exc.printStackTrace();
            if (j <= 0) {
                return null;
            }
            return MediaStore.Video.Thumbnails.getThumbnail(contentResolver, j, 1, null);
        }
        if (j <= 0) {
            return null;
        }
        return MediaStore.Video.Thumbnails.getThumbnail(contentResolver, j, 1, null);
    }

    public static Bitmap d(Context context, Uri uri, int i, int i2, boolean z) {
        ContentResolver contentResolver;
        if (context == null || uri == null || (contentResolver = context.getContentResolver()) == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT < 29) {
            return z ? a(context, uri) : c(context, uri);
        }
        try {
            return contentResolver.loadThumbnail(uri, new Size(i, i2), null);
        } catch (IOException unused) {
            return null;
        }
    }
}
