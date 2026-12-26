package mark.via.browser;

import defpackage.dc2;
import defpackage.gx;
import defpackage.m6;
import defpackage.y6;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public enum ImageSearchEngine {
    GOOGLE_LENS(-100, dc2.Z5, "https://lens.google.com/uploadbyurl?url="),
    BING(-101, dc2.m0, "https://www.bing.com/images/search?view=detailv2&iss=sbi&form=SBIVSP&sbisrc=UrlPaste&q=imgurl:"),
    TINEYE(-102, dc2.Ae, "https://tineye.com/search/?url="),
    YANDEX(-103, dc2.Pg, "https://yandex.com/images/touch/search?family=yes&rpt=imageview&url="),
    BAIDU(-104, dc2.l0, "https://graph.baidu.com/details?isfromtusoupc=1&tn=pc&carousel=0&promotion_name=pc_image_shituindex&extUiData%5bisLogoShow%5d=1&image="),
    QIHU(-105, dc2.c6, "https://st.so.com/r?img_url="),
    SAUCE_NAO(-106, dc2.Qb, "https://saucenao.com/search.php?db=999&url="),
    IQDB(-107, dc2.f7, "https://iqdb.org/?url="),
    IQDB_3D(-108, dc2.g7, "https://3d.iqdb.org/?url="),
    WHAT_ANIME(-109, dc2.Mg, "https://trace.moe/?url="),
    ASCII_2D(-110, dc2.b0, "https://ascii2d.net/search/url/");

    public final int id;
    public final int title;
    final String url;

    ImageSearchEngine(int i, int i2, String str) {
        this.id = i;
        this.title = i2;
        this.url = str;
    }

    public static List<ImageSearchEngine> available(int... iArr) {
        boolean z = gx.d() || m6.f();
        ArrayList arrayList = new ArrayList();
        for (ImageSearchEngine imageSearchEngine : values()) {
            if ((z || (imageSearchEngine != BAIDU && imageSearchEngine != QIHU)) && !y6.b(iArr, imageSearchEngine.id)) {
                arrayList.add(imageSearchEngine);
            }
        }
        return arrayList;
    }
}
