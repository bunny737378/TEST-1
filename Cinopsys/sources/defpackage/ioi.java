package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ioi extends bpd {
    private volatile boolean threadLocalIsSet;
    public final ThreadLocal x;

    /* JADX WARN: Illegal instructions before constructor call */
    public ioi(ja3 ja3Var, yb3 yb3Var) {
        ky1 ky1Var = ky1.v;
        super(ja3Var, yb3Var.R(ky1Var) == null ? yb3Var.O(ky1Var) : yb3Var);
        this.x = new ThreadLocal();
        if (ja3Var.s().R(xe8.L) instanceof ac3) {
            return;
        }
        Object objC = w7h.c(yb3Var, null);
        w7h.a(yb3Var, objC);
        y0(yb3Var, objC);
    }

    @Override // defpackage.bpd, defpackage.da7
    public final void A(Object obj) {
        x0();
        Object objL = tl8.L(obj);
        ja3 ja3Var = this.w;
        yb3 yb3VarS = ja3Var.s();
        Object objC = w7h.c(yb3VarS, null);
        ioi ioiVarI0 = objC != w7h.a ? bf3.i0(ja3Var, yb3VarS, objC) : null;
        try {
            ja3Var.f(objL);
            if (ioiVarI0 == null || ioiVarI0.w0()) {
            }
        } finally {
            if (ioiVarI0 == null || ioiVarI0.w0()) {
                w7h.a(yb3VarS, objC);
            }
        }
    }

    @Override // defpackage.bpd
    public final void v0() {
        x0();
    }

    public final boolean w0() {
        boolean z = this.threadLocalIsSet && this.x.get() == null;
        this.x.remove();
        return !z;
    }

    public final void x0() {
        if (this.threadLocalIsSet) {
            k3b k3bVar = (k3b) this.x.get();
            if (k3bVar != null) {
                w7h.a((yb3) k3bVar.q, k3bVar.t);
            }
            this.x.remove();
        }
    }

    public final void y0(yb3 yb3Var, Object obj) {
        this.threadLocalIsSet = true;
        this.x.set(new k3b(yb3Var, obj));
    }
}
