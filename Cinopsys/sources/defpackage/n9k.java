package defpackage;

import android.os.Build;
import android.view.View;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public final class n9k {
    public m9k a;

    public n9k(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new l9k(j9k.b(i, interpolator, j));
        } else {
            this.a = new i9k(i, interpolator, j);
        }
    }

    public static void a(View view, p42 p42Var) {
        if (Build.VERSION.SDK_INT >= 30) {
            l9k.g(view, p42Var);
        } else {
            i9k.j(view, p42Var);
        }
    }
}
