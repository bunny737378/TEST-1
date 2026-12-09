package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class bq5 implements ssf {
    public final ssf q;

    public bq5(ssf ssfVar) {
        ssfVar.getClass();
        this.q = ssfVar;
    }

    @Override // defpackage.ssf
    public void V(dp1 dp1Var, long j) {
        this.q.V(dp1Var, j);
    }

    @Override // defpackage.ssf, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.q.close();
    }

    @Override // defpackage.ssf
    public final kbh d() {
        return this.q.d();
    }

    @Override // defpackage.ssf, java.io.Flushable
    public void flush() {
        this.q.flush();
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.q + ')';
    }
}
