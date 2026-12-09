package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class bp1 extends InputStream {
    public final /* synthetic */ byte q;
    public final /* synthetic */ wp1 t;

    public /* synthetic */ bp1(wp1 wp1Var, byte b) {
        this.q = b;
        this.t = wp1Var;
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        byte b = this.q;
        wp1 wp1Var = this.t;
        switch (b) {
            case 0:
                return (int) Math.min(((dp1) wp1Var).t, 2147483647L);
            default:
                qyc qycVar = (qyc) wp1Var;
                if (!qycVar.u) {
                    return (int) Math.min(qycVar.t.t, 2147483647L);
                }
                w46.k("closed");
                return 0;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        switch (this.q) {
            case 0:
                break;
            default:
                ((qyc) this.t).close();
                break;
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        byte b = this.q;
        wp1 wp1Var = this.t;
        switch (b) {
            case 0:
                dp1 dp1Var = (dp1) wp1Var;
                if (dp1Var.t > 0) {
                    return dp1Var.readByte() & 255;
                }
                return -1;
            default:
                qyc qycVar = (qyc) wp1Var;
                dp1 dp1Var2 = qycVar.t;
                if (qycVar.u) {
                    w46.k("closed");
                    return 0;
                }
                if (dp1Var2.t == 0 && qycVar.q.F(dp1Var2, 8192L) == -1) {
                    return -1;
                }
                return dp1Var2.readByte() & 255;
        }
    }

    public final String toString() {
        byte b = this.q;
        wp1 wp1Var = this.t;
        switch (b) {
            case 0:
                return ((dp1) wp1Var) + ".inputStream()";
            default:
                return ((qyc) wp1Var) + ".inputStream()";
        }
    }

    @Override // java.io.InputStream
    public final long transferTo(OutputStream outputStream) throws IOException {
        switch (this.q) {
            case 1:
                outputStream.getClass();
                qyc qycVar = (qyc) this.t;
                dp1 dp1Var = qycVar.t;
                if (qycVar.u) {
                    w46.k("closed");
                    return 0L;
                }
                long j = 0;
                while (true) {
                    if (dp1Var.t == 0 && qycVar.q.F(dp1Var, 8192L) == -1) {
                        return j;
                    }
                    long j2 = dp1Var.t;
                    j += j2;
                    ayc.n(j2, 0L, j2);
                    q5e q5eVar = dp1Var.q;
                    while (j2 > 0) {
                        q5eVar.getClass();
                        int iMin = (int) Math.min(j2, q5eVar.c - q5eVar.b);
                        outputStream.write(q5eVar.a, q5eVar.b, iMin);
                        int i = q5eVar.b + iMin;
                        q5eVar.b = i;
                        long j3 = iMin;
                        dp1Var.t -= j3;
                        j2 -= j3;
                        if (i == q5eVar.c) {
                            q5e q5eVarA = q5eVar.a();
                            dp1Var.q = q5eVarA;
                            t5e.a(q5eVar);
                            q5eVar = q5eVarA;
                        }
                    }
                }
                break;
            default:
                return super.transferTo(outputStream);
        }
    }

    private final void c() {
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        byte b = this.q;
        wp1 wp1Var = this.t;
        bArr.getClass();
        switch (b) {
            case 0:
                return ((dp1) wp1Var).read(bArr, i, i2);
            default:
                qyc qycVar = (qyc) wp1Var;
                dp1 dp1Var = qycVar.t;
                if (!qycVar.u) {
                    ayc.n(bArr.length, i, i2);
                    if (dp1Var.t == 0 && qycVar.q.F(dp1Var, 8192L) == -1) {
                        return -1;
                    }
                    return dp1Var.read(bArr, i, i2);
                }
                w46.k("closed");
                return 0;
        }
    }
}
