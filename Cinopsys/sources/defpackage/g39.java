package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g39 implements sv5 {
    public static final g39 a;
    private static final i9e descriptor;

    static {
        g39 g39Var = new g39();
        a = g39Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistRatingRow", g39Var, 7);
        zlbVar.l("id", true);
        zlbVar.l("item_type", true);
        zlbVar.l("rated_at", true);
        zlbVar.l("rated_date", true);
        zlbVar.l("rating", true);
        zlbVar.l("rating_precise", true);
        zlbVar.l("target", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        id7 id7VarC2 = rn3.C(ocgVar);
        id7 id7VarC3 = rn3.C(ocgVar);
        id7 id7VarC4 = rn3.C(ocgVar);
        te4 te4Var = te4.a;
        return new id7[]{id7VarC, id7VarC2, id7VarC3, id7VarC4, rn3.C(te4Var), rn3.C(te4Var), rn3.C(rs8.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        Double d = null;
        Double d2 = null;
        ts8 ts8Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                    i |= 1;
                    break;
                case 1:
                    str2 = (String) h13VarC.y(i9eVar, 1, ocg.a, str2);
                    i |= 2;
                    break;
                case 2:
                    str3 = (String) h13VarC.y(i9eVar, 2, ocg.a, str3);
                    i |= 4;
                    break;
                case 3:
                    str4 = (String) h13VarC.y(i9eVar, 3, ocg.a, str4);
                    i |= 8;
                    break;
                case 4:
                    d = (Double) h13VarC.y(i9eVar, 4, te4.a, d);
                    i |= 16;
                    break;
                case 5:
                    d2 = (Double) h13VarC.y(i9eVar, 5, te4.a, d2);
                    i |= 32;
                    break;
                case 6:
                    ts8Var = (ts8) h13VarC.y(i9eVar, 6, rs8.a, ts8Var);
                    i |= 64;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new i39(i, str, str2, str3, str4, d, d2, ts8Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        i39 i39Var = (i39) obj;
        i39Var.getClass();
        ts8 ts8Var = i39Var.g;
        Double d = i39Var.f;
        Double d2 = i39Var.e;
        String str = i39Var.d;
        String str2 = i39Var.c;
        String str3 = i39Var.b;
        String str4 = i39Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || d2 != null) {
            i13VarC.z(i9eVar, 4, te4.a, d2);
        }
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 5, te4.a, d);
        }
        if (i13VarC.f(i9eVar) || ts8Var != null) {
            i13VarC.z(i9eVar, 6, rs8.a, ts8Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
