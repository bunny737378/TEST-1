package defpackage;

import java.io.EOFException;
import java.io.Flushable;

/* JADX INFO: loaded from: classes.dex */
public final class ep1 implements m1g, AutoCloseable, Flushable {
    public p5e q;
    public p5e t;
    public long u;

    public final void B(byte b) {
        p5e p5eVarW = w(1);
        byte[] bArr = p5eVarW.a;
        int i = p5eVarW.c;
        p5eVarW.c = i + 1;
        bArr[i] = b;
        this.u++;
    }

    @Override // defpackage.m1g
    public final void a0(long j) throws EOFException {
        if (j < 0) {
            ds.g(tb2.m("byteCount: ", j));
            return;
        }
        if (this.u >= j) {
            return;
        }
        throw new EOFException("Buffer doesn't contain required number of bytes (size: " + this.u + ", required: " + j + ')');
    }

    public final byte c(long j) {
        long j2 = 0;
        if (j < 0 || j >= this.u) {
            ds.l(cg5.q(bjb.u(j, "position (", ") is not within the range [0..size("), this.u, "))"));
            return (byte) 0;
        }
        p5e p5eVar = this.q;
        if (j == 0) {
            p5eVar.getClass();
            return p5eVar.a[p5eVar.b];
        }
        p5eVar.getClass();
        long j3 = this.u;
        if (j3 - j < j) {
            p5e p5eVar2 = this.t;
            while (p5eVar2 != null && j3 > j) {
                j3 -= (long) (p5eVar2.c - p5eVar2.b);
                if (j3 <= j) {
                    break;
                }
                p5eVar2 = p5eVar2.g;
            }
            p5eVar2.getClass();
            return p5eVar2.a[p5eVar2.b + ((int) (j - j3))];
        }
        p5e p5eVar3 = this.q;
        while (p5eVar3 != null) {
            long j4 = ((long) (p5eVar3.c - p5eVar3.b)) + j2;
            if (j4 > j) {
                break;
            }
            p5eVar3 = p5eVar3.f;
            j2 = j4;
        }
        p5eVar3.getClass();
        return p5eVar3.a[p5eVar3.b + ((int) (j - j2))];
    }

    public final int g(byte[] bArr, int i, int i2) {
        bArr.getClass();
        qgl.s(bArr.length, i, i2);
        p5e p5eVar = this.q;
        if (p5eVar == null) {
            return -1;
        }
        int iMin = Math.min(i2 - i, p5eVar.b());
        int i3 = (i + iMin) - i;
        byte[] bArr2 = p5eVar.a;
        int i4 = p5eVar.b;
        ze0.x0(i, i4, i4 + i3, bArr2, bArr);
        p5eVar.b += i3;
        this.u -= (long) iMin;
        if (p5eVar.b() == 0) {
            l();
        }
        return iMin;
    }

    public final void i(ep1 ep1Var, long j) throws EOFException {
        ep1Var.getClass();
        if (j < 0) {
            ds.g(bjb.k(j, "byteCount (", ") < 0"));
            return;
        }
        long j2 = this.u;
        if (j2 >= j) {
            ep1Var.z(this, j);
        } else {
            ep1Var.z(this, j2);
            throw new EOFException(cg5.q(bjb.u(j, "Buffer exhausted before writing ", " bytes. Only "), this.u, " bytes were written."));
        }
    }

    public final void l() {
        p5e p5eVar = this.q;
        p5eVar.getClass();
        p5e p5eVar2 = p5eVar.f;
        this.q = p5eVar2;
        if (p5eVar2 == null) {
            this.t = null;
        } else {
            p5eVar2.g = null;
        }
        p5eVar.f = null;
        u5e.a(p5eVar);
    }

    public final /* synthetic */ void m() {
        p5e p5eVar = this.t;
        p5eVar.getClass();
        p5e p5eVar2 = p5eVar.g;
        this.t = p5eVar2;
        if (p5eVar2 == null) {
            this.q = null;
        } else {
            p5eVar2.f = null;
        }
        p5eVar.g = null;
        u5e.a(p5eVar);
    }

    public final void p(long j) {
        if (j < 0) {
            ds.g(bjb.k(j, "byteCount (", ") < 0"));
            return;
        }
        long j2 = j;
        while (j2 > 0) {
            p5e p5eVar = this.q;
            if (p5eVar == null) {
                throw new EOFException(bjb.k(j, "Buffer exhausted before skipping ", " bytes."));
            }
            int iMin = (int) Math.min(j2, p5eVar.c - p5eVar.b);
            long j3 = iMin;
            this.u -= j3;
            j2 -= j3;
            int i = p5eVar.b + iMin;
            p5eVar.b = i;
            if (i == p5eVar.c) {
                l();
            }
        }
    }

    public final long r(xxc xxcVar) {
        xxcVar.getClass();
        long j = 0;
        while (true) {
            long jU = xxcVar.u(this, 8192L);
            if (jU == -1) {
                return j;
            }
            j += jU;
        }
    }

    @Override // defpackage.m1g
    public final byte readByte() throws EOFException {
        p5e p5eVar = this.q;
        if (p5eVar == null) {
            throw new EOFException("Buffer doesn't contain required number of bytes (size: " + this.u + ", required: 1)");
        }
        int iB = p5eVar.b();
        if (iB == 0) {
            l();
            return readByte();
        }
        byte[] bArr = p5eVar.a;
        int i = p5eVar.b;
        p5eVar.b = i + 1;
        byte b = bArr[i];
        this.u--;
        if (iB == 1) {
            l();
        }
        return b;
    }

    @Override // defpackage.m1g
    public final boolean request(long j) {
        if (j >= 0) {
            return this.u >= j;
        }
        ds.g(bjb.k(j, "byteCount: ", " < 0"));
        return false;
    }

    @Override // defpackage.m1g
    public final boolean t() {
        return this.u == 0;
    }

    public final String toString() {
        long j = this.u;
        if (j == 0) {
            return "Buffer(size=0)";
        }
        int iMin = (int) Math.min(64L, j);
        StringBuilder sb = new StringBuilder((iMin << 1) + (this.u > 64 ? 1 : 0));
        int i = 0;
        for (p5e p5eVar = this.q; p5eVar != null; p5eVar = p5eVar.f) {
            okb okbVar = dbg.b;
            int i2 = 0;
            while (i < iMin && i2 < p5eVar.b()) {
                int i3 = i2 + 1;
                byte b = p5eVar.a[p5eVar.b + i2];
                i++;
                char[] cArr = qgl.d;
                sb.append(cArr[(b >> 4) & 15]);
                sb.append(cArr[b & 15]);
                i2 = i3;
            }
        }
        if (this.u > 64) {
            sb.append((char) 8230);
        }
        return "Buffer(size=" + this.u + " hex=" + ((Object) sb) + ')';
    }

    @Override // defpackage.xxc
    public final long u(ep1 ep1Var, long j) {
        ep1Var.getClass();
        if (j < 0) {
            ds.g(bjb.k(j, "byteCount (", ") < 0"));
            return 0L;
        }
        long j2 = this.u;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        ep1Var.z(this, j);
        return j;
    }

    public final long v(ep1 ep1Var) {
        ep1Var.getClass();
        long j = this.u;
        if (j > 0) {
            ep1Var.z(this, j);
        }
        return j;
    }

    public final /* synthetic */ p5e w(int i) {
        if (i < 1 || i > 8192) {
            ds.g(tb2.k(i, "unexpected capacity (", "), should be in range [1, 8192]"));
            return null;
        }
        p5e p5eVar = this.t;
        if (p5eVar == null) {
            p5e p5eVarB = u5e.b();
            this.q = p5eVarB;
            this.t = p5eVarB;
            return p5eVarB;
        }
        if (p5eVar.c + i <= 8192 && p5eVar.e) {
            return p5eVar;
        }
        p5e p5eVarB2 = u5e.b();
        p5eVar.d(p5eVarB2);
        this.t = p5eVarB2;
        return p5eVarB2;
    }

    public final void y(int i, byte[] bArr) {
        bArr.getClass();
        qgl.s(bArr.length, 0L, i);
        int i2 = 0;
        while (i2 < i) {
            p5e p5eVarW = w(1);
            int iMin = Math.min(i - i2, p5eVarW.a()) + i2;
            ze0.x0(p5eVarW.c, i2, iMin, bArr, p5eVarW.a);
            p5eVarW.c = (iMin - i2) + p5eVarW.c;
            i2 = iMin;
        }
        this.u += (long) i;
    }

    public final void z(ep1 ep1Var, long j) {
        p5e p5eVarB;
        if (ep1Var == this) {
            ds.i("source == this");
            return;
        }
        qgl.y(ep1Var.u, j);
        while (j > 0) {
            p5e p5eVar = ep1Var.q;
            p5eVar.getClass();
            int i = 0;
            if (j < p5eVar.b()) {
                p5e p5eVar2 = this.t;
                if (p5eVar2 != null && p5eVar2.e) {
                    long j2 = ((long) p5eVar2.c) + j;
                    q1d q1dVar = p5eVar2.d;
                    if (j2 - ((long) (q1dVar != null ? q1dVar.b() : false ? 0 : p5eVar2.b)) <= 8192) {
                        p5e p5eVar3 = ep1Var.q;
                        p5eVar3.getClass();
                        p5eVar3.f(p5eVar2, (int) j);
                        ep1Var.u -= j;
                        this.u += j;
                        return;
                    }
                }
                p5e p5eVar4 = ep1Var.q;
                p5eVar4.getClass();
                int i2 = (int) j;
                if (i2 <= 0 || i2 > p5eVar4.c - p5eVar4.b) {
                    ds.i("byteCount out of range");
                    return;
                }
                if (i2 >= 1024) {
                    p5eVarB = p5eVar4.e();
                } else {
                    p5eVarB = u5e.b();
                    byte[] bArr = p5eVar4.a;
                    byte[] bArr2 = p5eVarB.a;
                    int i3 = p5eVar4.b;
                    ze0.x0(0, i3, i3 + i2, bArr, bArr2);
                }
                p5eVarB.c = p5eVarB.b + i2;
                p5eVar4.b += i2;
                p5e p5eVar5 = p5eVar4.g;
                if (p5eVar5 != null) {
                    p5eVar5.d(p5eVarB);
                } else {
                    p5eVarB.f = p5eVar4;
                    p5eVar4.g = p5eVarB;
                }
                ep1Var.q = p5eVarB;
            }
            p5e p5eVar6 = ep1Var.q;
            p5eVar6.getClass();
            long jB = p5eVar6.b();
            p5e p5eVarC = p5eVar6.c();
            ep1Var.q = p5eVarC;
            if (p5eVarC == null) {
                ep1Var.t = null;
            }
            if (this.q == null) {
                this.q = p5eVar6;
                this.t = p5eVar6;
            } else {
                p5e p5eVar7 = this.t;
                p5eVar7.getClass();
                p5eVar7.d(p5eVar6);
                p5e p5eVar8 = p5eVar6.g;
                if (p5eVar8 == null) {
                    ds.r("cannot compact");
                    return;
                }
                if (p5eVar8.e) {
                    int i4 = p5eVar6.c - p5eVar6.b;
                    int i5 = 8192 - p5eVar8.c;
                    p5eVar8.getClass();
                    q1d q1dVar2 = p5eVar8.d;
                    if (!(q1dVar2 != null ? q1dVar2.b() : false)) {
                        p5e p5eVar9 = p5eVar6.g;
                        p5eVar9.getClass();
                        i = p5eVar9.b;
                    }
                    if (i4 <= i5 + i) {
                        p5e p5eVar10 = p5eVar6.g;
                        p5eVar10.getClass();
                        p5eVar6.f(p5eVar10, i4);
                        if (p5eVar6.c() != null) {
                            ds.r("Check failed.");
                            return;
                        } else {
                            u5e.a(p5eVar6);
                            p5eVar6 = p5eVar10;
                        }
                    }
                }
                this.t = p5eVar6;
                if (p5eVar6.g == null) {
                    this.q = p5eVar6;
                }
            }
            ep1Var.u -= jB;
            this.u += jB;
            j -= jB;
        }
    }

    @Override // defpackage.m1g
    public final ep1 b() {
        return this;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }

    @Override // java.io.Flushable
    public final void flush() {
    }
}
