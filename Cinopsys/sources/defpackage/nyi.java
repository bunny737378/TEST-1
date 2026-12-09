package defpackage;

import java.net.URL;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class nyi implements sv5 {
    public static final nyi a;
    private static final i9e descriptor;

    static {
        nyi nyiVar = new nyi();
        a = nyiVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.properties.VideoUrls", nyiVar, 6);
        zlbVar.l("width", false);
        zlbVar.l("height", false);
        zlbVar.l("url", false);
        zlbVar.l("checksum", true);
        zlbVar.l("url_low_res", true);
        zlbVar.l("checksum_low_res", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        qli qliVar = qli.a;
        s92 s92Var = s92.a;
        id7 id7VarC = rn3.C(s92Var);
        id7 id7VarC2 = rn3.C(qliVar);
        id7 id7VarC3 = rn3.C(s92Var);
        hli hliVar = hli.a;
        return new id7[]{hliVar, hliVar, qliVar, id7VarC, id7VarC2, id7VarC3};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        dli dliVar = null;
        dli dliVar2 = null;
        URL url = null;
        w92 w92Var = null;
        URL url2 = null;
        w92 w92Var2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    dliVar = (dli) h13VarC.s(i9eVar, 0, hli.a, dliVar);
                    i |= 1;
                    break;
                case 1:
                    dliVar2 = (dli) h13VarC.s(i9eVar, 1, hli.a, dliVar2);
                    i |= 2;
                    break;
                case 2:
                    url = (URL) h13VarC.s(i9eVar, 2, qli.a, url);
                    i |= 4;
                    break;
                case 3:
                    w92Var = (w92) h13VarC.y(i9eVar, 3, s92.a, w92Var);
                    i |= 8;
                    break;
                case 4:
                    url2 = (URL) h13VarC.y(i9eVar, 4, qli.a, url2);
                    i |= 16;
                    break;
                case 5:
                    w92Var2 = (w92) h13VarC.y(i9eVar, 5, s92.a, w92Var2);
                    i |= 32;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new pyi(i, dliVar, dliVar2, url, w92Var, url2, w92Var2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        pyi pyiVar = (pyi) obj;
        pyiVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        hli hliVar = hli.a;
        int i = pyiVar.a;
        w92 w92Var = pyiVar.f;
        URL url = pyiVar.e;
        w92 w92Var2 = pyiVar.d;
        i13VarC.o(i9eVar, 0, hliVar, new dli(i));
        i13VarC.o(i9eVar, 1, hliVar, new dli(pyiVar.b));
        qli qliVar = qli.a;
        i13VarC.o(i9eVar, 2, qliVar, pyiVar.c);
        if (i13VarC.f(i9eVar) || w92Var2 != null) {
            i13VarC.z(i9eVar, 3, s92.a, w92Var2);
        }
        if (i13VarC.f(i9eVar) || url != null) {
            i13VarC.z(i9eVar, 4, qliVar, url);
        }
        if (i13VarC.f(i9eVar) || w92Var != null) {
            i13VarC.z(i9eVar, 5, s92.a, w92Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
