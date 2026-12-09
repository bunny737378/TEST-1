package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g89 implements sv5 {
    public static final g89 a;
    private static final i9e descriptor;

    static {
        g89 g89Var = new g89();
        a = g89Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistWatchedEpisode", g89Var, 6);
        zlbVar.l("last_watched_at", true);
        zlbVar.l("watched_at", true);
        zlbVar.l("collected_at", true);
        zlbVar.l("play_id", true);
        zlbVar.l("plays", true);
        zlbVar.l("episode", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(hg8.a), rn3.C(y47.a), rn3.C(ur8.a)};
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
        Long l = null;
        Integer num = null;
        wr8 wr8Var = null;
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
                    l = (Long) h13VarC.y(i9eVar, 3, hg8.a, l);
                    i |= 8;
                    break;
                case 4:
                    num = (Integer) h13VarC.y(i9eVar, 4, y47.a, num);
                    i |= 16;
                    break;
                case 5:
                    wr8Var = (wr8) h13VarC.y(i9eVar, 5, ur8.a, wr8Var);
                    i |= 32;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new i89(i, str, str2, str3, l, num, wr8Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        i89 i89Var = (i89) obj;
        i89Var.getClass();
        wr8 wr8Var = i89Var.f;
        Integer num = i89Var.e;
        Long l = i89Var.d;
        String str = i89Var.c;
        String str2 = i89Var.b;
        String str3 = i89Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 3, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 4, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || wr8Var != null) {
            i13VarC.z(i9eVar, 5, ur8.a, wr8Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
