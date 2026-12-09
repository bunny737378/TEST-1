package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class me7 implements sv5 {
    public static final me7 a;
    private static final i9e descriptor;

    static {
        me7 me7Var = new me7();
        a = me7Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.klipy.KlipyGifFile", me7Var, 4);
        zlbVar.l("hd", true);
        zlbVar.l("md", true);
        zlbVar.l("sm", true);
        zlbVar.l("xs", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        pe7 pe7Var = pe7.a;
        return new id7[]{rn3.C(pe7Var), rn3.C(pe7Var), rn3.C(pe7Var), rn3.C(pe7Var)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        re7 re7Var = null;
        re7 re7Var2 = null;
        re7 re7Var3 = null;
        re7 re7Var4 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                re7Var = (re7) h13VarC.y(i9eVar, 0, pe7.a, re7Var);
                i |= 1;
            } else if (iK == 1) {
                re7Var2 = (re7) h13VarC.y(i9eVar, 1, pe7.a, re7Var2);
                i |= 2;
            } else if (iK == 2) {
                re7Var3 = (re7) h13VarC.y(i9eVar, 2, pe7.a, re7Var3);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                re7Var4 = (re7) h13VarC.y(i9eVar, 3, pe7.a, re7Var4);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new oe7(i, re7Var, re7Var2, re7Var3, re7Var4);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        oe7 oe7Var = (oe7) obj;
        oe7Var.getClass();
        re7 re7Var = oe7Var.d;
        re7 re7Var2 = oe7Var.c;
        re7 re7Var3 = oe7Var.b;
        re7 re7Var4 = oe7Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || re7Var4 != null) {
            i13VarC.z(i9eVar, 0, pe7.a, re7Var4);
        }
        if (i13VarC.f(i9eVar) || re7Var3 != null) {
            i13VarC.z(i9eVar, 1, pe7.a, re7Var3);
        }
        if (i13VarC.f(i9eVar) || re7Var2 != null) {
            i13VarC.z(i9eVar, 2, pe7.a, re7Var2);
        }
        if (i13VarC.f(i9eVar) || re7Var != null) {
            i13VarC.z(i9eVar, 3, pe7.a, re7Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
