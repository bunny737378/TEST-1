package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class aw0 extends r0 implements bc3 {
    public final /* synthetic */ ew0 t;

    /* JADX WARN: Illegal instructions before constructor call */
    public aw0(ew0 ew0Var) {
        ya6 ya6Var = ya6.w;
        this.t = ew0Var;
        super(ya6Var);
    }

    @Override // defpackage.bc3
    public final void w(yb3 yb3Var, Throwable th) {
        leg.g0(this.t.g.a, "Unhandled coroutine exception in session", th);
    }
}
