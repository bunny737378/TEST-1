package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y6d implements sv5 {
    public static final y6d a;
    private static final i9e descriptor;

    static {
        y6d y6dVar = new y6d();
        a = y6dVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.ReorderListItemsResponse", y6dVar, 2);
        zlbVar.l("updated", true);
        zlbVar.l("skipped_ids", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(y47.a), rn3.C((id7) a7d.c[1].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = a7d.c;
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
        return new a7d(i, num, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        a7d a7dVar = (a7d) obj;
        a7dVar.getClass();
        List list = a7dVar.b;
        Integer num = a7dVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = a7d.c;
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
