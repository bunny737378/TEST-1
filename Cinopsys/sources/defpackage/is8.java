package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class is8 implements sv5 {
    public static final is8 a;
    private static final i9e descriptor;

    static {
        is8 is8Var = new is8();
        a = is8Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistFollowingActivityItem", is8Var, 7);
        zlbVar.l("id", true);
        zlbVar.l("category", true);
        zlbVar.l("item_type", true);
        zlbVar.l("activity_at", true);
        zlbVar.l("rating", true);
        zlbVar.l("user", true);
        zlbVar.l("target", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(te4.a), rn3.C(ds8.a), rn3.C(rs8.a)};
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
        fs8 fs8Var = null;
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
                    fs8Var = (fs8) h13VarC.y(i9eVar, 5, ds8.a, fs8Var);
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
        return new ks8(i, str, str2, str3, str4, d, fs8Var, ts8Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ks8 ks8Var = (ks8) obj;
        ks8Var.getClass();
        ts8 ts8Var = ks8Var.g;
        fs8 fs8Var = ks8Var.f;
        Double d = ks8Var.e;
        String str = ks8Var.d;
        String str2 = ks8Var.c;
        String str3 = ks8Var.b;
        String str4 = ks8Var.a;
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
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 4, te4.a, d);
        }
        if (i13VarC.f(i9eVar) || fs8Var != null) {
            i13VarC.z(i9eVar, 5, ds8.a, fs8Var);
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
