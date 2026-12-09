package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b99 implements sv5 {
    public static final b99 a;
    private static final i9e descriptor;

    static {
        b99 b99Var = new b99();
        a = b99Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistWatchlistResponse", b99Var, 3);
        zlbVar.l("movies", true);
        zlbVar.l("shows", true);
        zlbVar.l("pagination", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = d99.d;
        return new id7[]{rn3.C((id7) zj7VarArr[0].getValue()), rn3.C((id7) zj7VarArr[1].getValue()), rn3.C(by8.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = d99.d;
        boolean z = true;
        int i = 0;
        List list = null;
        List list2 = null;
        dy8 dy8Var = null;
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
                dy8Var = (dy8) h13VarC.y(i9eVar, 2, by8.a, dy8Var);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new d99(i, list, list2, dy8Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        d99 d99Var = (d99) obj;
        d99Var.getClass();
        dy8 dy8Var = d99Var.c;
        List list = d99Var.b;
        List list2 = d99Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = d99.d;
        if (i13VarC.f(i9eVar) || list2 != null) {
            i13VarC.z(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list2);
        }
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 1, (id7) zj7VarArr[1].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || dy8Var != null) {
            i13VarC.z(i9eVar, 2, by8.a, dy8Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
