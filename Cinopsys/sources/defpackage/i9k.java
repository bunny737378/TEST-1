package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import com.cinopsys.movieshows.R;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class i9k extends m9k {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final r35 f = new r35();
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public i9k(int i, Interpolator interpolator, long j) {
        super(i, interpolator, j);
    }

    public static void e(n9k n9kVar, View view) {
        p42 p42VarI = i(view);
        if (p42VarI != null) {
            p42VarI.a(n9kVar);
            if (p42VarI.q == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                e(n9kVar, viewGroup.getChildAt(i));
            }
        }
    }

    public static void f(View view, n9k n9kVar, hak hakVar, boolean z) {
        p42 p42VarI = i(view);
        if (p42VarI != null) {
            p42VarI.t = hakVar;
            if (!z) {
                p42VarI.b(n9kVar);
                z = p42VarI.q == 0;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                f(viewGroup.getChildAt(i), n9kVar, hakVar, z);
            }
        }
    }

    public static void g(View view, hak hakVar, List list) {
        p42 p42VarI = i(view);
        if (p42VarI != null) {
            hakVar = p42VarI.c(hakVar, list);
            if (p42VarI.q == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                g(viewGroup.getChildAt(i), hakVar, list);
            }
        }
    }

    public static void h(View view, n9k n9kVar, j27 j27Var) {
        p42 p42VarI = i(view);
        if (p42VarI != null) {
            p42VarI.d(n9kVar, j27Var);
            if (p42VarI.q == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                h(viewGroup.getChildAt(i), n9kVar, j27Var);
            }
        }
    }

    public static p42 i(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof h9k) {
            return ((h9k) tag).a;
        }
        return null;
    }

    public static void j(View view, p42 p42Var) {
        View.OnApplyWindowInsetsListener h9kVar = p42Var != null ? new h9k(view, p42Var) : null;
        view.setTag(R.id.tag_window_insets_animation_callback, h9kVar);
        if (view.getTag(R.id.tag_compat_insets_dispatch) == null && view.getTag(R.id.tag_on_apply_window_listener) == null) {
            view.setOnApplyWindowInsetsListener(h9kVar);
        }
    }
}
