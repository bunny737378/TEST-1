package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class ys9 implements kgi {
    public static final ys9 b = new ys9();
    public static final lh3 c = new lh3(150);

    @Override // defpackage.kgi
    public final pgi a(pv6 pv6Var) {
        return (Build.VERSION.SDK_INT < 26 || ValueAnimator.areAnimatorsEnabled()) ? c.a(pv6Var) : new wca(pv6Var);
    }
}
