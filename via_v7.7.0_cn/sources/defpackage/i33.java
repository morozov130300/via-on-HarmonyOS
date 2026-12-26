package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class i33 {
    public static final SparseArray a = new SparseArray();
    public static final int[] b = {d(mb2.O1, "ic_search"), d(mb2.L0, "ic_lock"), d(mb2.F0, "ic_incognito_mode"), d(mb2.C1, "ic_reload"), d(mb2.K1, "ic_scan"), d(mb2.F, "ic_close"), d(mb2.B1, "ic_reader"), d(mb2.F1, "ic_resource")};
    public static final int[] c = {d(mb2.t, "ic_back"), d(mb2.v0, "ic_forward"), d(mb2.C0, "ic_home"), d(mb2.e2, "ic_tabs"), d(mb2.P0, "ic_menu")};
    public static final int[] d = {d(mb2.G, "ic_collapse_text"), d(mb2.d0, "ic_expand_text"), d(mb2.y0, "ic_go"), d(mb2.o0, "ic_fill_url"), d(mb2.m0, "ic_favorite"), d(mb2.B, "ic_bookmark"), d(mb2.B0, "ic_history"), d(mb2.d2, "ic_tab"), d(mb2.y1, "ic_qrcode")};
    public static final int[] e = {d(mb2.S1, "ic_settings2"), d(mb2.L, "ic_customization"), d(mb2.T1, "ic_settings3"), d(mb2.H0, "ic_lab"), d(mb2.G0, "ic_info")};
    public static final int[] f = {d(mb2.l, "ic_add"), d(mb2.u, "ic_back2"), d(mb2.N, "ic_delete"), d(mb2.a0, "ic_exit"), d(mb2.g0, "ic_eye_off"), d(mb2.h0, "ic_eye_on"), d(mb2.q0, "ic_folder"), d(mb2.r0, "ic_folder_add"), d(mb2.s0, "ic_folder_open"), d(mb2.A0, "ic_help"), d(mb2.D0, "ic_image"), d(mb2.e1, "ic_next"), d(mb2.f0, "ic_open_external"), d(mb2.l1, "ic_overflow"), d(mb2.n1, "ic_passwords"), d(mb2.t1, "ic_prev"), d(mb2.Q1, "ic_send"), d(mb2.R1, "ic_settings"), d(mb2.U1, "ic_share"), d(mb2.a2, "ic_stop"), d(mb2.H, "ic_thread"), d(mb2.f2, "ic_threads"), d(mb2.h2, "ic_torch"), d(mb2.s2, "ic_webpage"), d(mb2.o, "ic_add_to_homepage"), d(mb2.r, "ic_archive"), d(mb2.s, "ic_audio"), d(mb2.z, "ic_block_domain"), d(mb2.A, "ic_block_link"), d(mb2.D, "ic_check"), d(mb2.E, "ic_clear_all"), d(mb2.I, "ic_copy_image"), d(mb2.J, "ic_copy_link"), d(mb2.K, "ic_copy_text"), d(mb2.Q, "ic_document"), d(mb2.R, "ic_download"), d(mb2.S, "ic_download_pause"), d(mb2.T, "ic_download_resume"), d(mb2.V, "ic_drag"), d(mb2.W, "ic_edit"), d(mb2.e0, "ic_export"), d(mb2.i0, "ic_fastforward"), d(mb2.n0, "ic_file"), d(mb2.E0, "ic_import"), d(mb2.N0, "ic_logo"), d(mb2.f1, "ic_next_tab"), d(mb2.h1, "ic_none"), d(mb2.j1, "ic_open_in_background"), d(mb2.k1, "ic_open_in_new_tab"), d(mb2.m1, "ic_overflow_circle"), d(mb2.o1, "ic_pause"), d(mb2.r1, "ic_play"), d(mb2.s1, "ic_play_external"), d(mb2.u1, "ic_pre_tab"), d(mb2.x1, "ic_pulse"), d(mb2.D1, "ic_reorder"), d(mb2.G1, "ic_rewind"), d(mb2.J1, "ic_save_image_to_gallery"), d(mb2.M1, "ic_scroll_to_bottom"), d(mb2.N1, "ic_scroll_to_top"), d(mb2.P1, "ic_select_text"), d(mb2.V1, "ic_share2"), d(mb2.j2, "ic_unblock_domain"), d(mb2.k2, "ic_unblock_link"), d(mb2.m2, "ic_upload"), d(mb2.o2, "ic_video"), d(mb2.r2, "ic_warning")};
    public static final int[] g = {d(mb2.k, "ic_menu_adblock"), d(mb2.m, "ic_menu_add_bookmark"), d(mb2.n, "ic_menu_add_favorite"), d(mb2.p, "ic_menu_add_to_home_screen"), d(mb2.Q0, "ic_menu_ai"), d(mb2.R0, "ic_menu_bookmark"), d(mb2.Z, "ic_menu_customize_menu"), d(mb2.M, "ic_menu_day"), d(mb2.S0, "ic_menu_delete"), d(mb2.p1, "ic_menu_desktop_mode"), d(mb2.P, "ic_menu_disable_adblock"), d(mb2.U, "ic_menu_downloads"), d(mb2.X, "ic_menu_edit_bookmark"), d(mb2.Y, "ic_menu_edit_favorite"), d(mb2.b0, "ic_menu_exit_fullscreen"), d(mb2.c0, "ic_menu_exit_incognito"), d(mb2.p0, "ic_menu_find"), d(mb2.t0, "ic_menu_font_size"), d(mb2.w0, "ic_menu_fullscreen"), d(mb2.x0, "ic_menu_game_mode"), d(mb2.T0, "ic_menu_history"), d(mb2.U0, "ic_menu_image_mode"), d(mb2.V0, "ic_menu_incognito_mode"), d(mb2.O0, "ic_menu_mark"), d(mb2.q1, "ic_menu_mobile_mode"), d(mb2.d1, "ic_menu_network_log"), d(mb2.g1, "ic_menu_night"), d(mb2.i1, "ic_menu_offline"), d(mb2.q, "ic_menu_open_with"), d(mb2.v1, "ic_menu_print"), d(mb2.A1, "ic_menu_read_aloud"), d(mb2.W0, "ic_menu_reader"), d(mb2.X0, "ic_menu_reload"), d(mb2.E1, "ic_menu_report_abuse"), d(mb2.Y0, "ic_menu_resource"), d(mb2.H1, "ic_menu_rotation"), d(mb2.I1, "ic_menu_save"), d(mb2.Z0, "ic_menu_scan"), d(mb2.L1, "ic_menu_scripts"), d(mb2.a1, "ic_menu_settings"), d(mb2.b1, "ic_menu_share"), d(mb2.c1, "ic_menu_site_conf"), d(mb2.g2, "ic_menu_tools"), d(mb2.i2, "ic_menu_translate"), d(mb2.n2, "ic_menu_useragent"), d(mb2.p2, "ic_menu_view_source")};

    public static Drawable a(Context context, int i) {
        if (i == 0) {
            return null;
        }
        Drawable drawableE = s20.e(context, i);
        String strC = c(i);
        return strC == null ? drawableE : h33.i().f(strC, drawableE);
    }

    public static Drawable b(Context context, int i) {
        if (i == 0) {
            return null;
        }
        return h33.i().h(c(i), s20.e(context, i));
    }

    public static String c(int i) {
        return (String) a.get(i);
    }

    public static int d(int i, String str) {
        a.put(i, str);
        return i;
    }

    public static void e(String str) {
        h33.i().l(str);
    }
}
