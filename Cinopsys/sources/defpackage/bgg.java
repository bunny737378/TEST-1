package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bgg implements sv5 {
    public static final bgg a;
    private static final i9e descriptor;

    static {
        bgg bggVar = new bgg();
        a = bggVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.ui.navigation.SupportKey", bggVar, 2);
        zlbVar.l("source", true);
        zlbVar.l("isPremiumMode", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{ocg.a, al1.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        boolean z2 = false;
        String strO = null;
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
                z2 = h13VarC.z(i9eVar, 1);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new dgg(i, strO, z2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        dgg dggVar = (dgg) obj;
        dggVar.getClass();
        boolean z = dggVar.b;
        String str = dggVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || !e77.i(str, "settings")) {
            i13VarC.w(i9eVar, 0, str);
        }
        if (i13VarC.f(i9eVar) || z) {
            i13VarC.n(i9eVar, 1, z);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
