package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d39 implements sv5 {
    public static final d39 a;
    private static final i9e descriptor;

    static {
        d39 d39Var = new d39();
        a = d39Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistRatingEntry", d39Var, 3);
        zlbVar.l("source", true);
        zlbVar.l("value", true);
        zlbVar.l("votes", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(ocg.a), rn3.C(te4.a), rn3.C(y47.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        Double d = null;
        Integer num = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                i |= 1;
            } else if (iK == 1) {
                d = (Double) h13VarC.y(i9eVar, 1, te4.a, d);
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
        return new f39(i, d, num, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        f39 f39Var = (f39) obj;
        f39Var.getClass();
        Integer num = f39Var.c;
        Double d = f39Var.b;
        String str = f39Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 1, te4.a, d);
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
