package defpackage;

import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class qs1 extends InputStream {
    public final zs1 q;
    public final yb3 t;

    public qs1(zs1 zs1Var, u97 u97Var) {
        this.q = zs1Var;
        this.t = u97Var;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        d26.k(this.q);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws Throwable {
        bArr.getClass();
        zs1 zs1Var = this.q;
        if (zs1Var.i()) {
            return -1;
        }
        if (zs1Var.h().t()) {
            bf3.b0(this.t, new k6((Object) this, (ja3) null, (byte) 12));
        }
        ep1 ep1VarH = zs1Var.h();
        ep1VarH.getClass();
        int iG = zs1Var.h().g(bArr, i, Math.min((int) ep1VarH.u, i2) + i);
        if (iG >= 0) {
            return iG;
        }
        return zs1Var.i() ? -1 : 0;
    }

    @Override // java.io.InputStream
    public final int read() throws Throwable {
        zs1 zs1Var = this.q;
        if (zs1Var.i()) {
            return -1;
        }
        if (zs1Var.h().t()) {
            bf3.b0(this.t, new k6((Object) this, (ja3) null, (byte) 12));
        }
        if (zs1Var.i()) {
            return -1;
        }
        return zs1Var.h().readByte() & 255;
    }
}
