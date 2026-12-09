package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l3i implements sv5 {
    public static final l3i a;
    private static final i9e descriptor;

    static {
        l3i l3iVar = new l3i();
        a = l3iVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktPersonMovieCastCredit", l3iVar, 2);
        zlbVar.l("characters", true);
        zlbVar.l("movie", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C((id7) n3i.c[0].getValue()), j1i.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = n3i.c;
        boolean z = true;
        int i = 0;
        List list = null;
        l1i l1iVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                list = (List) h13VarC.y(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                l1iVar = (l1i) h13VarC.s(i9eVar, 1, j1i.a, l1iVar);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new n3i(i, list, l1iVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        n3i n3iVar = (n3i) obj;
        n3iVar.getClass();
        List list = n3iVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = n3i.c;
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list);
        }
        i13VarC.o(i9eVar, 1, j1i.a, n3iVar.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
