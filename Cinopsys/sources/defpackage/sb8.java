package defpackage;

import android.content.Context;
import android.content.ContextWrapper;

/* JADX INFO: loaded from: classes.dex */
public abstract class sb8 {
    public static final z13 a = new z13(new d2(jn4.i, (byte) 9));

    public static d6a a(uu5 uu5Var) {
        d6a d6aVar = (d6a) uu5Var.k(a);
        if (d6aVar == null) {
            uu5Var.i0(950835668);
            Object baseContext = (Context) uu5Var.k(st.b);
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    baseContext = null;
                    break;
                }
                if (baseContext instanceof d6a) {
                    break;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            d6aVar = (d6a) baseContext;
        } else {
            uu5Var.i0(950834211);
        }
        uu5Var.r(false);
        return d6aVar;
    }
}
