package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class uvg implements sv5 {
    public static final uvg a;
    private static final i9e descriptor;

    static {
        uvg uvgVar = new uvg();
        a = uvgVar;
        zlb zlbVar = new zlb("tab_control_button", uvgVar, 4);
        zlbVar.l("tab_index", false);
        zlbVar.l("tab_id", false);
        zlbVar.l("stack", false);
        zlbVar.l("name", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{y47.a, ocgVar, b4g.a, rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        int iT = 0;
        String strO = null;
        f4g f4gVar = null;
        String str = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                iT = h13VarC.t(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                strO = h13VarC.o(i9eVar, 1);
                i |= 2;
            } else if (iK == 2) {
                f4gVar = (f4g) h13VarC.s(i9eVar, 2, b4g.a, f4gVar);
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
        return new wvg(i, iT, strO, f4gVar, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        wvg wvgVar = (wvg) obj;
        wvgVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        int i = wvgVar.a;
        String str = wvgVar.d;
        i13VarC.v(0, i, i9eVar);
        i13VarC.w(i9eVar, 1, wvgVar.b);
        i13VarC.o(i9eVar, 2, b4g.a, wvgVar.c);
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
