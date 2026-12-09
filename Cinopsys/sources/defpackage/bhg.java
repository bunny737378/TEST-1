package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class bhg extends chg {
    public final yr5 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bhg(rr5 rr5Var, String str) {
        super(rr5Var, str, (byte) 1);
        rr5Var.getClass();
        str.getClass();
        this.w = rr5Var.l(str);
    }

    @Override // defpackage.jjd
    public final void A(int i, String str) {
        str.getClass();
        c();
        this.w.o(i, str);
    }

    @Override // defpackage.jjd
    public final String L(int i) {
        c();
        q7b.j0(21, "no row");
        throw null;
    }

    @Override // defpackage.jjd
    public final boolean Z() {
        c();
        this.w.c();
        return false;
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        this.w.close();
        this.v = true;
    }

    @Override // defpackage.jjd
    public final void e(int i, long j) {
        c();
        this.w.e(i, j);
    }

    @Override // defpackage.jjd
    public final void f(int i, byte[] bArr) {
        c();
        this.w.f(i, bArr);
    }

    @Override // defpackage.jjd
    public final byte[] getBlob(int i) {
        c();
        q7b.j0(21, "no row");
        throw null;
    }

    @Override // defpackage.jjd
    public final int getColumnCount() {
        c();
        return 0;
    }

    @Override // defpackage.jjd
    public final String getColumnName(int i) {
        c();
        q7b.j0(21, "no row");
        throw null;
    }

    @Override // defpackage.jjd
    public final double getDouble(int i) {
        c();
        q7b.j0(21, "no row");
        throw null;
    }

    @Override // defpackage.jjd
    public final long getLong(int i) {
        c();
        q7b.j0(21, "no row");
        throw null;
    }

    @Override // defpackage.jjd
    public final void h(double d, int i) {
        c();
        this.w.h(d, i);
    }

    @Override // defpackage.jjd
    public final boolean isNull(int i) {
        c();
        q7b.j0(21, "no row");
        throw null;
    }

    @Override // defpackage.jjd
    public final void j(int i) {
        c();
        this.w.j(i);
    }

    @Override // defpackage.chg, defpackage.jjd
    public final void k() {
        c();
        this.w.k();
    }

    @Override // defpackage.chg, defpackage.jjd
    public final void reset() {
    }
}
