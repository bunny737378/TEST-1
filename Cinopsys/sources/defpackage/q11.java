package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q11 implements sv5 {
    public static final q11 a;
    private static final i9e descriptor;

    static {
        q11 q11Var = new q11();
        a = q11Var;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.common.Background.Video", q11Var, 6);
        zlbVar.l("value", false);
        zlbVar.l("fallback_image", false);
        zlbVar.l("loop", false);
        zlbVar.l("mute_audio", false);
        zlbVar.l("fit_mode", true);
        zlbVar.l("color_overlay", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C(zm2.a);
        al1 al1Var = al1.a;
        return new id7[]{r7h.a, l6h.a, al1Var, al1Var, kf5.e, id7VarC};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        boolean z2 = false;
        boolean z3 = false;
        t7h t7hVar = null;
        n6h n6hVar = null;
        jf5 jf5Var = null;
        bn2 bn2Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    t7hVar = (t7h) h13VarC.s(i9eVar, 0, r7h.a, t7hVar);
                    i |= 1;
                    break;
                case 1:
                    n6hVar = (n6h) h13VarC.s(i9eVar, 1, l6h.a, n6hVar);
                    i |= 2;
                    break;
                case 2:
                    z2 = h13VarC.z(i9eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    z3 = h13VarC.z(i9eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    jf5Var = (jf5) h13VarC.s(i9eVar, 4, kf5.e, jf5Var);
                    i |= 16;
                    break;
                case 5:
                    bn2Var = (bn2) h13VarC.y(i9eVar, 5, zm2.a, bn2Var);
                    i |= 32;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new s11(i, t7hVar, n6hVar, z2, z3, jf5Var, bn2Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        s11 s11Var = (s11) obj;
        s11Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        r7h r7hVar = r7h.a;
        t7h t7hVar = s11Var.a;
        bn2 bn2Var = s11Var.f;
        jf5 jf5Var = s11Var.e;
        i13VarC.o(i9eVar, 0, r7hVar, t7hVar);
        i13VarC.o(i9eVar, 1, l6h.a, s11Var.b);
        i13VarC.n(i9eVar, 2, s11Var.c);
        i13VarC.n(i9eVar, 3, s11Var.d);
        if (i13VarC.f(i9eVar) || jf5Var != jf5.FILL) {
            i13VarC.o(i9eVar, 4, kf5.e, jf5Var);
        }
        if (i13VarC.f(i9eVar) || bn2Var != null) {
            i13VarC.z(i9eVar, 5, zm2.a, bn2Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
