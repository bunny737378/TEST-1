package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class k6g implements jjd {
    public final jjd q;
    public final ct3 t;

    public k6g(jjd jjdVar, ct3 ct3Var) {
        this.q = jjdVar;
        this.t = ct3Var;
        a7e.y0();
    }

    @Override // defpackage.jjd
    public final void A(int i, String str) {
        str.getClass();
        if (((Boolean) this.t.get()).booleanValue()) {
            q7b.j0(21, "Statement is recycled");
            throw null;
        }
        this.q.A(i, str);
    }

    @Override // defpackage.jjd
    public final String L(int i) {
        if (!((Boolean) this.t.get()).booleanValue()) {
            return this.q.L(i);
        }
        q7b.j0(21, "Statement is recycled");
        throw null;
    }

    @Override // defpackage.jjd
    public final boolean Z() {
        if (!((Boolean) this.t.get()).booleanValue()) {
            return this.q.Z();
        }
        q7b.j0(21, "Statement is recycled");
        throw null;
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        if (((Boolean) this.t.get()).booleanValue()) {
            q7b.j0(21, "Statement is recycled");
            throw null;
        }
        this.q.close();
    }

    @Override // defpackage.jjd
    public final void e(int i, long j) {
        if (((Boolean) this.t.get()).booleanValue()) {
            q7b.j0(21, "Statement is recycled");
            throw null;
        }
        this.q.e(i, j);
    }

    @Override // defpackage.jjd
    public final void f(int i, byte[] bArr) {
        if (((Boolean) this.t.get()).booleanValue()) {
            q7b.j0(21, "Statement is recycled");
            throw null;
        }
        this.q.f(i, bArr);
    }

    @Override // defpackage.jjd
    public final byte[] getBlob(int i) {
        if (!((Boolean) this.t.get()).booleanValue()) {
            return this.q.getBlob(i);
        }
        q7b.j0(21, "Statement is recycled");
        throw null;
    }

    @Override // defpackage.jjd
    public final int getColumnCount() {
        if (!((Boolean) this.t.get()).booleanValue()) {
            return this.q.getColumnCount();
        }
        q7b.j0(21, "Statement is recycled");
        throw null;
    }

    @Override // defpackage.jjd
    public final String getColumnName(int i) {
        if (!((Boolean) this.t.get()).booleanValue()) {
            return this.q.getColumnName(i);
        }
        q7b.j0(21, "Statement is recycled");
        throw null;
    }

    @Override // defpackage.jjd
    public final double getDouble(int i) {
        if (!((Boolean) this.t.get()).booleanValue()) {
            return this.q.getDouble(i);
        }
        q7b.j0(21, "Statement is recycled");
        throw null;
    }

    @Override // defpackage.jjd
    public final long getLong(int i) {
        if (!((Boolean) this.t.get()).booleanValue()) {
            return this.q.getLong(i);
        }
        q7b.j0(21, "Statement is recycled");
        throw null;
    }

    @Override // defpackage.jjd
    public final void h(double d, int i) {
        if (((Boolean) this.t.get()).booleanValue()) {
            q7b.j0(21, "Statement is recycled");
            throw null;
        }
        this.q.h(d, i);
    }

    @Override // defpackage.jjd
    public final boolean isNull(int i) {
        if (!((Boolean) this.t.get()).booleanValue()) {
            return this.q.isNull(i);
        }
        q7b.j0(21, "Statement is recycled");
        throw null;
    }

    @Override // defpackage.jjd
    public final void j(int i) {
        if (((Boolean) this.t.get()).booleanValue()) {
            q7b.j0(21, "Statement is recycled");
            throw null;
        }
        this.q.j(i);
    }

    @Override // defpackage.jjd
    public final void k() {
        if (((Boolean) this.t.get()).booleanValue()) {
            q7b.j0(21, "Statement is recycled");
            throw null;
        }
        this.q.k();
    }

    @Override // defpackage.jjd
    public final void reset() {
        if (((Boolean) this.t.get()).booleanValue()) {
            q7b.j0(21, "Statement is recycled");
            throw null;
        }
        this.q.reset();
    }
}
