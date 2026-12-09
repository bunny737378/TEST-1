package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cmj implements sv5 {
    public static final cmj a;
    private static final i9e descriptor;

    static {
        cmj cmjVar = new cmj();
        a = cmjVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrLikedListPointer", cmjVar, 2);
        zlbVar.l("list", true);
        zlbVar.l("like_added_at", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(fmj.a), rn3.C(ocg.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        hmj hmjVar = null;
        String str = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                hmjVar = (hmj) h13VarC.y(i9eVar, 0, fmj.a, hmjVar);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new emj(i, hmjVar, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        emj emjVar = (emj) obj;
        emjVar.getClass();
        String str = emjVar.b;
        hmj hmjVar = emjVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || hmjVar != null) {
            i13VarC.z(i9eVar, 0, fmj.a, hmjVar);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
