package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* JADX INFO: loaded from: classes2.dex */
public final class f9k implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ n9k a;
    public final /* synthetic */ hak b;
    public final /* synthetic */ hak c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public f9k(n9k n9kVar, hak hakVar, hak hakVar2, int i, View view) {
        this.a = n9kVar;
        this.b = hakVar;
        this.c = hakVar2;
        this.d = i;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        v9k p9kVar;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        n9k n9kVar = this.a;
        m9k m9kVar = n9kVar.a;
        m9kVar.d(animatedFraction);
        float fB = m9kVar.b();
        PathInterpolator pathInterpolator = i9k.e;
        int i = Build.VERSION.SDK_INT;
        hak hakVar = this.b;
        if (i >= 36) {
            p9kVar = new u9k(hakVar);
        } else if (i >= 35) {
            p9kVar = new t9k(hakVar);
        } else if (i >= 34) {
            p9kVar = new s9k(hakVar);
        } else if (i >= 31) {
            p9kVar = new r9k(hakVar);
        } else if (i >= 30) {
            p9kVar = new q9k(hakVar);
        } else {
            p9kVar = i >= 29 ? new p9k(hakVar) : new o9k(hakVar);
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            eak eakVar = hakVar.a;
            if (i3 == 0) {
                p9kVar.d(i2, eakVar.i(i2));
            } else {
                u27 u27VarI = eakVar.i(i2);
                u27 u27VarI2 = this.c.a.i(i2);
                float f = 1.0f - fB;
                p9kVar.d(i2, hak.a(u27VarI, (int) (((double) ((u27VarI.a - u27VarI2.a) * f)) + 0.5d), (int) (((double) ((u27VarI.b - u27VarI2.b) * f)) + 0.5d), (int) (((double) ((u27VarI.c - u27VarI2.c) * f)) + 0.5d), (int) (((double) ((u27VarI.d - u27VarI2.d) * f)) + 0.5d)));
            }
        }
        i9k.g(this.e, p9kVar.b(), Collections.singletonList(n9kVar));
    }
}
