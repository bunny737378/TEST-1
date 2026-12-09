package defpackage;

import java.net.URL;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ew6 implements sv5 {
    public static final ew6 a;
    private static final i9e descriptor;

    static {
        ew6 ew6Var = new ew6();
        a = ew6Var;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.properties.ImageUrls", ew6Var, 5);
        zlbVar.l("original", false);
        zlbVar.l("webp", false);
        zlbVar.l("webp_low_res", false);
        zlbVar.l("width", false);
        zlbVar.l("height", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        qli qliVar = qli.a;
        hli hliVar = hli.a;
        return new id7[]{qliVar, qliVar, qliVar, hliVar, hliVar};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        URL url = null;
        URL url2 = null;
        URL url3 = null;
        dli dliVar = null;
        dli dliVar2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                url = (URL) h13VarC.s(i9eVar, 0, qli.a, url);
                i |= 1;
            } else if (iK == 1) {
                url2 = (URL) h13VarC.s(i9eVar, 1, qli.a, url2);
                i |= 2;
            } else if (iK == 2) {
                url3 = (URL) h13VarC.s(i9eVar, 2, qli.a, url3);
                i |= 4;
            } else if (iK == 3) {
                dliVar = (dli) h13VarC.s(i9eVar, 3, hli.a, dliVar);
                i |= 8;
            } else {
                if (iK != 4) {
                    qp3.d(iK);
                    return null;
                }
                dliVar2 = (dli) h13VarC.s(i9eVar, 4, hli.a, dliVar2);
                i |= 16;
            }
        }
        h13VarC.a(i9eVar);
        return new gw6(i, url, url2, url3, dliVar, dliVar2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        gw6 gw6Var = (gw6) obj;
        gw6Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        qli qliVar = qli.a;
        i13VarC.o(i9eVar, 0, qliVar, gw6Var.a);
        i13VarC.o(i9eVar, 1, qliVar, gw6Var.b);
        i13VarC.o(i9eVar, 2, qliVar, gw6Var.c);
        hli hliVar = hli.a;
        i13VarC.o(i9eVar, 3, hliVar, new dli(gw6Var.d));
        i13VarC.o(i9eVar, 4, hliVar, new dli(gw6Var.e));
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
