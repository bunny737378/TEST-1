package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qd1 implements jjd {
    public final jjd q;

    public qd1(jjd jjdVar) {
        this.q = jjdVar;
    }

    @Override // defpackage.jjd
    public final void A(int i, String str) {
        str.getClass();
        this.q.A(i, str);
    }

    @Override // defpackage.jjd
    public final boolean C() {
        return this.q.C();
    }

    @Override // defpackage.jjd
    public final String L(int i) {
        return this.q.L(i);
    }

    @Override // defpackage.jjd
    public final boolean Z() {
        return this.q.Z();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        jjd jjdVar = this.q;
        jjdVar.reset();
        jjdVar.k();
    }

    @Override // defpackage.jjd
    public final void e(int i, long j) {
        this.q.e(i, j);
    }

    @Override // defpackage.jjd
    public final void f(int i, byte[] bArr) {
        this.q.f(i, bArr);
    }

    @Override // defpackage.jjd
    public final byte[] getBlob(int i) {
        return this.q.getBlob(i);
    }

    @Override // defpackage.jjd
    public final int getColumnCount() {
        return this.q.getColumnCount();
    }

    @Override // defpackage.jjd
    public final String getColumnName(int i) {
        return this.q.getColumnName(i);
    }

    @Override // defpackage.jjd
    public final double getDouble(int i) {
        return this.q.getDouble(i);
    }

    @Override // defpackage.jjd
    public final long getLong(int i) {
        return this.q.getLong(i);
    }

    @Override // defpackage.jjd
    public final void h(double d, int i) {
        this.q.h(d, i);
    }

    @Override // defpackage.jjd
    public final boolean isNull(int i) {
        return this.q.isNull(i);
    }

    @Override // defpackage.jjd
    public final void j(int i) {
        this.q.j(i);
    }

    @Override // defpackage.jjd
    public final void k() {
        this.q.k();
    }

    @Override // defpackage.jjd
    public final void reset() {
        this.q.reset();
    }
}
