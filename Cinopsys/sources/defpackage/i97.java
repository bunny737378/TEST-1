package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final class i97 {
    public final gpd a;
    public final l97 b;
    public boolean c;
    public final float d;

    public i97(Window window, gpd gpdVar) {
        this.a = gpdVar;
        View viewPeekDecorView = window.peekDecorView();
        if (viewPeekDecorView == null) {
            ds.r("window.peekDecorView() is null: JankStats can only be created with a Window that has a non-null DecorView");
            throw null;
        }
        View rootView = viewPeekDecorView.getRootView();
        Object tag = rootView.getTag(R.id.metricsStateHolder);
        if (tag == null) {
            tag = new tbb();
            rootView.setTag(R.id.metricsStateHolder, tag);
        }
        tbb tbbVar = (tbb) tag;
        boolean z = true;
        if (tbbVar.a == null) {
            tbbVar.a = new ih0((byte) 1);
        }
        int i = Build.VERSION.SDK_INT;
        l97 n97Var = i >= 31 ? new n97(this, viewPeekDecorView, window) : i >= 26 ? new m97(this, viewPeekDecorView, window) : new l97(this, viewPeekDecorView, window);
        this.b = n97Var;
        n97Var.e.getDecorView().post(new j97(z, n97Var));
        this.c = true;
        this.d = 2.0f;
    }

    public final void a(boolean z) {
        if (z != this.c) {
            l97 l97Var = this.b;
            l97Var.e.getDecorView().post(new j97(z, l97Var));
            this.c = z;
        }
    }
}
