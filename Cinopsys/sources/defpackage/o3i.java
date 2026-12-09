package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o3i implements sv5 {
    public static final o3i a;
    private static final i9e descriptor;

    static {
        o3i o3iVar = new o3i();
        a = o3iVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktPersonMovieCredits", o3iVar, 2);
        zlbVar.l("cast", true);
        zlbVar.l("crew", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C((id7) q3i.c[0].getValue()), rn3.C(v3i.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = q3i.c;
        boolean z = true;
        int i = 0;
        List list = null;
        x3i x3iVar = null;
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
                x3iVar = (x3i) h13VarC.y(i9eVar, 1, v3i.a, x3iVar);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new q3i(i, list, x3iVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        q3i q3iVar = (q3i) obj;
        q3iVar.getClass();
        x3i x3iVar = q3iVar.b;
        List list = q3iVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = q3i.c;
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || x3iVar != null) {
            i13VarC.z(i9eVar, 1, v3i.a, x3iVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
