package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class wyi {
    public static void a(WindowInsets windowInsets, View view) {
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback);
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
        }
    }

    public static hak b(View view, hak hakVar, Rect rect) {
        WindowInsets windowInsetsB = hakVar.b();
        if (windowInsetsB != null) {
            return hak.c(view.computeSystemWindowInsets(windowInsetsB, rect), view);
        }
        rect.setEmpty();
        return hakVar;
    }

    public static void c(View view, una unaVar) {
        vyi vyiVar = unaVar != null ? new vyi(view, unaVar) : null;
        if (Build.VERSION.SDK_INT < 30) {
            view.setTag(R.id.tag_on_apply_window_listener, vyiVar);
        }
        if (view.getTag(R.id.tag_compat_insets_dispatch) != null) {
            return;
        }
        if (vyiVar != null) {
            view.setOnApplyWindowInsetsListener(vyiVar);
        } else {
            view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback));
        }
    }
}
