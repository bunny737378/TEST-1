package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public abstract class qc4 extends gyg {
    public int u;

    public qc4(int i) {
        super(0L, false);
        this.u = i;
    }

    public abstract ja3 g();

    public Throwable i(Object obj) {
        vv2 vv2Var = obj instanceof vv2 ? (vv2) obj : null;
        if (vv2Var != null) {
            return vv2Var.a;
        }
        return null;
    }

    public final void k(Throwable th) {
        rn3.D(g().s(), new nc3("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object l();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            ja3 ja3VarG = g();
            ja3VarG.getClass();
            nc4 nc4Var = (nc4) ja3VarG;
            la3 la3Var = nc4Var.w;
            Object obj = nc4Var.y;
            yb3 yb3VarS = la3Var.s();
            Object objC = w7h.c(yb3VarS, obj);
            u97 u97Var = null;
            ioi ioiVarI0 = objC != w7h.a ? bf3.i0(la3Var, yb3VarS, objC) : null;
            try {
                yb3 yb3VarS2 = la3Var.s();
                Object objL = l();
                Throwable thI = i(objL);
                if (thI == null) {
                    int i = this.u;
                    boolean z = true;
                    if (i != 1 && i != 2) {
                        z = false;
                    }
                    if (z) {
                        u97Var = (u97) yb3VarS2.R(akd.H);
                    }
                }
                if (u97Var != null && !u97Var.c()) {
                    CancellationException cancellationExceptionZ = u97Var.z();
                    d(cancellationExceptionZ);
                    la3Var.f(d26.q(cancellationExceptionZ));
                } else if (thI != null) {
                    la3Var.f(new acd(thI));
                } else {
                    la3Var.f(j(objL));
                }
            } finally {
                if (ioiVarI0 == null || ioiVarI0.w0()) {
                    w7h.a(yb3VarS, objC);
                }
            }
        } catch (mc4 e) {
            rn3.D(g().s(), e.q);
        } catch (Throwable th) {
            k(th);
        }
    }

    public void d(CancellationException cancellationException) {
    }

    public Object j(Object obj) {
        return obj;
    }
}
