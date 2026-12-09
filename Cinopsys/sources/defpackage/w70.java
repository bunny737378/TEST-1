package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes.dex */
public final class w70 {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static w70 c;
    public hbd a;

    public static synchronized w70 a() {
        if (c == null) {
            c();
        }
        return c;
    }

    public static synchronized void c() {
        if (c == null) {
            w70 w70Var = new w70();
            c = w70Var;
            w70Var.a = hbd.c();
            hbd hbdVar = c.a;
            v70 v70Var = new v70();
            v70Var.q = new int[]{R.drawable.abc_textfield_search_default_mtrl_alpha, R.drawable.abc_textfield_default_mtrl_alpha, R.drawable.abc_ab_share_pack_mtrl_alpha};
            v70Var.t = new int[]{R.drawable.abc_ic_commit_search_api_mtrl_alpha, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
            v70Var.u = new int[]{R.drawable.abc_textfield_activated_mtrl_alpha, R.drawable.abc_textfield_search_activated_mtrl_alpha, R.drawable.abc_cab_background_top_mtrl_alpha, R.drawable.abc_text_cursor_material, R.drawable.abc_text_select_handle_left_mtrl, R.drawable.abc_text_select_handle_middle_mtrl, R.drawable.abc_text_select_handle_right_mtrl};
            v70Var.v = new int[]{R.drawable.abc_popup_background_mtrl_mult, R.drawable.abc_cab_background_internal_bg, R.drawable.abc_menu_hardkey_panel_mtrl_mult};
            v70Var.w = new int[]{R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
            v70Var.x = new int[]{R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};
            synchronized (hbdVar) {
                hbdVar.e = v70Var;
            }
        }
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.d(context, i);
    }
}
