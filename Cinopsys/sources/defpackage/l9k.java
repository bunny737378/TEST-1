package defpackage;

import android.view.View;
import android.view.WindowInsetsAnimation;

/* JADX INFO: loaded from: classes.dex */
public final class l9k extends m9k {
    public final WindowInsetsAnimation e;

    public l9k(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static u27 e(WindowInsetsAnimation.Bounds bounds) {
        return u27.c(bounds.getUpperBound());
    }

    public static u27 f(WindowInsetsAnimation.Bounds bounds) {
        return u27.c(bounds.getLowerBound());
    }

    public static void g(View view, p42 p42Var) {
        view.setWindowInsetsAnimationCallback(p42Var != null ? new k9k(p42Var) : null);
    }

    @Override // defpackage.m9k
    public final long a() {
        return this.e.getDurationMillis();
    }

    @Override // defpackage.m9k
    public final float b() {
        return this.e.getInterpolatedFraction();
    }

    @Override // defpackage.m9k
    public final int c() {
        return this.e.getTypeMask();
    }

    @Override // defpackage.m9k
    public final void d(float f) {
        this.e.setFraction(f);
    }
}
