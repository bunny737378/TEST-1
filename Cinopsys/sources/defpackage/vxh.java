package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vxh implements sv5 {
    public static final vxh a;
    private static final i9e descriptor;

    static {
        vxh vxhVar = new vxh();
        a = vxhVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktFollowResponse", vxhVar, 2);
        zlbVar.l("approved_at", true);
        zlbVar.l("user", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(ocg.a), mei.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        oei oeiVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                oeiVar = (oei) h13VarC.s(i9eVar, 1, mei.a, oeiVar);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new xxh(i, str, oeiVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        xxh xxhVar = (xxh) obj;
        xxhVar.getClass();
        String str = xxhVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str);
        }
        i13VarC.o(i9eVar, 1, mei.a, xxhVar.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
