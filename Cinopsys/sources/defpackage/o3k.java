package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o3k implements sv5 {
    public static final o3k a;
    private static final i9e descriptor;

    static {
        o3k o3kVar = new o3k();
        a = o3kVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrTracklogsRemoved", o3kVar, 2);
        zlbVar.l("deleted", true);
        zlbVar.l("not_found", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(y47.a), rn3.C((id7) q3k.c[1].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = q3k.c;
        boolean z = true;
        int i = 0;
        Integer num = null;
        List list = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                num = (Integer) h13VarC.y(i9eVar, 0, y47.a, num);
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
        return new q3k(i, num, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        q3k q3kVar = (q3k) obj;
        q3kVar.getClass();
        List list = q3kVar.b;
        Integer num = q3kVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = q3k.c;
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 0, y47.a, num);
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
