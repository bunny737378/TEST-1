package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public abstract class u9g {
    public static final zk4 a = new zk4(new w9e((byte) 15), (byte) 1);

    public static final void a(final View view, boolean z, s9g s9gVar, uu5 uu5Var, int i) {
        s9gVar.getClass();
        uu5Var.k0(628450035);
        int i2 = (uu5Var.i(view) ? 4 : 2) | i | (uu5Var.h(z) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            Boolean bool = (Boolean) s9gVar.b.getValue();
            final boolean zBooleanValue = bool != null ? bool.booleanValue() : z;
            boolean zI = uu5Var.i(view) | uu5Var.h(zBooleanValue);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                objT = new et5() { // from class: t9g
                    @Override // defpackage.et5
                    public final Object b() {
                        ick jakVar;
                        View view2 = view;
                        Context context = view2.getContext();
                        context.getClass();
                        Window window = ((Activity) context).getWindow();
                        vgl vglVar = new vgl(view2);
                        int i3 = Build.VERSION.SDK_INT;
                        if (i3 >= 35) {
                            jakVar = new lak(window, vglVar);
                        } else if (i3 >= 30) {
                            jakVar = new kak(window, vglVar);
                        } else {
                            jakVar = i3 >= 26 ? new jak(window, vglVar) : new iak(window, vglVar);
                        }
                        jakVar.w0(zBooleanValue);
                        return woi.a;
                    }
                };
                uu5Var.t0(objT);
            }
            jn4.p((et5) objT, uu5Var);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new wz5(view, z, s9gVar, i);
        }
    }
}
