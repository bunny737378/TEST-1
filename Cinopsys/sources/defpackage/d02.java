package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d02 implements sv5 {
    public static final d02 a;
    private static final i9e descriptor;

    static {
        d02 d02Var = new d02();
        a = d02Var;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.CarouselComponent.PageControl.Indicator", d02Var, 5);
        zlbVar.l("width", false);
        zlbVar.l("height", false);
        zlbVar.l("color", false);
        zlbVar.l("stroke_color", true);
        zlbVar.l("stroke_width", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        hli hliVar = hli.a;
        zm2 zm2Var = zm2.a;
        return new id7[]{hliVar, hliVar, zm2Var, rn3.C(zm2Var), rn3.C(hliVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        dli dliVar = null;
        dli dliVar2 = null;
        bn2 bn2Var = null;
        bn2 bn2Var2 = null;
        dli dliVar3 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                dliVar = (dli) h13VarC.s(i9eVar, 0, hli.a, dliVar);
                i |= 1;
            } else if (iK == 1) {
                dliVar2 = (dli) h13VarC.s(i9eVar, 1, hli.a, dliVar2);
                i |= 2;
            } else if (iK == 2) {
                bn2Var = (bn2) h13VarC.s(i9eVar, 2, zm2.a, bn2Var);
                i |= 4;
            } else if (iK == 3) {
                bn2Var2 = (bn2) h13VarC.y(i9eVar, 3, zm2.a, bn2Var2);
                i |= 8;
            } else {
                if (iK != 4) {
                    qp3.d(iK);
                    return null;
                }
                dliVar3 = (dli) h13VarC.y(i9eVar, 4, hli.a, dliVar3);
                i |= 16;
            }
        }
        h13VarC.a(i9eVar);
        return new f02(i, dliVar, dliVar2, bn2Var, bn2Var2, dliVar3);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        f02 f02Var = (f02) obj;
        f02Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        hli hliVar = hli.a;
        int i = f02Var.a;
        dli dliVar = f02Var.e;
        bn2 bn2Var = f02Var.d;
        i13VarC.o(i9eVar, 0, hliVar, new dli(i));
        i13VarC.o(i9eVar, 1, hliVar, new dli(f02Var.b));
        zm2 zm2Var = zm2.a;
        i13VarC.o(i9eVar, 2, zm2Var, f02Var.c);
        if (i13VarC.f(i9eVar) || bn2Var != null) {
            i13VarC.z(i9eVar, 3, zm2Var, bn2Var);
        }
        if (i13VarC.f(i9eVar) || dliVar != null) {
            i13VarC.z(i9eVar, 4, hliVar, dliVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
