package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l79 implements sv5 {
    public static final l79 a;
    private static final i9e descriptor;

    static {
        l79 l79Var = new l79();
        a = l79Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistUserHistoryPage", l79Var, 2);
        zlbVar.l("items", true);
        zlbVar.l("pagination", true);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{n79.c[0].getValue(), rn3.C(by8.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = n79.c;
        boolean z = true;
        int i = 0;
        List list = null;
        dy8 dy8Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                list = (List) h13VarC.s(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                dy8Var = (dy8) h13VarC.y(i9eVar, 1, by8.a, dy8Var);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new n79(i, list, dy8Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        n79 n79Var = (n79) obj;
        n79Var.getClass();
        dy8 dy8Var = n79Var.b;
        List list = n79Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = n79.c;
        if (i13VarC.f(i9eVar) || !e77.i(list, mp4.q)) {
            i13VarC.o(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || dy8Var != null) {
            i13VarC.z(i9eVar, 1, by8.a, dy8Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
