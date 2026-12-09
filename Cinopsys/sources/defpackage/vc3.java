package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class vc3 implements sv5 {
    public static final vc3 a;
    private static final i9e descriptor;

    static {
        vc3 vc3Var = new vc3();
        a = vc3Var;
        zlb zlbVar = new zlb("countdown", vc3Var, 5);
        zlbVar.l("style", false);
        zlbVar.l("count_from", true);
        zlbVar.l("countdown_stack", false);
        zlbVar.l("end_stack", true);
        zlbVar.l("fallback", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = cd3.f;
        b4g b4gVar = b4g.a;
        return new id7[]{zc3.a, zj7VarArr[1].getValue(), b4gVar, rn3.C(b4gVar), rn3.C(b4gVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = cd3.f;
        boolean z = true;
        int i = 0;
        bd3 bd3Var = null;
        yc3 yc3Var = null;
        f4g f4gVar = null;
        f4g f4gVar2 = null;
        f4g f4gVar3 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                bd3Var = (bd3) h13VarC.s(i9eVar, 0, zc3.a, bd3Var);
                i |= 1;
            } else if (iK == 1) {
                yc3Var = (yc3) h13VarC.s(i9eVar, 1, (id7) zj7VarArr[1].getValue(), yc3Var);
                i |= 2;
            } else if (iK == 2) {
                f4gVar = (f4g) h13VarC.s(i9eVar, 2, b4g.a, f4gVar);
                i |= 4;
            } else if (iK == 3) {
                f4gVar2 = (f4g) h13VarC.y(i9eVar, 3, b4g.a, f4gVar2);
                i |= 8;
            } else {
                if (iK != 4) {
                    qp3.d(iK);
                    return null;
                }
                f4gVar3 = (f4g) h13VarC.y(i9eVar, 4, b4g.a, f4gVar3);
                i |= 16;
            }
        }
        h13VarC.a(i9eVar);
        return new cd3(i, bd3Var, yc3Var, f4gVar, f4gVar2, f4gVar3);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        cd3 cd3Var = (cd3) obj;
        cd3Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = cd3.f;
        zc3 zc3Var = zc3.a;
        bd3 bd3Var = cd3Var.a;
        f4g f4gVar = cd3Var.e;
        f4g f4gVar2 = cd3Var.d;
        yc3 yc3Var = cd3Var.b;
        i13VarC.o(i9eVar, 0, zc3Var, bd3Var);
        if (i13VarC.f(i9eVar) || yc3Var != yc3.DAYS) {
            i13VarC.o(i9eVar, 1, (id7) zj7VarArr[1].getValue(), yc3Var);
        }
        b4g b4gVar = b4g.a;
        i13VarC.o(i9eVar, 2, b4gVar, cd3Var.c);
        if (i13VarC.f(i9eVar) || f4gVar2 != null) {
            i13VarC.z(i9eVar, 3, b4gVar, f4gVar2);
        }
        if (i13VarC.f(i9eVar) || f4gVar != null) {
            i13VarC.z(i9eVar, 4, b4gVar, f4gVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
