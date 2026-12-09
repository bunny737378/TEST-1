package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zhc implements sv5 {
    public static final zhc a;
    private static final i9e descriptor;

    static {
        zhc zhcVar = new zhc();
        a = zhcVar;
        zlb zlbVar = new zlb("purchase_button", zhcVar, 4);
        zlbVar.l("stack", false);
        zlbVar.l("action", true);
        zlbVar.l("method", true);
        zlbVar.l("name", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{b4g.a, rn3.C(xd.e), rn3.C(uic.f), rn3.C(ocg.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        f4g f4gVar = null;
        bic bicVar = null;
        sic sicVar = null;
        String str = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                f4gVar = (f4g) h13VarC.s(i9eVar, 0, b4g.a, f4gVar);
                i |= 1;
            } else if (iK == 1) {
                bicVar = (bic) h13VarC.y(i9eVar, 1, xd.e, bicVar);
                i |= 2;
            } else if (iK == 2) {
                sicVar = (sic) h13VarC.y(i9eVar, 2, uic.f, sicVar);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                str = (String) h13VarC.y(i9eVar, 3, ocg.a, str);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new tic(i, f4gVar, bicVar, sicVar, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        tic ticVar = (tic) obj;
        ticVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        b4g b4gVar = b4g.a;
        f4g f4gVar = ticVar.a;
        String str = ticVar.d;
        sic sicVar = ticVar.c;
        bic bicVar = ticVar.b;
        i13VarC.o(i9eVar, 0, b4gVar, f4gVar);
        if (i13VarC.f(i9eVar) || bicVar != null) {
            i13VarC.z(i9eVar, 1, xd.e, bicVar);
        }
        if (i13VarC.f(i9eVar) || sicVar != null) {
            i13VarC.z(i9eVar, 2, uic.f, sicVar);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
