package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gs6 implements sv5 {
    public static final gs6 a;
    private static final i9e descriptor;

    static {
        gs6 gs6Var = new gs6();
        a = gs6Var;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.IconComponent.IconBackground", gs6Var, 4);
        zlbVar.l("color", false);
        zlbVar.l("shape", false);
        zlbVar.l("border", true);
        zlbVar.l("shadow", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{zm2.a, jl8.f, rn3.C(bl1.a), rn3.C(tie.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        bn2 bn2Var = null;
        hl8 hl8Var = null;
        dl1 dl1Var = null;
        vie vieVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                bn2Var = (bn2) h13VarC.s(i9eVar, 0, zm2.a, bn2Var);
                i |= 1;
            } else if (iK == 1) {
                hl8Var = (hl8) h13VarC.s(i9eVar, 1, jl8.f, hl8Var);
                i |= 2;
            } else if (iK == 2) {
                dl1Var = (dl1) h13VarC.y(i9eVar, 2, bl1.a, dl1Var);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                vieVar = (vie) h13VarC.y(i9eVar, 3, tie.a, vieVar);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new is6(i, bn2Var, hl8Var, dl1Var, vieVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        is6 is6Var = (is6) obj;
        is6Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zm2 zm2Var = zm2.a;
        bn2 bn2Var = is6Var.a;
        vie vieVar = is6Var.d;
        dl1 dl1Var = is6Var.c;
        i13VarC.o(i9eVar, 0, zm2Var, bn2Var);
        i13VarC.o(i9eVar, 1, jl8.f, is6Var.b);
        if (i13VarC.f(i9eVar) || dl1Var != null) {
            i13VarC.z(i9eVar, 2, bl1.a, dl1Var);
        }
        if (i13VarC.f(i9eVar) || vieVar != null) {
            i13VarC.z(i9eVar, 3, tie.a, vieVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
