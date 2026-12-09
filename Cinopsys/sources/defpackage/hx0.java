package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hx0 implements sv5 {
    public static final hx0 a;
    private static final i9e descriptor;

    static {
        hx0 hx0Var = new hx0();
        a = hx0Var;
        zlb zlbVar = new zlb("custom_paywall_event", hx0Var, 9);
        zlbVar.l("id", false);
        zlbVar.l("version", false);
        zlbVar.l("type", false);
        zlbVar.l("app_user_id", false);
        zlbVar.l("app_session_id", true);
        zlbVar.l("timestamp", false);
        zlbVar.l("paywall_id", true);
        zlbVar.l("offering_id", true);
        zlbVar.l("presented_offering_context", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, y47.a, ocgVar, ocgVar, rn3.C(ocgVar), hg8.a, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(kx0.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        long jE = 0;
        mx0 mx0Var = null;
        boolean z = true;
        String str = null;
        String str2 = null;
        int i = 0;
        String strO = null;
        int iT = 0;
        String strO2 = null;
        String strO3 = null;
        String str3 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strO = h13VarC.o(i9eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    iT = h13VarC.t(i9eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    strO2 = h13VarC.o(i9eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    strO3 = h13VarC.o(i9eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    str3 = (String) h13VarC.y(i9eVar, 4, ocg.a, str3);
                    i |= 16;
                    break;
                case 5:
                    jE = h13VarC.E(i9eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    str = (String) h13VarC.y(i9eVar, 6, ocg.a, str);
                    i |= 64;
                    break;
                case 7:
                    str2 = (String) h13VarC.y(i9eVar, 7, ocg.a, str2);
                    i |= 128;
                    break;
                case 8:
                    mx0Var = (mx0) h13VarC.y(i9eVar, 8, kx0.a, mx0Var);
                    i |= 256;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new jx0(i, strO, iT, strO2, strO3, str3, jE, str, str2, mx0Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        jx0 jx0Var = (jx0) obj;
        jx0Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str = jx0Var.b;
        mx0 mx0Var = jx0Var.j;
        String str2 = jx0Var.i;
        String str3 = jx0Var.h;
        String str4 = jx0Var.f;
        i13VarC.w(i9eVar, 0, str);
        i13VarC.v(1, jx0Var.c, i9eVar);
        i13VarC.w(i9eVar, 2, jx0Var.d);
        i13VarC.w(i9eVar, 3, jx0Var.e);
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str4);
        }
        i13VarC.j(i9eVar, 5, jx0Var.g);
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 6, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 7, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || mx0Var != null) {
            i13VarC.z(i9eVar, 8, kx0.a, mx0Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
