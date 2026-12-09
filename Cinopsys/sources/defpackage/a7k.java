package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a7k implements sv5 {
    public static final a7k a;
    private static final i9e descriptor;

    static {
        a7k a7kVar = new a7k();
        a = a7kVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrWriteSeason", a7kVar, 5);
        zlbVar.l("number", false);
        zlbVar.l("status", true);
        zlbVar.l("rating", true);
        zlbVar.l("rated_at", true);
        zlbVar.l("episodes", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = c7k.f;
        ocg ocgVar = ocg.a;
        return new id7[]{y47.a, rn3.C(ocgVar), rn3.C(te4.a), rn3.C(ocgVar), rn3.C((id7) zj7VarArr[4].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = c7k.f;
        boolean z = true;
        int i = 0;
        int iT = 0;
        Double d = null;
        String str = null;
        String str2 = null;
        List list = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                iT = h13VarC.t(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                i |= 2;
            } else if (iK == 2) {
                d = (Double) h13VarC.y(i9eVar, 2, te4.a, d);
                i |= 4;
            } else if (iK == 3) {
                str2 = (String) h13VarC.y(i9eVar, 3, ocg.a, str2);
                i |= 8;
            } else {
                if (iK != 4) {
                    qp3.d(iK);
                    return null;
                }
                list = (List) h13VarC.y(i9eVar, 4, (id7) zj7VarArr[4].getValue(), list);
                i |= 16;
            }
        }
        h13VarC.a(i9eVar);
        return new c7k(i, iT, d, str, str2, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        c7k c7kVar = (c7k) obj;
        c7kVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = c7k.f;
        int i = c7kVar.a;
        List list = c7kVar.e;
        String str = c7kVar.d;
        Double d = c7kVar.c;
        String str2 = c7kVar.b;
        i13VarC.v(0, i, i9eVar);
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 2, te4.a, d);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 4, (id7) zj7VarArr[4].getValue(), list);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
