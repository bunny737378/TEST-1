package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ve7 implements sv5 {
    public static final ve7 a;
    private static final i9e descriptor;

    static {
        ve7 ve7Var = new ve7();
        a = ve7Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.klipy.KlipyPage", ve7Var, 3);
        zlbVar.l("data", true);
        zlbVar.l("current_page", true);
        zlbVar.l("has_next", true);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{xe7.d[0].getValue(), y47.a, al1.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = xe7.d;
        boolean z = true;
        int i = 0;
        int iT = 0;
        boolean z2 = false;
        List list = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                list = (List) h13VarC.s(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list);
                i |= 1;
            } else if (iK == 1) {
                iT = h13VarC.t(i9eVar, 1);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                z2 = h13VarC.z(i9eVar, 2);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new xe7(i, iT, list, z2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        xe7 xe7Var = (xe7) obj;
        xe7Var.getClass();
        boolean z = xe7Var.c;
        int i = xe7Var.b;
        List list = xe7Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = xe7.d;
        if (i13VarC.f(i9eVar) || !e77.i(list, mp4.q)) {
            i13VarC.o(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || i != 1) {
            i13VarC.v(1, i, i9eVar);
        }
        if (i13VarC.f(i9eVar) || z) {
            i13VarC.n(i9eVar, 2, z);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
