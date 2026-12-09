package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class tr5 extends RuntimeException {
    public final ur5 q;
    public final Throwable t;

    public tr5(ur5 ur5Var, Throwable th) {
        super(th);
        this.q = ur5Var;
        this.t = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.t;
    }
}
