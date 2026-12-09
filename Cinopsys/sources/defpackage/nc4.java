package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class nc4 extends qc4 implements kc3, ja3 {
    public static final /* synthetic */ long z = gf0.a.objectFieldOffset(nc4.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;
    public final ac3 v;
    public final la3 w;
    public Object x;
    public final Object y;

    public nc4(ac3 ac3Var, la3 la3Var) {
        super(-1);
        this.v = ac3Var;
        this.w = la3Var;
        this.x = oc4.a;
        this.y = w7h.b(la3Var.s());
    }

    @Override // defpackage.kc3
    public final kc3 e() {
        return this.w;
    }

    @Override // defpackage.ja3
    public final void f(Object obj) throws mc4 {
        Throwable thA = dcd.a(obj);
        Object vv2Var = thA == null ? obj : new vv2(thA, false);
        la3 la3Var = this.w;
        yb3 yb3VarS = la3Var.s();
        ac3 ac3Var = this.v;
        if (oc4.c(ac3Var, yb3VarS)) {
            this.x = vv2Var;
            this.u = 0;
            oc4.b(ac3Var, la3Var.s(), this);
            return;
        }
        ez4 ez4VarA = a8h.a();
        if (ez4VarA.u >= 4294967296L) {
            this.x = vv2Var;
            this.u = 0;
            ez4VarA.k0(this);
            return;
        }
        ez4VarA.l0(true);
        try {
            yb3 yb3VarS2 = la3Var.s();
            Object objC = w7h.c(yb3VarS2, this.y);
            try {
                la3Var.f(obj);
                w7h.a(yb3VarS2, objC);
                while (ez4VarA.n0()) {
                }
            } catch (Throwable th) {
                w7h.a(yb3VarS2, objC);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                k(th2);
            } finally {
                ez4VarA.j0(true);
            }
        }
    }

    @Override // defpackage.qc4
    public final Object l() {
        Object obj = this.x;
        this.x = oc4.a;
        return obj;
    }

    @Override // defpackage.ja3
    public final yb3 s() {
        return this.w.s();
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.v + ", " + bv3.R(this.w) + ']';
    }

    @Override // defpackage.qc4
    public final ja3 g() {
        return this;
    }
}
