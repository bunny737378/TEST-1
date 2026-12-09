package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f95 implements sv5 {
    public static final f95 a;
    private static final i9e descriptor;

    static {
        f95 f95Var = new f95();
        a = f95Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.domain.festive.FestiveFlybyConfig", f95Var, 2);
        zlbVar.l("art", true);
        zlbVar.l("days", true);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{ocg.a, h95.c[1].getValue()};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = h95.c;
        boolean z = true;
        int i = 0;
        String strO = null;
        List list = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                strO = h13VarC.o(i9eVar, 0);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                list = (List) h13VarC.s(i9eVar, 1, (id7) zj7VarArr[1].getValue(), list);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new h95(i, strO, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        h95 h95Var = (h95) obj;
        h95Var.getClass();
        List list = h95Var.b;
        String str = h95Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = h95.c;
        if (i13VarC.f(i9eVar) || !e77.i(str, "")) {
            i13VarC.w(i9eVar, 0, str);
        }
        if (i13VarC.f(i9eVar) || !e77.i(list, mp4.q)) {
            i13VarC.o(i9eVar, 1, (id7) zj7VarArr[1].getValue(), list);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
