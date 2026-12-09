package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f9f implements sv5 {
    public static final f9f a;
    private static final i9e descriptor;

    static {
        f9f f9fVar = new f9f();
        a = f9fVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.sync.SimklEditMemosResponse", f9fVar, 2);
        zlbVar.l("not_found", true);
        zlbVar.l("errors", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(lrf.a), rn3.C((id7) h9f.c[1].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = h9f.c;
        boolean z = true;
        int i = 0;
        nrf nrfVar = null;
        List list = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                nrfVar = (nrf) h13VarC.y(i9eVar, 0, lrf.a, nrfVar);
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
        return new h9f(i, nrfVar, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        h9f h9fVar = (h9f) obj;
        h9fVar.getClass();
        List list = h9fVar.b;
        nrf nrfVar = h9fVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = h9f.c;
        if (i13VarC.f(i9eVar) || nrfVar != null) {
            i13VarC.z(i9eVar, 0, lrf.a, nrfVar);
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
