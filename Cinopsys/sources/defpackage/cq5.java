package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class cq5 implements l1g {
    public final l1g q;

    public cq5(l1g l1gVar) {
        l1gVar.getClass();
        this.q = l1gVar;
    }

    @Override // defpackage.l1g
    public long F(dp1 dp1Var, long j) {
        dp1Var.getClass();
        return this.q.F(dp1Var, j);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.q.close();
    }

    @Override // defpackage.l1g
    public final kbh d() {
        return this.q.d();
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.q + ')';
    }
}
