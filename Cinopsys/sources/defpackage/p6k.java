package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p6k implements sv5 {
    public static final p6k a;
    private static final i9e descriptor;

    static {
        p6k p6kVar = new p6k();
        a = p6kVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrWriteEpisode", p6kVar, 6);
        zlbVar.l("number", false);
        zlbVar.l("status", true);
        zlbVar.l("tracked_at", true);
        zlbVar.l("tracked_at_unknown", true);
        zlbVar.l("rating", true);
        zlbVar.l("rated_at", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{y47.a, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(al1.a), rn3.C(te4.a), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        int iT = 0;
        String str = null;
        String str2 = null;
        Boolean bool = null;
        Double d = null;
        String str3 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    iT = h13VarC.t(i9eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                    i |= 2;
                    break;
                case 2:
                    str2 = (String) h13VarC.y(i9eVar, 2, ocg.a, str2);
                    i |= 4;
                    break;
                case 3:
                    bool = (Boolean) h13VarC.y(i9eVar, 3, al1.a, bool);
                    i |= 8;
                    break;
                case 4:
                    d = (Double) h13VarC.y(i9eVar, 4, te4.a, d);
                    i |= 16;
                    break;
                case 5:
                    str3 = (String) h13VarC.y(i9eVar, 5, ocg.a, str3);
                    i |= 32;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new r6k(i, iT, str, str2, bool, d, str3);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        r6k r6kVar = (r6k) obj;
        r6kVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        int i = r6kVar.a;
        String str = r6kVar.f;
        Double d = r6kVar.e;
        Boolean bool = r6kVar.d;
        String str2 = r6kVar.c;
        String str3 = r6kVar.b;
        i13VarC.v(0, i, i9eVar);
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 3, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 4, te4.a, d);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
