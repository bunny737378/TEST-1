package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class wyc implements AutoCloseable {
    public final gc4 q;

    public wyc(gc4 gc4Var) {
        this.q = gc4Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.q.close();
    }
}
