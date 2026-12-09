package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mwe implements sv5 {
    public static final mwe a;
    private static final i9e descriptor;

    static {
        mwe mweVar = new mwe();
        a = mweVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.ui.navigation.ShowDetailKey", mweVar, 3);
        zlbVar.l("backendId", false);
        zlbVar.l("isAnime", true);
        zlbVar.l("progressSheetOnly", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        al1 al1Var = al1.a;
        return new id7[]{ocg.a, rn3.C(al1Var), al1Var};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        boolean z2 = false;
        String strO = null;
        Boolean bool = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                strO = h13VarC.o(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                bool = (Boolean) h13VarC.y(i9eVar, 1, al1.a, bool);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                z2 = h13VarC.z(i9eVar, 2);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new owe(i, strO, bool, z2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        owe oweVar = (owe) obj;
        oweVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str = oweVar.a;
        boolean z = oweVar.c;
        Boolean bool = oweVar.b;
        i13VarC.w(i9eVar, 0, str);
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 1, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || z) {
            i13VarC.n(i9eVar, 2, z);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
