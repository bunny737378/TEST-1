package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gv8 implements sv5 {
    public static final gv8 a;
    private static final i9e descriptor;

    static {
        gv8 gv8Var = new gv8();
        a = gv8Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistListItemsWriteResponse", gv8Var, 3);
        zlbVar.l("added", true);
        zlbVar.l("existing", true);
        zlbVar.l("removed", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zr8 zr8Var = zr8.a;
        return new id7[]{rn3.C(zr8Var), rn3.C(zr8Var), rn3.C(zr8Var)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        yr8 yr8Var = null;
        yr8 yr8Var2 = null;
        yr8 yr8Var3 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                yr8Var = (yr8) h13VarC.y(i9eVar, 0, zr8.a, yr8Var);
                i |= 1;
            } else if (iK == 1) {
                yr8Var2 = (yr8) h13VarC.y(i9eVar, 1, zr8.a, yr8Var2);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                yr8Var3 = (yr8) h13VarC.y(i9eVar, 2, zr8.a, yr8Var3);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new iv8(i, yr8Var, yr8Var2, yr8Var3);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        iv8 iv8Var = (iv8) obj;
        iv8Var.getClass();
        yr8 yr8Var = iv8Var.c;
        yr8 yr8Var2 = iv8Var.b;
        yr8 yr8Var3 = iv8Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || yr8Var3 != null) {
            i13VarC.z(i9eVar, 0, zr8.a, yr8Var3);
        }
        if (i13VarC.f(i9eVar) || yr8Var2 != null) {
            i13VarC.z(i9eVar, 1, zr8.a, yr8Var2);
        }
        if (i13VarC.f(i9eVar) || yr8Var != null) {
            i13VarC.z(i9eVar, 2, zr8.a, yr8Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
