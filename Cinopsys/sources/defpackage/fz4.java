package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class fz4 extends hz4 {
    public final fy1 u;
    public final /* synthetic */ jz4 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fz4(jz4 jz4Var, long j, fy1 fy1Var) {
        super(j);
        this.v = jz4Var;
        this.u = fy1Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws mc4 {
        this.u.G(this.v);
    }

    @Override // defpackage.hz4
    public final String toString() {
        return super.toString() + this.u;
    }
}
