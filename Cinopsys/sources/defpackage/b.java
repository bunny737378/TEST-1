package defpackage;

import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final byte[] a;
    public static final long[] b;

    static {
        byte[] bytes = "0123456789abcdef".getBytes(g52.a);
        bytes.getClass();
        a = bytes;
        b = new long[]{-1, 9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, 999999999, 9999999999L, 99999999999L, 999999999999L, 9999999999999L, 99999999999999L, 999999999999999L, 9999999999999999L, 99999999999999999L, 999999999999999999L, Long.MAX_VALUE};
    }

    public static final long a(dp1 dp1Var, xt1 xt1Var, long j, long j2, int i) {
        q5e q5eVar;
        long j3 = j;
        long j4 = j2;
        xt1Var.getClass();
        long j5 = i;
        ayc.n(xt1Var.d(), 0L, j5);
        if (i <= 0) {
            ds.i("byteCount == 0");
            return 0L;
        }
        if (j3 < 0) {
            ds.g(tb2.m("fromIndex < 0: ", j3));
            return 0L;
        }
        if (j3 > j4) {
            StringBuilder sbU = bjb.u(j3, "fromIndex > toIndex: ", " > ");
            sbU.append(j4);
            throw new IllegalArgumentException(sbU.toString().toString());
        }
        long j6 = dp1Var.t;
        if (j4 > j6) {
            j4 = j6;
        }
        if (j3 == j4 || (q5eVar = dp1Var.q) == null) {
            return -1L;
        }
        long j7 = 0;
        if (j6 - j3 < j3) {
            while (j6 > j3) {
                q5eVar = q5eVar.g;
                q5eVar.getClass();
                j6 -= (long) (q5eVar.c - q5eVar.b);
            }
            byte[] bArrH = xt1Var.h();
            byte b2 = bArrH[0];
            long jMin = Math.min(j4, (dp1Var.t - j5) + 1);
            while (j6 < jMin) {
                byte[] bArr = q5eVar.a;
                int iMin = (int) Math.min(q5eVar.c, (((long) q5eVar.b) + jMin) - j6);
                for (int i2 = (int) ((((long) q5eVar.b) + j3) - j6); i2 < iMin; i2++) {
                    if (bArr[i2] == b2 && b(q5eVar, i2 + 1, bArrH, 1, i)) {
                        return ((long) (i2 - q5eVar.b)) + j6;
                    }
                }
                j6 += (long) (q5eVar.c - q5eVar.b);
                q5eVar = q5eVar.f;
                q5eVar.getClass();
                j3 = j6;
            }
            return -1L;
        }
        while (true) {
            long j8 = j7 + ((long) (q5eVar.c - q5eVar.b));
            if (j8 > j3) {
                break;
            }
            q5eVar = q5eVar.f;
            q5eVar.getClass();
            j7 = j8;
        }
        byte[] bArrH2 = xt1Var.h();
        byte b3 = bArrH2[0];
        long jMin2 = Math.min(j4, (dp1Var.t - j5) + 1);
        while (j7 < jMin2) {
            byte[] bArr2 = q5eVar.a;
            int iMin2 = (int) Math.min(q5eVar.c, (((long) q5eVar.b) + jMin2) - j7);
            for (int i3 = (int) ((((long) q5eVar.b) + j3) - j7); i3 < iMin2; i3++) {
                if (bArr2[i3] == b3 && b(q5eVar, i3 + 1, bArrH2, 1, i)) {
                    return ((long) (i3 - q5eVar.b)) + j7;
                }
            }
            j7 += (long) (q5eVar.c - q5eVar.b);
            q5eVar = q5eVar.f;
            q5eVar.getClass();
            j3 = j7;
        }
        return -1L;
    }

    public static final boolean b(q5e q5eVar, int i, byte[] bArr, int i2, int i3) {
        q5eVar.getClass();
        int i4 = q5eVar.c;
        byte[] bArr2 = q5eVar.a;
        while (i2 < i3) {
            if (i == i4) {
                q5eVar = q5eVar.f;
                q5eVar.getClass();
                byte[] bArr3 = q5eVar.a;
                bArr2 = bArr3;
                i = q5eVar.b;
                i4 = q5eVar.c;
            }
            if (bArr2[i] != bArr[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    public static final String c(dp1 dp1Var, long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (dp1Var.m(j2) == 13) {
                String strM = dp1Var.M(j2, g52.a);
                dp1Var.R(2L);
                return strM;
            }
        }
        String strM2 = dp1Var.M(j, g52.a);
        dp1Var.R(1L);
        return strM2;
    }
}
