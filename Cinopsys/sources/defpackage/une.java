package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class une implements sv5 {
    public static final une a;
    private static final i9e descriptor;

    static {
        une uneVar = new une();
        a = uneVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.ui.navigation.ShareTitle", uneVar, 2);
        zlbVar.l("facts", false);
        zlbVar.l("item", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{cdh.a, xne.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        edh edhVar = null;
        zne zneVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                edhVar = (edh) h13VarC.s(i9eVar, 0, cdh.a, edhVar);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                zneVar = (zne) h13VarC.s(i9eVar, 1, xne.a, zneVar);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new wne(i, edhVar, zneVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        wne wneVar = (wne) obj;
        wneVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.o(i9eVar, 0, cdh.a, wneVar.a);
        i13VarC.o(i9eVar, 1, xne.a, wneVar.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
