package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a48 implements sv5 {
    public static final a48 a;
    private static final i9e descriptor;

    static {
        a48 a48Var = new a48();
        a = a48Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.ListItemsCounts", a48Var, 5);
        zlbVar.l("movies", true);
        zlbVar.l("shows", true);
        zlbVar.l("seasons", true);
        zlbVar.l("episodes", true);
        zlbVar.l("people", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        y47 y47Var = y47.a;
        return new id7[]{y47Var, y47Var, y47Var, y47Var, y47Var};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        int iT = 0;
        int iT2 = 0;
        int iT3 = 0;
        int iT4 = 0;
        int iT5 = 0;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                iT = h13VarC.t(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                iT2 = h13VarC.t(i9eVar, 1);
                i |= 2;
            } else if (iK == 2) {
                iT3 = h13VarC.t(i9eVar, 2);
                i |= 4;
            } else if (iK == 3) {
                iT4 = h13VarC.t(i9eVar, 3);
                i |= 8;
            } else {
                if (iK != 4) {
                    qp3.d(iK);
                    return null;
                }
                iT5 = h13VarC.t(i9eVar, 4);
                i |= 16;
            }
        }
        h13VarC.a(i9eVar);
        return new c48(i, iT, iT2, iT3, iT4, iT5);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        c48 c48Var = (c48) obj;
        c48Var.getClass();
        int i = c48Var.e;
        int i2 = c48Var.d;
        int i3 = c48Var.c;
        int i4 = c48Var.b;
        int i5 = c48Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || i5 != 0) {
            i13VarC.v(0, i5, i9eVar);
        }
        if (i13VarC.f(i9eVar) || i4 != 0) {
            i13VarC.v(1, i4, i9eVar);
        }
        if (i13VarC.f(i9eVar) || i3 != 0) {
            i13VarC.v(2, i3, i9eVar);
        }
        if (i13VarC.f(i9eVar) || i2 != 0) {
            i13VarC.v(3, i2, i9eVar);
        }
        if (i13VarC.f(i9eVar) || i != 0) {
            i13VarC.v(4, i, i9eVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
