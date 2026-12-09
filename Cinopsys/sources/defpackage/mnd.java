package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mnd implements sv5 {
    public static final mnd a;
    private static final i9e descriptor;

    static {
        mnd mndVar = new mnd();
        a = mndVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.ui.navigation.ScaffoldKey", mndVar, 2);
        zlbVar.l("tab", true);
        zlbVar.l("launch", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C((id7) ond.c[0].getValue()), rn3.C(bwg.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = ond.c;
        boolean z = true;
        int i = 0;
        sm1 sm1Var = null;
        dwg dwgVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                sm1Var = (sm1) h13VarC.y(i9eVar, 0, (id7) zj7VarArr[0].getValue(), sm1Var);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                dwgVar = (dwg) h13VarC.y(i9eVar, 1, bwg.a, dwgVar);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new ond(i, sm1Var, dwgVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ond ondVar = (ond) obj;
        ondVar.getClass();
        dwg dwgVar = ondVar.b;
        sm1 sm1Var = ondVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = ond.c;
        if (i13VarC.f(i9eVar) || sm1Var != null) {
            i13VarC.z(i9eVar, 0, (id7) zj7VarArr[0].getValue(), sm1Var);
        }
        if (i13VarC.f(i9eVar) || dwgVar != null) {
            i13VarC.z(i9eVar, 1, bwg.a, dwgVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
