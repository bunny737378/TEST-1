package defpackage;

import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public abstract class r2g {
    public static final float a = ViewConfiguration.getScrollFriction();

    public static final ev3 a(uu5 uu5Var) {
        w04 w04Var = (w04) uu5Var.k(x13.e);
        boolean zD = uu5Var.d(w04Var.b());
        Object objT = uu5Var.T();
        if (zD || objT == a13.a) {
            objT = new ev3(new ehd(w04Var));
            uu5Var.t0(objT);
        }
        return (ev3) objT;
    }
}
