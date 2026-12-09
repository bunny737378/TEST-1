package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v89 implements sv5 {
    public static final v89 a;
    private static final i9e descriptor;

    static {
        v89 v89Var = new v89();
        a = v89Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistWatchedWriteResponse", v89Var, 3);
        zlbVar.l("updated", true);
        zlbVar.l("not_found", true);
        zlbVar.l("errors", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(n99.a), rn3.C(ga9.a), rn3.C((id7) x89.d[2].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = x89.d;
        boolean z = true;
        int i = 0;
        p99 p99Var = null;
        ia9 ia9Var = null;
        List list = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                p99Var = (p99) h13VarC.y(i9eVar, 0, n99.a, p99Var);
                i |= 1;
            } else if (iK == 1) {
                ia9Var = (ia9) h13VarC.y(i9eVar, 1, ga9.a, ia9Var);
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
        return new x89(i, p99Var, ia9Var, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        x89 x89Var = (x89) obj;
        x89Var.getClass();
        List list = x89Var.c;
        ia9 ia9Var = x89Var.b;
        p99 p99Var = x89Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = x89.d;
        if (i13VarC.f(i9eVar) || p99Var != null) {
            i13VarC.z(i9eVar, 0, n99.a, p99Var);
        }
        if (i13VarC.f(i9eVar) || ia9Var != null) {
            i13VarC.z(i9eVar, 1, ga9.a, ia9Var);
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
