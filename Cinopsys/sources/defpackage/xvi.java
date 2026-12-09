package defpackage;

import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes2.dex */
public final class xvi extends Animatable2.AnimationCallback {
    public final /* synthetic */ et5 a;
    public final /* synthetic */ et5 b;

    public xvi(et5 et5Var, et5 et5Var2) {
        this.a = et5Var;
        this.b = et5Var2;
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationEnd(Drawable drawable) {
        et5 et5Var = this.b;
        if (et5Var != null) {
            et5Var.b();
        }
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationStart(Drawable drawable) {
        et5 et5Var = this.a;
        if (et5Var != null) {
            et5Var.b();
        }
    }
}
