package defpackage;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class fu7 extends cq5 {
    public final long t;
    public final boolean u;
    public long v;

    public fu7(l1g l1gVar, long j, boolean z) {
        super(l1gVar);
        this.t = j;
        this.u = z;
        if (j >= 0) {
            return;
        }
        ds.g(tb2.m("byteCount < 0: ", j));
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002b  */
    /* JADX WARN: Code duplicated, block: B:15:0x0037 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x003a  */
    /* JADX WARN: Code duplicated, block: B:19:0x004d  */
    /* JADX WARN: Code duplicated, block: B:21:0x0057 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0058  */
    @Override // defpackage.cq5, defpackage.l1g
    public final long F(dp1 dp1Var, long j) throws IOException {
        long jF;
        long j2;
        dp1Var.getClass();
        long j3 = this.v;
        long j4 = this.t;
        long j5 = j4 - j3;
        if (j5 < 0) {
            StringBuilder sbU = bjb.u(j4, "expected ", " bytes but got ");
            sbU.append(this.v);
            throw new IOException(sbU.toString());
        }
        if (this.u) {
            j5++;
            if (j <= j5) {
                j5 = j;
            }
            jF = this.q.F(dp1Var, j5);
            if (jF == -1) {
                long j6 = this.v + jF;
                this.v = j6;
                j2 = j6 - j4;
                if (j2 <= 0) {
                    return jF;
                }
                long j7 = dp1Var.t - j2;
                dp1 dp1Var2 = new dp1();
                dp1Var2.i0(dp1Var);
                dp1Var.V(dp1Var2, j7);
                dp1Var2.c();
                StringBuilder sbU2 = bjb.u(j4, "expected ", " bytes but got ");
                sbU2.append(this.v);
                throw new IOException(sbU2.toString());
            }
            if (j5 != 0) {
                StringBuilder sbU3 = bjb.u(j4, "expected ", " bytes but got ");
                sbU3.append(this.v);
                throw new EOFException(sbU3.toString());
            }
        } else if (j5 != 0) {
            if (j <= j5) {
                j5 = j;
            }
            jF = this.q.F(dp1Var, j5);
            if (jF == -1) {
                long j8 = this.v + jF;
                this.v = j8;
                j2 = j8 - j4;
                if (j2 <= 0) {
                    return jF;
                }
                long j9 = dp1Var.t - j2;
                dp1 dp1Var3 = new dp1();
                dp1Var3.i0(dp1Var);
                dp1Var.V(dp1Var3, j9);
                dp1Var3.c();
                StringBuilder sbU4 = bjb.u(j4, "expected ", " bytes but got ");
                sbU4.append(this.v);
                throw new IOException(sbU4.toString());
            }
            if (j5 != 0) {
                StringBuilder sbU5 = bjb.u(j4, "expected ", " bytes but got ");
                sbU5.append(this.v);
                throw new EOFException(sbU5.toString());
            }
        }
        return -1L;
    }
}
