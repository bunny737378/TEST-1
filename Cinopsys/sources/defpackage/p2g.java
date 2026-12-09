package defpackage;

import android.content.res.Resources;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.cinopsys.movieshows.MainActivity;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes.dex */
public final class p2g extends y9e {
    public o2g v;
    public final n2g w;

    public p2g(MainActivity mainActivity) {
        super(mainActivity);
        this.w = new n2g(this, mainActivity);
    }

    @Override // defpackage.y9e
    public final void p() {
        int i;
        MainActivity mainActivity = (MainActivity) this.t;
        Resources.Theme theme = mainActivity.getTheme();
        theme.getClass();
        TypedValue typedValue = new TypedValue();
        if (theme.resolveAttribute(R.attr.postSplashScreenTheme, typedValue, true) && (i = typedValue.resourceId) != 0) {
            mainActivity.setTheme(i);
        }
        if (Build.VERSION.SDK_INT < 33) {
            View decorView = mainActivity.getWindow().getDecorView();
            decorView.getClass();
            ((ViewGroup) decorView).setOnHierarchyChangeListener(this.w);
        }
    }

    @Override // defpackage.y9e
    public final void v(th8 th8Var) {
        this.u = th8Var;
        View viewFindViewById = ((MainActivity) this.t).findViewById(android.R.id.content);
        ViewTreeObserver viewTreeObserver = viewFindViewById.getViewTreeObserver();
        if (this.v != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(this.v);
        }
        o2g o2gVar = new o2g(this, viewFindViewById);
        this.v = o2gVar;
        viewTreeObserver.addOnPreDrawListener(o2gVar);
    }
}
