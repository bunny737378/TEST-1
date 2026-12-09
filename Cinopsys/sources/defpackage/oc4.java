package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class oc4 {
    public static final mu5 a;
    public static final mu5 b;

    static {
        byte b2 = 2;
        a = new mu5("UNDEFINED", b2);
        b = new mu5("REUSABLE_CLAIMED", b2);
    }

    public static final void a(ja3 ja3Var, Object obj) throws mc4 {
        if (!(ja3Var instanceof nc4)) {
            ja3Var.f(obj);
            return;
        }
        nc4 nc4Var = (nc4) ja3Var;
        ac3 ac3Var = nc4Var.v;
        la3 la3Var = nc4Var.w;
        Throwable thA = dcd.a(obj);
        Object vv2Var = thA == null ? obj : new vv2(thA, false);
        if (c(ac3Var, la3Var.s())) {
            nc4Var.x = vv2Var;
            nc4Var.u = 1;
            b(ac3Var, la3Var.s(), nc4Var);
            return;
        }
        ez4 ez4VarA = a8h.a();
        if (ez4VarA.u >= 4294967296L) {
            nc4Var.x = vv2Var;
            nc4Var.u = 1;
            ez4VarA.k0(nc4Var);
            return;
        }
        ez4VarA.l0(true);
        try {
            u97 u97Var = (u97) la3Var.s().R(akd.H);
            if (u97Var == null || u97Var.c()) {
                Object obj2 = nc4Var.y;
                yb3 yb3VarS = la3Var.s();
                Object objC = w7h.c(yb3VarS, obj2);
                ioi ioiVarI0 = objC != w7h.a ? bf3.i0(la3Var, yb3VarS, objC) : null;
                try {
                    la3Var.f(obj);
                    if (ioiVarI0 == null || ioiVarI0.w0()) {
                        w7h.a(yb3VarS, objC);
                    }
                } catch (Throwable th) {
                    if (ioiVarI0 == null || ioiVarI0.w0()) {
                        w7h.a(yb3VarS, objC);
                    }
                    throw th;
                }
            } else {
                nc4Var.f(d26.q(u97Var.z()));
            }
            while (ez4VarA.n0()) {
            }
        } catch (Throwable th2) {
            try {
                nc4Var.k(th2);
            } finally {
                ez4VarA.j0(true);
            }
        }
    }

    public static final void b(ac3 ac3Var, yb3 yb3Var, Runnable runnable) throws mc4 {
        try {
            ac3Var.y(yb3Var, runnable);
        } catch (Throwable th) {
            throw new mc4(th, ac3Var, yb3Var);
        }
    }

    public static final boolean c(ac3 ac3Var, yb3 yb3Var) throws mc4 {
        try {
            return ac3Var.h0(yb3Var);
        } catch (Throwable th) {
            throw new mc4(th, ac3Var, yb3Var);
        }
    }
}
