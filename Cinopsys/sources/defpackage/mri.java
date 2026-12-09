package defpackage;

import android.os.Build;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class mri {
    public static final List a;
    public static final List b;

    static {
        Integer numValueOf = Integer.valueOf(R.string.whats_new_got_it);
        s40 s40Var = new s40();
        m40 m40Var = m40.a;
        List listO = bn1.O(new gri("liquid_glass", 2020024, R.string.settings_liquid_glass_title, R.string.whats_new_glass_body, R.string.whats_new_glass_enable, Integer.valueOf(R.string.backup_prompt_not_now), j40.a, u40.a, Build.VERSION.SDK_INT >= 33, 512), new gri("wetrakr_backend", 2020035, R.string.whats_new_title, R.string.whats_new_wetrakr_body, R.string.whats_new_explore_backends, numValueOf, m40Var, s40Var, false, 256), new gri("backend_switch", 2020051, R.string.whats_new_switch_title, R.string.whats_new_switch_body, R.string.whats_new_explore_backends, numValueOf, m40Var, t40.a, false, 768), new gri("activity_copy", 2020059, R.string.whats_new_copy_title, R.string.whats_new_copy_body, R.string.whats_new_explore_backends, numValueOf, m40Var, q40.a, false, 768), new gri("app_icons", 2020075, R.string.whats_new_app_icons_title, R.string.whats_new_app_icons_body, R.string.whats_new_app_icons_cta, numValueOf, l40.a, r40.a, dtk.m(), 512), new gri("share_tips", 2020088, R.string.whats_new_share_tips_title, R.string.whats_new_share_tips_body, R.string.whats_new_share_tips_cta, numValueOf, n40.a, v40.a, false, 768), new gri("achievements", 2020104, R.string.whats_new_achievements_title, R.string.whats_new_achievements_body, R.string.whats_new_achievements_cta, numValueOf, k40.a, p40.a, false, 768));
        a = listO;
        ArrayList arrayList = new ArrayList();
        for (Object obj : listO) {
            gri griVar = (gri) obj;
            if (griVar.i && griVar.j) {
                arrayList.add(obj);
            }
        }
        b = ql2.n1(arrayList, new uoa((byte) 12));
    }
}
