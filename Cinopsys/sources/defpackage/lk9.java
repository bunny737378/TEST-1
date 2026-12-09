package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public class lk9 {
    public final Context a;
    public final uj9 b;
    public final boolean c;
    public final int d;
    public View e;
    public boolean g;
    public sk9 h;
    public jk9 i;
    public kk9 j;
    public int f = 8388611;
    public final kk9 k = new kk9(this);

    public lk9(Context context, uj9 uj9Var, View view, boolean z, int i, int i2) {
        this.a = context;
        this.b = uj9Var;
        this.e = view;
        this.c = z;
        this.d = i;
    }

    public final jk9 a() {
        jk9 r4gVar = this.i;
        if (r4gVar == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            int iMin = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width);
            Context context2 = this.a;
            if (iMin >= dimensionPixelSize) {
                r4gVar = new p02(context2, this.e, this.d, this.c);
            } else {
                r4gVar = new r4g(context2, this.b, this.e, this.d, this.c);
            }
            r4gVar.l(this.b);
            r4gVar.r(this.k);
            r4gVar.n(this.e);
            r4gVar.f(this.h);
            r4gVar.o(this.g);
            r4gVar.p(this.f);
            this.i = r4gVar;
        }
        return r4gVar;
    }

    public final boolean b() {
        jk9 jk9Var = this.i;
        return jk9Var != null && jk9Var.b();
    }

    public void c() {
        this.i = null;
        kk9 kk9Var = this.j;
        if (kk9Var != null) {
            kk9Var.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        jk9 jk9VarA = a();
        jk9VarA.s(z2);
        if (z) {
            if ((Gravity.getAbsoluteGravity(this.f, this.e.getLayoutDirection()) & 7) == 5) {
                i -= this.e.getWidth();
            }
            jk9VarA.q(i);
            jk9VarA.t(i2);
            int i3 = (int) ((this.a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            jk9VarA.q = new Rect(i - i3, i2 - i3, i + i3, i2 + i3);
        }
        jk9VarA.g();
    }
}
