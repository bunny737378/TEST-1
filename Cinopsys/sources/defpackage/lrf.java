package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lrf implements sv5 {
    public static final lrf a;
    private static final i9e descriptor;

    static {
        lrf lrfVar = new lrf();
        a = lrfVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.sync.SimklWriteNotFound", lrfVar, 3);
        zlbVar.l("shows", true);
        zlbVar.l("movies", true);
        zlbVar.l("episodes", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = nrf.d;
        return new id7[]{rn3.C((id7) zj7VarArr[0].getValue()), rn3.C((id7) zj7VarArr[1].getValue()), rn3.C((id7) zj7VarArr[2].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = nrf.d;
        boolean z = true;
        int i = 0;
        List list = null;
        List list2 = null;
        List list3 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                list = (List) h13VarC.y(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list);
                i |= 1;
            } else if (iK == 1) {
                list2 = (List) h13VarC.y(i9eVar, 1, (id7) zj7VarArr[1].getValue(), list2);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                list3 = (List) h13VarC.y(i9eVar, 2, (id7) zj7VarArr[2].getValue(), list3);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new nrf(i, list, list2, list3);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        nrf nrfVar = (nrf) obj;
        nrfVar.getClass();
        List list = nrfVar.c;
        List list2 = nrfVar.b;
        List list3 = nrfVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = nrf.d;
        if (i13VarC.f(i9eVar) || list3 != null) {
            i13VarC.z(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list3);
        }
        if (i13VarC.f(i9eVar) || list2 != null) {
            i13VarC.z(i9eVar, 1, (id7) zj7VarArr[1].getValue(), list2);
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
