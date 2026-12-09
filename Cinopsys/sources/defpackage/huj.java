package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class huj implements sv5 {
    public static final huj a;
    private static final i9e descriptor;

    static {
        huj hujVar = new huj();
        a = hujVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrPlanUsage", hujVar, 2);
        zlbVar.l("plan", true);
        zlbVar.l("features", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(ocg.a), rn3.C((id7) juj.c[1].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = juj.c;
        boolean z = true;
        int i = 0;
        String str = null;
        List list = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                list = (List) h13VarC.y(i9eVar, 1, (id7) zj7VarArr[1].getValue(), list);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new juj(i, str, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        juj jujVar = (juj) obj;
        jujVar.getClass();
        List list = jujVar.b;
        String str = jujVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = juj.c;
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 1, (id7) zj7VarArr[1].getValue(), list);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
