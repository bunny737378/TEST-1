package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class g9k extends AnimatorListenerAdapter {
    public final /* synthetic */ n9k a;
    public final /* synthetic */ View b;

    public g9k(n9k n9kVar, View view) {
        this.a = n9kVar;
        this.b = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        n9k n9kVar = this.a;
        n9kVar.a.d(1.0f);
        i9k.e(n9kVar, this.b);
    }
}
