package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dx0 implements sv5 {
    public static final dx0 a;
    private static final i9e descriptor;

    static {
        dx0 dx0Var = new dx0();
        a = dx0Var;
        zlb zlbVar = new zlb("checkpoint", dx0Var, 13);
        zlbVar.l("id", false);
        zlbVar.l("version", false);
        zlbVar.l("type", false);
        zlbVar.l("identifier", false);
        zlbVar.l("checkpoint_type", true);
        zlbVar.l("app_user_id", false);
        zlbVar.l("app_session_id", false);
        zlbVar.l("timestamp", false);
        zlbVar.l("result", true);
        zlbVar.l("workflow_id", true);
        zlbVar.l("offering_id", true);
        zlbVar.l("checkpoint_rule_id", true);
        zlbVar.l("trace_id", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = fx0.o;
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, y47.a, ocgVar, ocgVar, rn3.C((id7) zj7VarArr[4].getValue()), ocgVar, ocgVar, hg8.a, rn3.C((id7) zj7VarArr[8].getValue()), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        zj7[] zj7VarArr;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr2 = fx0.o;
        long jE = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        boolean z = true;
        f92 f92Var = null;
        String str4 = null;
        int i = 0;
        String strO = null;
        int iT = 0;
        String strO2 = null;
        String strO3 = null;
        p92 p92Var = null;
        String strO4 = null;
        String strO5 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    zj7VarArr = zj7VarArr2;
                    strO = h13VarC.o(i9eVar, 0);
                    i |= 1;
                    zj7VarArr2 = zj7VarArr;
                    z = z;
                    break;
                case 1:
                    iT = h13VarC.t(i9eVar, 1);
                    i |= 2;
                    zj7VarArr2 = zj7VarArr2;
                    break;
                case 2:
                    strO2 = h13VarC.o(i9eVar, 2);
                    i |= 4;
                    zj7VarArr2 = zj7VarArr2;
                    break;
                case 3:
                    strO3 = h13VarC.o(i9eVar, 3);
                    i |= 8;
                    zj7VarArr2 = zj7VarArr2;
                    break;
                case 4:
                    zj7VarArr = zj7VarArr2;
                    p92Var = (p92) h13VarC.y(i9eVar, 4, (id7) zj7VarArr[4].getValue(), p92Var);
                    i |= 16;
                    zj7VarArr2 = zj7VarArr;
                    z = z;
                    break;
                case 5:
                    strO4 = h13VarC.o(i9eVar, 5);
                    i |= 32;
                    zj7VarArr2 = zj7VarArr2;
                    break;
                case 6:
                    strO5 = h13VarC.o(i9eVar, 6);
                    i |= 64;
                    zj7VarArr2 = zj7VarArr2;
                    break;
                case 7:
                    jE = h13VarC.E(i9eVar, 7);
                    i |= 128;
                    zj7VarArr2 = zj7VarArr2;
                    break;
                case 8:
                    zj7VarArr = zj7VarArr2;
                    f92Var = (f92) h13VarC.y(i9eVar, 8, (id7) zj7VarArr[8].getValue(), f92Var);
                    i |= 256;
                    zj7VarArr2 = zj7VarArr;
                    z = z;
                    break;
                case 9:
                    zj7VarArr = zj7VarArr2;
                    str4 = (String) h13VarC.y(i9eVar, 9, ocg.a, str4);
                    i |= 512;
                    zj7VarArr2 = zj7VarArr;
                    z = z;
                    break;
                case 10:
                    zj7VarArr = zj7VarArr2;
                    str3 = (String) h13VarC.y(i9eVar, 10, ocg.a, str3);
                    i |= 1024;
                    zj7VarArr2 = zj7VarArr;
                    z = z;
                    break;
                case 11:
                    zj7VarArr = zj7VarArr2;
                    str2 = (String) h13VarC.y(i9eVar, 11, ocg.a, str2);
                    i |= 2048;
                    zj7VarArr2 = zj7VarArr;
                    z = z;
                    break;
                case 12:
                    zj7VarArr = zj7VarArr2;
                    str = (String) h13VarC.y(i9eVar, 12, ocg.a, str);
                    i |= 4096;
                    zj7VarArr2 = zj7VarArr;
                    z = z;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new fx0(i, strO, iT, strO2, strO3, p92Var, strO4, strO5, jE, f92Var, str4, str3, str2, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        fx0 fx0Var = (fx0) obj;
        fx0Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = fx0.o;
        String str = fx0Var.b;
        String str2 = fx0Var.n;
        String str3 = fx0Var.m;
        String str4 = fx0Var.l;
        String str5 = fx0Var.k;
        f92 f92Var = fx0Var.j;
        p92 p92Var = fx0Var.f;
        i13VarC.w(i9eVar, 0, str);
        i13VarC.v(1, fx0Var.c, i9eVar);
        i13VarC.w(i9eVar, 2, fx0Var.d);
        i13VarC.w(i9eVar, 3, fx0Var.e);
        if (i13VarC.f(i9eVar) || p92Var != null) {
            i13VarC.z(i9eVar, 4, (id7) zj7VarArr[4].getValue(), p92Var);
        }
        i13VarC.w(i9eVar, 5, fx0Var.g);
        i13VarC.w(i9eVar, 6, fx0Var.h);
        i13VarC.j(i9eVar, 7, fx0Var.i);
        if (i13VarC.f(i9eVar) || f92Var != null) {
            i13VarC.z(i9eVar, 8, (id7) zj7VarArr[8].getValue(), f92Var);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 9, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 10, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 11, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 12, ocg.a, str2);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
