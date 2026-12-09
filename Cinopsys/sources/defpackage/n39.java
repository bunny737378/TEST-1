package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n39 implements sv5 {
    public static final n39 a;
    private static final i9e descriptor;

    static {
        n39 n39Var = new n39();
        a = n39Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistRatingsWriteResponse", n39Var, 2);
        zlbVar.l("updated", true);
        zlbVar.l("errors", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(n99.a), rn3.C((id7) p39.c[1].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = p39.c;
        boolean z = true;
        int i = 0;
        p99 p99Var = null;
        List list = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                p99Var = (p99) h13VarC.y(i9eVar, 0, n99.a, p99Var);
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
        return new p39(i, p99Var, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        p39 p39Var = (p39) obj;
        p39Var.getClass();
        List list = p39Var.b;
        p99 p99Var = p39Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = p39.c;
        if (i13VarC.f(i9eVar) || p99Var != null) {
            i13VarC.z(i9eVar, 0, n99.a, p99Var);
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
