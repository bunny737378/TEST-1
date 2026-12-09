package defpackage;

import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zc3 implements sv5 {
    public static final zc3 a;
    private static final i9e descriptor;

    static {
        zc3 zc3Var = new zc3();
        a = zc3Var;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.CountdownComponent.CountdownStyle", zc3Var, 2);
        zlbVar.l("type", false);
        zlbVar.l("date", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{ocg.a, xs3.c};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String strO = null;
        Date date = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                strO = h13VarC.o(i9eVar, 0);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                date = (Date) h13VarC.s(i9eVar, 1, xs3.c, date);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new bd3(i, strO, date);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        bd3 bd3Var = (bd3) obj;
        bd3Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.w(i9eVar, 0, bd3Var.a);
        i13VarC.o(i9eVar, 1, xs3.c, bd3Var.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
