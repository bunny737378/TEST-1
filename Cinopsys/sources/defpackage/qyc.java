package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class qyc implements wp1 {
    public final l1g q;
    public final dp1 t;
    public boolean u;

    public qyc(l1g l1gVar) {
        l1gVar.getClass();
        this.q = l1gVar;
        this.t = new dp1();
    }

    public final void B(long j) throws EOFException {
        if (this.u) {
            ds.r("closed");
            return;
        }
        while (j > 0) {
            dp1 dp1Var = this.t;
            if (dp1Var.t == 0 && this.q.F(dp1Var, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, dp1Var.t);
            dp1Var.R(jMin);
            j -= jMin;
        }
    }

    @Override // defpackage.wp1
    public final long D(vp1 vp1Var) {
        dp1 dp1Var;
        long j = 0;
        while (true) {
            l1g l1gVar = this.q;
            dp1Var = this.t;
            if (l1gVar.F(dp1Var, 8192L) == -1) {
                break;
            }
            long jG = dp1Var.g();
            if (jG > 0) {
                j += jG;
                vp1Var.V(dp1Var, jG);
            }
        }
        long j2 = dp1Var.t;
        if (j2 <= 0) {
            return j;
        }
        long j3 = j + j2;
        vp1Var.V(dp1Var, j2);
        return j3;
    }

    @Override // defpackage.l1g
    public final long F(dp1 dp1Var, long j) {
        dp1Var.getClass();
        if (j < 0) {
            ds.g(tb2.m("byteCount < 0: ", j));
            return 0L;
        }
        if (this.u) {
            ds.r("closed");
            return 0L;
        }
        dp1 dp1Var2 = this.t;
        if (dp1Var2.t == 0) {
            if (j == 0) {
                return 0L;
            }
            if (this.q.F(dp1Var2, 8192L) == -1) {
                return -1L;
            }
        }
        return dp1Var2.F(dp1Var, Math.min(j, dp1Var2.t));
    }

    public final void a0(long j) {
        if (!request(j)) {
            throw new EOFException();
        }
    }

    @Override // defpackage.wp1
    public final dp1 b() {
        return this.t;
    }

    public final long c(byte b, long j, long j2) {
        if (this.u) {
            ds.r("closed");
            return 0L;
        }
        if (0 > j2) {
            ds.g(tb2.m("fromIndex=0 toIndex=", j2));
            return 0L;
        }
        long jMax = 0;
        while (jMax < j2) {
            dp1 dp1Var = this.t;
            byte b2 = b;
            long j3 = j2;
            long jP = dp1Var.p(b2, jMax, j3);
            if (jP != -1) {
                return jP;
            }
            long j4 = dp1Var.t;
            if (j4 >= j3 || this.q.F(dp1Var, 8192L) == -1) {
                break;
            }
            jMax = Math.max(jMax, j4);
            b = b2;
            j2 = j3;
        }
        return -1L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() throws IOException {
        if (this.u) {
            return;
        }
        this.u = true;
        this.q.close();
        this.t.c();
    }

    @Override // defpackage.l1g
    public final kbh d() {
        return this.q.d();
    }

    public final qyc g() {
        return new qyc(new tab(this));
    }

    @Override // defpackage.wp1
    public final InputStream g0() {
        return new bp1(this, (byte) 1);
    }

    public final xt1 i(long j) {
        a0(j);
        return this.t.y(j);
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.u;
    }

    public final int l() {
        a0(4L);
        return this.t.E();
    }

    public final int m() {
        a0(4L);
        return ayc.c0(this.t.E());
    }

    @Override // defpackage.wp1
    public final boolean n(long j, xt1 xt1Var) {
        long jA;
        boolean z;
        boolean z2;
        long j2;
        xt1Var.getClass();
        byte[] bArr = xt1Var.q;
        int length = bArr.length;
        if (this.u) {
            ds.r("closed");
            return false;
        }
        if (length < 0 || j < 0 || length > bArr.length) {
            return false;
        }
        if (length == 0) {
            return true;
        }
        long j3 = 1;
        long j4 = j + 1;
        long j5 = length;
        ayc.n(bArr.length, 0L, j5);
        if (this.u) {
            ds.r("closed");
            return false;
        }
        long jMax = j;
        loop0: while (true) {
            dp1 dp1Var = this.t;
            jA = b.a(dp1Var, xt1Var, jMax, j4, length);
            if (jA == -1) {
                long j6 = dp1Var.t;
                z = false;
                z2 = true;
                long j7 = (j6 - j5) + j3;
                if (j7 < j4) {
                    if (j6 < j4) {
                        j2 = j3;
                    } else {
                        int iMax = (int) Math.max(j3, (j6 - j4) + j3);
                        j2 = j3;
                        int iMin = ((int) Math.min(j5, (dp1Var.t - jMax) + j2)) - 1;
                        if (iMax <= iMin) {
                            while (true) {
                                if (!dp1Var.v(dp1Var.t - ((long) iMin), xt1Var, iMin)) {
                                    if (iMin != iMax) {
                                        iMin--;
                                    }
                                }
                            }
                        }
                    }
                    if (this.q.F(dp1Var, 8192L) != -1) {
                        jMax = Math.max(jMax, j7);
                        j4 = j4;
                        j3 = j2;
                    }
                }
                jA = -1;
                break;
            }
            z = false;
            z2 = true;
            break;
        }
        return jA != -1 ? z2 : z;
    }

    public final long p() throws EOFException {
        char c;
        char c2;
        long jE;
        a0(8L);
        dp1 dp1Var = this.t;
        if (dp1Var.t < 8) {
            throw new EOFException();
        }
        q5e q5eVar = dp1Var.q;
        q5eVar.getClass();
        int i = q5eVar.b;
        int i2 = q5eVar.c;
        if (i2 - i < 8) {
            jE = ((((long) dp1Var.E()) & 4294967295L) << 32) | (((long) dp1Var.E()) & 4294967295L);
            c = 24;
            c2 = '(';
        } else {
            byte[] bArr = q5eVar.a;
            c = 24;
            c2 = '(';
            int i3 = i + 7;
            long j = ((((long) bArr[i]) & 255) << 56) | ((((long) bArr[i + 1]) & 255) << 48) | ((((long) bArr[i + 2]) & 255) << 40) | ((((long) bArr[i + 3]) & 255) << 32) | ((((long) bArr[i + 4]) & 255) << 24) | ((((long) bArr[i + 5]) & 255) << 16) | ((((long) bArr[i + 6]) & 255) << 8);
            int i4 = i + 8;
            jE = j | (((long) bArr[i3]) & 255);
            dp1Var.t -= 8;
            if (i4 == i2) {
                dp1Var.q = q5eVar.a();
                t5e.a(q5eVar);
            } else {
                q5eVar.b = i4;
            }
        }
        return (((-72057594037927936L) & jE) >>> 56) | ((71776119061217280L & jE) >>> c2) | ((280375465082880L & jE) >>> c) | ((1095216660480L & jE) >>> 8) | ((4278190080L & jE) << 8) | ((16711680 & jE) << c) | ((65280 & jE) << c2) | ((jE & 255) << 56);
    }

    public final short r() {
        a0(2L);
        return this.t.G();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        dp1 dp1Var = this.t;
        if (dp1Var.t == 0 && this.q.F(dp1Var, 8192L) == -1) {
            return -1;
        }
        return dp1Var.read(byteBuffer);
    }

    public final byte readByte() {
        a0(1L);
        return this.t.readByte();
    }

    @Override // defpackage.wp1
    public final boolean request(long j) {
        dp1 dp1Var;
        if (j < 0) {
            ds.g(tb2.m("byteCount < 0: ", j));
            return false;
        }
        if (this.u) {
            ds.r("closed");
            return false;
        }
        do {
            dp1Var = this.t;
            if (dp1Var.t >= j) {
                return true;
            }
        } while (this.q.F(dp1Var, 8192L) != -1);
        return false;
    }

    public final boolean t() {
        if (this.u) {
            ds.r("closed");
            return false;
        }
        dp1 dp1Var = this.t;
        return dp1Var.t() && this.q.F(dp1Var, 8192L) == -1;
    }

    public final String toString() {
        return "buffer(" + this.q + ')';
    }

    public final short v() {
        a0(2L);
        return this.t.K();
    }

    public final String w(long j) {
        a0(j);
        return this.t.M(j, g52.a);
    }

    public final int y() {
        a0(1L);
        dp1 dp1Var = this.t;
        byte bM = dp1Var.m(0L);
        if ((bM & 224) == 192) {
            a0(2L);
        } else if ((bM & 240) == 224) {
            a0(3L);
        } else if ((bM & 248) == 240) {
            a0(4L);
        }
        return dp1Var.O();
    }

    public final String z(long j) {
        if (j < 0) {
            ds.g(tb2.m("limit < 0: ", j));
            return null;
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jC = c((byte) 10, 0L, j2);
        dp1 dp1Var = this.t;
        if (jC != -1) {
            return b.c(dp1Var, jC);
        }
        if (j2 < Long.MAX_VALUE && request(j2) && dp1Var.m(j2 - 1) == 13 && request(j2 + 1) && dp1Var.m(j2) == 10) {
            return b.c(dp1Var, j2);
        }
        dp1 dp1Var2 = new dp1();
        dp1Var.l(dp1Var2, 0L, Math.min(32L, dp1Var.t));
        throw new EOFException("\\n not found: limit=" + Math.min(dp1Var.t, j) + " content=" + dp1Var2.y(dp1Var2.t).e() + (char) 8230);
    }
}
