package defpackage;

import java.io.Closeable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class ap1 implements Closeable {
    public dp1 q;
    public boolean t;
    public q5e u;
    public long v;
    public byte[] w;
    public int x;
    public int y;

    public final int c(long j) {
        dp1 dp1Var = this.q;
        if (dp1Var == null) {
            ds.r("not attached to a buffer");
            return 0;
        }
        if (j >= -1) {
            long j2 = dp1Var.t;
            if (j <= j2) {
                if (j == -1 || j == j2) {
                    this.u = null;
                    this.v = j;
                    this.w = null;
                    this.x = -1;
                    this.y = -1;
                    return -1;
                }
                q5e q5eVar = dp1Var.q;
                q5e q5eVar2 = this.u;
                long j3 = 0;
                if (q5eVar2 != null) {
                    long j4 = this.v - ((long) (this.x - q5eVar2.b));
                    if (j4 > j) {
                        q5eVar2 = q5eVar;
                        q5eVar = q5eVar2;
                        j2 = j4;
                    } else {
                        j3 = j4;
                    }
                } else {
                    q5eVar2 = q5eVar;
                }
                if (j2 - j > j - j3) {
                    while (true) {
                        q5eVar2.getClass();
                        long j5 = ((long) (q5eVar2.c - q5eVar2.b)) + j3;
                        if (j < j5) {
                            break;
                        }
                        q5eVar2 = q5eVar2.f;
                        j3 = j5;
                    }
                } else {
                    while (j2 > j) {
                        q5eVar.getClass();
                        q5eVar = q5eVar.g;
                        q5eVar.getClass();
                        j2 -= (long) (q5eVar.c - q5eVar.b);
                    }
                    q5eVar2 = q5eVar;
                    j3 = j2;
                }
                if (this.t) {
                    q5eVar2.getClass();
                    if (q5eVar2.d) {
                        byte[] bArr = q5eVar2.a;
                        q5e q5eVar3 = new q5e(Arrays.copyOf(bArr, bArr.length), q5eVar2.b, q5eVar2.c, false, true);
                        if (dp1Var.q == q5eVar2) {
                            dp1Var.q = q5eVar3;
                        }
                        q5eVar2.b(q5eVar3);
                        q5e q5eVar4 = q5eVar3.g;
                        q5eVar4.getClass();
                        q5eVar4.a();
                        q5eVar2 = q5eVar3;
                    }
                }
                this.u = q5eVar2;
                this.v = j;
                q5eVar2.getClass();
                this.w = q5eVar2.a;
                int i = q5eVar2.b + ((int) (j - j3));
                this.x = i;
                int i2 = q5eVar2.c;
                this.y = i2;
                return i2 - i;
            }
        }
        StringBuilder sbU = bjb.u(j, "offset=", " > size=");
        sbU.append(dp1Var.t);
        throw new ArrayIndexOutOfBoundsException(sbU.toString());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.q == null) {
            ds.r("not attached to a buffer");
            return;
        }
        this.q = null;
        this.u = null;
        this.v = -1L;
        this.w = null;
        this.x = -1;
        this.y = -1;
    }
}
