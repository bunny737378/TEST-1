package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ri2 implements AutoCloseable, hc3 {
    public final yb3 q;

    public ri2(yb3 yb3Var) {
        yb3Var.getClass();
        this.q = yb3Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        ick.x(this.q, null);
    }

    @Override // defpackage.hc3
    public final yb3 i() {
        return this.q;
    }
}
