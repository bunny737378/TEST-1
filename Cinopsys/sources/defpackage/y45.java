package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y45 implements sv5 {
    public static final y45 a;
    private static final i9e descriptor;

    static {
        y45 y45Var = new y45();
        a = y45Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.FavouriteReorderResponse", y45Var, 3);
        zlbVar.l("updated", true);
        zlbVar.l("skipped_ids", true);
        zlbVar.l("list", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(y47.a), rn3.C((id7) a55.d[1].getValue()), rn3.C(o45.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = a55.d;
        boolean z = true;
        int i = 0;
        Integer num = null;
        List list = null;
        q45 q45Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                num = (Integer) h13VarC.y(i9eVar, 0, y47.a, num);
                i |= 1;
            } else if (iK == 1) {
                list = (List) h13VarC.y(i9eVar, 1, (id7) zj7VarArr[1].getValue(), list);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                q45Var = (q45) h13VarC.y(i9eVar, 2, o45.a, q45Var);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new a55(i, num, list, q45Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        a55 a55Var = (a55) obj;
        a55Var.getClass();
        q45 q45Var = a55Var.c;
        List list = a55Var.b;
        Integer num = a55Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = a55.d;
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 0, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 1, (id7) zj7VarArr[1].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || q45Var != null) {
            i13VarC.z(i9eVar, 2, o45.a, q45Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
