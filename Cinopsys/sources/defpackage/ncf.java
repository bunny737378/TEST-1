package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ncf implements sv5 {
    public static final ncf a;
    private static final i9e descriptor;

    static {
        ncf ncfVar = new ncf();
        a = ncfVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.sync.SimklListMovie", ncfVar, 10);
        zlbVar.l("last_watched_at", true);
        zlbVar.l("status", true);
        zlbVar.l("user_rating", true);
        zlbVar.l("user_rated_at", true);
        zlbVar.l("added_to_watchlist_at", true);
        zlbVar.l("is_rewatch", true);
        zlbVar.l("rewatch_status", true);
        zlbVar.l("rewatch_id", true);
        zlbVar.l("movie", true);
        zlbVar.l("memo", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(y47.a), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(al1.a), rn3.C(ocgVar), rn3.C(hg8.a), rn3.C(qcf.a), rn3.C(gff.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        iff iffVar = null;
        boolean z = true;
        scf scfVar = null;
        int i = 0;
        String str = null;
        String str2 = null;
        Integer num = null;
        String str3 = null;
        String str4 = null;
        Boolean bool = null;
        String str5 = null;
        Long l = null;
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
                    num = (Integer) h13VarC.y(i9eVar, 2, y47.a, num);
                    i |= 4;
                    break;
                case 3:
                    str3 = (String) h13VarC.y(i9eVar, 3, ocg.a, str3);
                    i |= 8;
                    break;
                case 4:
                    str4 = (String) h13VarC.y(i9eVar, 4, ocg.a, str4);
                    i |= 16;
                    break;
                case 5:
                    bool = (Boolean) h13VarC.y(i9eVar, 5, al1.a, bool);
                    i |= 32;
                    break;
                case 6:
                    str5 = (String) h13VarC.y(i9eVar, 6, ocg.a, str5);
                    i |= 64;
                    break;
                case 7:
                    l = (Long) h13VarC.y(i9eVar, 7, hg8.a, l);
                    i |= 128;
                    break;
                case 8:
                    scfVar = (scf) h13VarC.y(i9eVar, 8, qcf.a, scfVar);
                    i |= 256;
                    break;
                case 9:
                    iffVar = (iff) h13VarC.y(i9eVar, 9, gff.a, iffVar);
                    i |= 512;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new pcf(i, str, str2, num, str3, str4, bool, str5, l, scfVar, iffVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        pcf pcfVar = (pcf) obj;
        pcfVar.getClass();
        iff iffVar = pcfVar.j;
        scf scfVar = pcfVar.i;
        Long l = pcfVar.h;
        String str = pcfVar.g;
        Boolean bool = pcfVar.f;
        String str2 = pcfVar.e;
        String str3 = pcfVar.d;
        Integer num = pcfVar.c;
        String str4 = pcfVar.b;
        String str5 = pcfVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 2, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 5, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 6, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 7, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || scfVar != null) {
            i13VarC.z(i9eVar, 8, qcf.a, scfVar);
        }
        if (i13VarC.f(i9eVar) || iffVar != null) {
            i13VarC.z(i9eVar, 9, gff.a, iffVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
