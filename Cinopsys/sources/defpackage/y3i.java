package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y3i implements sv5 {
    public static final y3i a;
    private static final i9e descriptor;

    static {
        y3i y3iVar = new y3i();
        a = y3iVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktPersonShowCastCredit", y3iVar, 4);
        zlbVar.l("characters", true);
        zlbVar.l("episode_count", true);
        zlbVar.l("series_regular", true);
        zlbVar.l("show", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C((id7) a4i.e[0].getValue()), rn3.C(y47.a), rn3.C(al1.a), fai.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = a4i.e;
        boolean z = true;
        int i = 0;
        List list = null;
        Integer num = null;
        Boolean bool = null;
        hai haiVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                list = (List) h13VarC.y(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list);
                i |= 1;
            } else if (iK == 1) {
                num = (Integer) h13VarC.y(i9eVar, 1, y47.a, num);
                i |= 2;
            } else if (iK == 2) {
                bool = (Boolean) h13VarC.y(i9eVar, 2, al1.a, bool);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                haiVar = (hai) h13VarC.s(i9eVar, 3, fai.a, haiVar);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new a4i(i, list, num, bool, haiVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        a4i a4iVar = (a4i) obj;
        a4iVar.getClass();
        Boolean bool = a4iVar.c;
        Integer num = a4iVar.b;
        List list = a4iVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = a4i.e;
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 1, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 2, al1.a, bool);
        }
        i13VarC.o(i9eVar, 3, fai.a, a4iVar.d);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
