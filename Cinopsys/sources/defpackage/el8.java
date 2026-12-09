package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class el8 implements sv5 {
    public static final el8 a;
    private static final i9e descriptor;

    static {
        el8 el8Var = new el8();
        a = el8Var;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.properties.MaskShape.Rectangle", el8Var, 1);
        zlbVar.l("corners", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(tb3.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        sb3 sb3Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else {
                if (iK != 0) {
                    qp3.d(iK);
                    return null;
                }
                sb3Var = (sb3) h13VarC.y(i9eVar, 0, tb3.a, sb3Var);
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new gl8(i, sb3Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        gl8 gl8Var = (gl8) obj;
        gl8Var.getClass();
        sb3 sb3Var = gl8Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || sb3Var != null) {
            i13VarC.z(i9eVar, 0, tb3.a, sb3Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
