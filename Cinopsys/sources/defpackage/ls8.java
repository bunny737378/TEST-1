package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ls8 implements sv5 {
    public static final ls8 a;
    private static final i9e descriptor;

    static {
        ls8 ls8Var = new ls8();
        a = ls8Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistFollowingActivityPage", ls8Var, 3);
        zlbVar.l("items", true);
        zlbVar.l("pagination", true);
        zlbVar.l("retention_days", true);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{ns8.d[0].getValue(), rn3.C(os8.a), rn3.C(y47.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = ns8.d;
        boolean z = true;
        int i = 0;
        List list = null;
        qs8 qs8Var = null;
        Integer num = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                list = (List) h13VarC.s(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list);
                i |= 1;
            } else if (iK == 1) {
                qs8Var = (qs8) h13VarC.y(i9eVar, 1, os8.a, qs8Var);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                num = (Integer) h13VarC.y(i9eVar, 2, y47.a, num);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new ns8(i, list, qs8Var, num);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ns8 ns8Var = (ns8) obj;
        ns8Var.getClass();
        Integer num = ns8Var.c;
        qs8 qs8Var = ns8Var.b;
        List list = ns8Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = ns8.d;
        if (i13VarC.f(i9eVar) || !e77.i(list, mp4.q)) {
            i13VarC.o(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || qs8Var != null) {
            i13VarC.z(i9eVar, 1, os8.a, qs8Var);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 2, y47.a, num);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
