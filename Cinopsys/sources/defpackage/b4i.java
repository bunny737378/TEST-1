package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b4i implements sv5 {
    public static final b4i a;
    private static final i9e descriptor;

    static {
        b4i b4iVar = new b4i();
        a = b4iVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktPersonShowCredits", b4iVar, 2);
        zlbVar.l("cast", true);
        zlbVar.l("crew", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C((id7) d4i.c[0].getValue()), rn3.C(h4i.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = d4i.c;
        boolean z = true;
        int i = 0;
        List list = null;
        j4i j4iVar = null;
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
                j4iVar = (j4i) h13VarC.y(i9eVar, 1, h4i.a, j4iVar);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new d4i(i, list, j4iVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        d4i d4iVar = (d4i) obj;
        d4iVar.getClass();
        j4i j4iVar = d4iVar.b;
        List list = d4iVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = d4i.c;
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || j4iVar != null) {
            i13VarC.z(i9eVar, 1, h4i.a, j4iVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
