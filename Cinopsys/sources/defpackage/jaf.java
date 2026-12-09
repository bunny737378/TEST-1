package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jaf implements sv5 {
    public static final jaf a;
    private static final i9e descriptor;

    static {
        jaf jafVar = new jaf();
        a = jafVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.sync.SimklHistoryMovie", jafVar, 7);
        zlbVar.l("title", true);
        zlbVar.l("ids", false);
        zlbVar.l("watched_at", true);
        zlbVar.l("memo", true);
        zlbVar.l("status", true);
        zlbVar.l("is_rewatch", true);
        zlbVar.l("rewatch_id", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{rn3.C(ocgVar), irf.a, rn3.C(ocgVar), rn3.C(gff.a), rn3.C(ocgVar), rn3.C(al1.a), rn3.C(hg8.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        krf krfVar = null;
        String str2 = null;
        iff iffVar = null;
        String str3 = null;
        Boolean bool = null;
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
                    krfVar = (krf) h13VarC.s(i9eVar, 1, irf.a, krfVar);
                    i |= 2;
                    break;
                case 2:
                    str2 = (String) h13VarC.y(i9eVar, 2, ocg.a, str2);
                    i |= 4;
                    break;
                case 3:
                    iffVar = (iff) h13VarC.y(i9eVar, 3, gff.a, iffVar);
                    i |= 8;
                    break;
                case 4:
                    str3 = (String) h13VarC.y(i9eVar, 4, ocg.a, str3);
                    i |= 16;
                    break;
                case 5:
                    bool = (Boolean) h13VarC.y(i9eVar, 5, al1.a, bool);
                    i |= 32;
                    break;
                case 6:
                    l = (Long) h13VarC.y(i9eVar, 6, hg8.a, l);
                    i |= 64;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new laf(i, str, krfVar, str2, iffVar, str3, bool, l);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        laf lafVar = (laf) obj;
        lafVar.getClass();
        String str = lafVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str);
        }
        irf irfVar = irf.a;
        krf krfVar = lafVar.b;
        Long l = lafVar.g;
        Boolean bool = lafVar.f;
        String str2 = lafVar.e;
        iff iffVar = lafVar.d;
        String str3 = lafVar.c;
        i13VarC.o(i9eVar, 1, irfVar, krfVar);
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || iffVar != null) {
            i13VarC.z(i9eVar, 3, gff.a, iffVar);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 5, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 6, hg8.a, l);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
