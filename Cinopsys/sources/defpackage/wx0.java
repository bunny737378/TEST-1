package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wx0 implements sv5 {
    public static final wx0 a;
    private static final i9e descriptor;

    static {
        wx0 wx0Var = new wx0();
        a = wx0Var;
        zlb zlbVar = new zlb("workflows", wx0Var, 8);
        zlbVar.l("id", false);
        zlbVar.l("version", false);
        zlbVar.l("type", false);
        zlbVar.l("event_name", false);
        zlbVar.l("timestamp_ms", false);
        zlbVar.l("app_user_id", false);
        zlbVar.l("context", true);
        zlbVar.l("properties", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, y47.a, ocgVar, ocgVar, hg8.a, ocgVar, yx0.a, by0.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        Object obj = null;
        dy0 dy0Var = null;
        String strO = null;
        String strO2 = null;
        String strO3 = null;
        String strO4 = null;
        long jE = 0;
        int i = 0;
        int iT = 0;
        boolean z = true;
        ay0 ay0Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    continue;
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
                    jE = h13VarC.E(i9eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    strO4 = h13VarC.o(i9eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    ay0Var = (ay0) h13VarC.s(i9eVar, 6, yx0.a, ay0Var);
                    i |= 64;
                    break;
                case 7:
                    dy0Var = (dy0) h13VarC.s(i9eVar, 7, by0.a, dy0Var);
                    i |= 128;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new ey0(i, strO, iT, strO2, strO3, jE, strO4, ay0Var, dy0Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ey0 ey0Var = (ey0) obj;
        ey0Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.w(i9eVar, 0, ey0Var.b);
        i13VarC.v(1, ey0Var.c, i9eVar);
        i13VarC.w(i9eVar, 2, ey0Var.d);
        i13VarC.w(i9eVar, 3, ey0Var.e);
        i13VarC.j(i9eVar, 4, ey0Var.f);
        i13VarC.w(i9eVar, 5, ey0Var.g);
        i13VarC.o(i9eVar, 6, yx0.a, ey0Var.h);
        i13VarC.o(i9eVar, 7, by0.a, ey0Var.i);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
