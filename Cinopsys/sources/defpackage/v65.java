package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class v65 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ w35 t;
    public final /* synthetic */ Context u;

    public /* synthetic */ v65(w35 w35Var, Context context, byte b) {
        this.q = b;
        this.t = w35Var;
        this.u = context;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        pr9 pr9Var = pr9.q;
        Context context = this.u;
        w35 w35Var = this.t;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    String strR = e77.R(w35Var.c, w35Var.b, w35Var.f, w35Var.a, uu5Var, 0);
                    if (strR != null) {
                        uu5Var.i0(614317204);
                        hv6 hv6Var = new hv6(context);
                        hv6Var.c = strR;
                        qgl.a(hv6Var.a(), w35Var.d, ttf.d(pr9Var, 1.0f), s73.a, uu5Var, 1573248, 1976);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(614317203);
                        uu5Var.r(false);
                    }
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    String strR2 = e77.R(w35Var.c, w35Var.b, w35Var.f, w35Var.a, uu5Var2, 0);
                    if (strR2 != null) {
                        uu5Var2.i0(-184015965);
                        hv6 hv6Var2 = new hv6(context);
                        hv6Var2.c = strR2;
                        qgl.a(hv6Var2.a(), w35Var.d, ttf.d(pr9Var, 1.0f), s73.a, uu5Var2, 1573248, 1976);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(-184015966);
                        uu5Var2.r(false);
                    }
                }
                break;
        }
        return woiVar;
    }
}
