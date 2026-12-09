package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d44 implements sv5 {
    public static final d44 a;
    private static final i9e descriptor;

    static {
        d44 d44Var = new d44();
        a = d44Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.ui.navigation.DetailedStatsKey", d44Var, 3);
        zlbVar.l("initialTab", true);
        zlbVar.l("initialYear", true);
        zlbVar.l("initialMonth", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C((id7) f44.d[0].getValue());
        y47 y47Var = y47.a;
        return new id7[]{id7VarC, rn3.C(y47Var), rn3.C(y47Var)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = f44.d;
        boolean z = true;
        int i = 0;
        z9h z9hVar = null;
        Integer num = null;
        Integer num2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                z9hVar = (z9h) h13VarC.y(i9eVar, 0, (id7) zj7VarArr[0].getValue(), z9hVar);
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
        return new f44(i, z9hVar, num, num2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        f44 f44Var = (f44) obj;
        f44Var.getClass();
        Integer num = f44Var.c;
        Integer num2 = f44Var.b;
        z9h z9hVar = f44Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = f44.d;
        if (i13VarC.f(i9eVar) || z9hVar != null) {
            i13VarC.z(i9eVar, 0, (id7) zj7VarArr[0].getValue(), z9hVar);
        }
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
