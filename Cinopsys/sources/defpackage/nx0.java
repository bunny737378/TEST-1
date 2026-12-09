package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nx0 implements sv5 {
    public static final nx0 a;
    private static final i9e descriptor;

    static {
        nx0 nx0Var = new nx0();
        a = nx0Var;
        zlb zlbVar = new zlb("customer_center", nx0Var, 12);
        zlbVar.l("id", false);
        zlbVar.l("revision_id", false);
        zlbVar.l("type", false);
        zlbVar.l("app_user_id", false);
        zlbVar.l("app_session_id", false);
        zlbVar.l("timestamp", false);
        zlbVar.l("dark_mode", false);
        zlbVar.l("locale", false);
        zlbVar.l("display_mode", false);
        zlbVar.l("path", false);
        zlbVar.l("url", false);
        zlbVar.l("survey_option_id", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = px0.n;
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, y47.a, zj7VarArr[2].getValue(), ocgVar, ocgVar, hg8.a, al1.a, ocgVar, zj7VarArr[8].getValue(), rn3.C((id7) zj7VarArr[9].getValue()), rn3.C(ocgVar), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        zj7[] zj7VarArr;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr2 = px0.n;
        long jE = 0;
        String str = null;
        String str2 = null;
        boolean z = true;
        kl3 kl3Var = null;
        il3 il3Var = null;
        int i = 0;
        String strO = null;
        int iT = 0;
        ml3 ml3Var = null;
        String strO2 = null;
        String strO3 = null;
        boolean z2 = false;
        String strO4 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    zj7VarArr = zj7VarArr2;
                    z = false;
                    break;
                case 0:
                    zj7VarArr = zj7VarArr2;
                    strO = h13VarC.o(i9eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    zj7VarArr = zj7VarArr2;
                    iT = h13VarC.t(i9eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    zj7VarArr = zj7VarArr2;
                    ml3Var = (ml3) h13VarC.s(i9eVar, 2, (id7) zj7VarArr[2].getValue(), ml3Var);
                    i |= 4;
                    break;
                case 3:
                    zj7VarArr = zj7VarArr2;
                    strO2 = h13VarC.o(i9eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    zj7VarArr = zj7VarArr2;
                    strO3 = h13VarC.o(i9eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    zj7VarArr = zj7VarArr2;
                    jE = h13VarC.E(i9eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    zj7VarArr = zj7VarArr2;
                    z2 = h13VarC.z(i9eVar, 6);
                    i |= 64;
                    break;
                case 7:
                    zj7VarArr = zj7VarArr2;
                    strO4 = h13VarC.o(i9eVar, 7);
                    i |= 128;
                    break;
                case 8:
                    zj7VarArr = zj7VarArr2;
                    kl3Var = (kl3) h13VarC.s(i9eVar, 8, (id7) zj7VarArr[8].getValue(), kl3Var);
                    i |= 256;
                    break;
                case 9:
                    zj7VarArr = zj7VarArr2;
                    il3Var = (il3) h13VarC.y(i9eVar, 9, (id7) zj7VarArr[9].getValue(), il3Var);
                    i |= 512;
                    break;
                case 10:
                    zj7VarArr = zj7VarArr2;
                    str2 = (String) h13VarC.y(i9eVar, 10, ocg.a, str2);
                    i |= 1024;
                    break;
                case 11:
                    zj7VarArr = zj7VarArr2;
                    str = (String) h13VarC.y(i9eVar, 11, ocg.a, str);
                    i |= 2048;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
            zj7VarArr2 = zj7VarArr;
        }
        h13VarC.a(i9eVar);
        return new px0(i, strO, iT, ml3Var, strO2, strO3, jE, z2, strO4, kl3Var, il3Var, str2, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        px0 px0Var = (px0) obj;
        px0Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = px0.n;
        i13VarC.w(i9eVar, 0, px0Var.b);
        i13VarC.v(1, px0Var.c, i9eVar);
        i13VarC.o(i9eVar, 2, (id7) zj7VarArr[2].getValue(), px0Var.d);
        i13VarC.w(i9eVar, 3, px0Var.e);
        i13VarC.w(i9eVar, 4, px0Var.f);
        i13VarC.j(i9eVar, 5, px0Var.g);
        i13VarC.n(i9eVar, 6, px0Var.h);
        i13VarC.w(i9eVar, 7, px0Var.i);
        i13VarC.o(i9eVar, 8, (id7) zj7VarArr[8].getValue(), px0Var.j);
        i13VarC.z(i9eVar, 9, (id7) zj7VarArr[9].getValue(), px0Var.k);
        ocg ocgVar = ocg.a;
        i13VarC.z(i9eVar, 10, ocgVar, px0Var.l);
        i13VarC.z(i9eVar, 11, ocgVar, px0Var.m);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
