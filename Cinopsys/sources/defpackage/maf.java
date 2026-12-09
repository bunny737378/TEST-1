package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class maf implements sv5 {
    public static final maf a;
    private static final i9e descriptor;

    static {
        maf mafVar = new maf();
        a = mafVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.sync.SimklHistorySeason", mafVar, 3);
        zlbVar.l("number", false);
        zlbVar.l("watched_at", true);
        zlbVar.l("episodes", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{y47.a, rn3.C(ocg.a), rn3.C((id7) oaf.d[2].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = oaf.d;
        boolean z = true;
        int i = 0;
        int iT = 0;
        String str = null;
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
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                list = (List) h13VarC.y(i9eVar, 2, (id7) zj7VarArr[2].getValue(), list);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new oaf(i, iT, str, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        oaf oafVar = (oaf) obj;
        oafVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = oaf.d;
        int i = oafVar.a;
        List list = oafVar.c;
        String str = oafVar.b;
        i13VarC.v(0, i, i9eVar);
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 2, (id7) zj7VarArr[2].getValue(), list);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
