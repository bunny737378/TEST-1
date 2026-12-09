package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class r27 implements xxc {
    public final InputStream q;
    public boolean t;

    public r27(InputStream inputStream) {
        inputStream.getClass();
        this.q = inputStream;
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.t) {
            return;
        }
        this.t = true;
        this.q.close();
    }

    public final String toString() {
        return "RawSource(" + this.q + ')';
    }

    @Override // defpackage.xxc
    public final long u(ep1 ep1Var, long j) {
        if (j < 0) {
            ds.g(bjb.k(j, "byteCount (", ") < 0"));
            return 0L;
        }
        if (this.t) {
            ds.r("Source is closed.");
            return 0L;
        }
        if (j == 0) {
            return 0L;
        }
        p5e p5eVarW = ep1Var.w(1);
        byte[] bArr = p5eVarW.a;
        int i = p5eVarW.c;
        long j2 = this.q.read(bArr, i, (int) Math.min(j, bArr.length - i));
        int i2 = j2 == -1 ? 0 : (int) j2;
        if (i2 == 1) {
            p5eVarW.c += i2;
            ep1Var.u += (long) i2;
            return j2;
        }
        if (i2 < 0 || i2 > p5eVarW.a()) {
            StringBuilder sbT = lra.t(i2, "Invalid number of bytes written: ", ". Should be in 0..");
            sbT.append(p5eVarW.a());
            throw new IllegalStateException(sbT.toString().toString());
        }
        if (i2 != 0) {
            p5eVarW.c += i2;
            ep1Var.u += (long) i2;
            return j2;
        }
        if (p5eVarW.b() == 0) {
            ep1Var.m();
        }
        return j2;
    }
}
