package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tm8 implements sv5 {
    public static final tm8 a;
    private static final i9e descriptor;

    static {
        tm8 tm8Var = new tm8();
        a = tm8Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistCheckInMedia", tm8Var, 3);
        zlbVar.l("ids", false);
        zlbVar.l("season", true);
        zlbVar.l("episode", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        y47 y47Var = y47.a;
        return new id7[]{aa9.a, rn3.C(y47Var), rn3.C(y47Var)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        ca9 ca9Var = null;
        Integer num = null;
        Integer num2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                ca9Var = (ca9) h13VarC.s(i9eVar, 0, aa9.a, ca9Var);
                i |= 1;
            } else if (iK == 1) {
                num = (Integer) h13VarC.y(i9eVar, 1, y47.a, num);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                num2 = (Integer) h13VarC.y(i9eVar, 2, y47.a, num2);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new vm8(i, ca9Var, num, num2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        vm8 vm8Var = (vm8) obj;
        vm8Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        aa9 aa9Var = aa9.a;
        ca9 ca9Var = vm8Var.a;
        Integer num = vm8Var.c;
        Integer num2 = vm8Var.b;
        i13VarC.o(i9eVar, 0, aa9Var, ca9Var);
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 1, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 2, y47.a, num);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
