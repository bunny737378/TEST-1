package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class o37 implements Comparable, Serializable {
    public static final o37 u = new o37(0, -31557014167219200L);
    public static final o37 v = new o37(999999999, 31556889864403199L);
    public final long q;
    public final int t;

    public o37(int i, long j) {
        this.q = j;
        this.t = i;
        if (-31557014167219200L > j || j >= 31556889864403200L) {
            ds.i("Instant exceeds minimum or maximum instant");
            throw null;
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(o37 o37Var) {
        o37Var.getClass();
        int iT = e77.t(this.q, o37Var.q);
        return iT != 0 ? iT : e77.s(this.t, o37Var.t);
    }

    public final o37 b(long j) {
        return d(uk4.k(j));
    }

    public final long c(o37 o37Var) {
        o37Var.getClass();
        xw2 xw2Var = uk4.t;
        return uk4.h(bki.e0(this.q - o37Var.q, yk4.SECONDS), bki.d0(this.t - o37Var.t, yk4.NANOSECONDS));
    }

    public final o37 d(long j) {
        xw2 xw2Var = uk4.t;
        long jI = uk4.i(j, yk4.SECONDS);
        int iF = uk4.f(j);
        if (jI == 0 && iF == 0) {
            return this;
        }
        long j2 = this.q;
        long j3 = j2 + jI;
        if ((j2 ^ j3) >= 0 || (j2 ^ jI) < 0) {
            return rn3.A(this.t + iF, j3);
        }
        return j > 0 ? v : u;
    }

    public final long e() {
        long j = this.q;
        int i = this.t;
        long j2 = 1000;
        if (j >= 0) {
            if (j != 1) {
                if (j != 0) {
                    long j3 = j * 1000;
                    if (j3 / 1000 != j) {
                        return Long.MAX_VALUE;
                    }
                    j2 = j3;
                } else {
                    j2 = 0;
                }
            }
            long j4 = i / 1000000;
            long j5 = j2 + j4;
            if ((j2 ^ j5) >= 0 || (j2 ^ j4) < 0) {
                return j5;
            }
            return Long.MAX_VALUE;
        }
        long j6 = j + 1;
        if (j6 != 1) {
            if (j6 != 0) {
                long j7 = j6 * 1000;
                if (j7 / 1000 != j6) {
                    return Long.MIN_VALUE;
                }
                j2 = j7;
            } else {
                j2 = 0;
            }
        }
        long j8 = (i / 1000000) - 1000;
        long j9 = j2 + j8;
        if ((j2 ^ j9) >= 0 || (j2 ^ j8) < 0) {
            return j9;
        }
        return Long.MIN_VALUE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o37)) {
            return false;
        }
        o37 o37Var = (o37) obj;
        return this.q == o37Var.q && this.t == o37Var.t;
    }

    public final int hashCode() {
        return (this.t * 51) + Long.hashCode(this.q);
    }

    public final String toString() {
        long j;
        int[] iArr;
        StringBuilder sb = new StringBuilder();
        long j2 = this.q;
        long j3 = j2 / 86400;
        if ((j2 ^ 86400) < 0 && j3 * 86400 != j2) {
            j3--;
        }
        long j4 = j2 % 86400;
        int i = (int) (j4 + ((((j4 ^ 86400) & ((-j4) | j4)) >> 63) & 86400));
        long j5 = 719468 + j3;
        if (j5 < 0) {
            long j6 = ((j3 + 719469) / 146097) - 1;
            j = j6 * 400;
            j5 += (-j6) * 146097;
        } else {
            j = 0;
        }
        long j7 = ((400 * j5) + 591) / 146097;
        long j8 = j5 - ((j7 / 400) + (((j7 / 4) + (365 * j7)) - (j7 / 100)));
        if (j8 < 0) {
            j7--;
            j8 = j5 - ((j7 / 400) + (((j7 / 4) + (365 * j7)) - (j7 / 100)));
        }
        int i2 = (int) j8;
        int i3 = ((i2 * 5) + 2) / 153;
        int i4 = ((i3 + 2) % 12) + 1;
        int i5 = (i2 - (((i3 * 306) + 5) / 10)) + 1;
        int i6 = (int) (j7 + j + ((long) (i3 / 10)));
        int i7 = i / 3600;
        int i8 = i - (i7 * 3600);
        int i9 = i8 / 60;
        int i10 = i8 - (i9 * 60);
        int i11 = 0;
        if (Math.abs(i6) < 1000) {
            StringBuilder sb2 = new StringBuilder();
            if (i6 >= 0) {
                sb2.append(i6 + 10000);
                sb2.deleteCharAt(0).getClass();
            } else {
                sb2.append(i6 - 10000);
                sb2.deleteCharAt(1).getClass();
            }
            sb.append((CharSequence) sb2);
        } else {
            if (i6 >= 10000) {
                sb.append('+');
            }
            sb.append(i6);
        }
        sb.append('-');
        nal.n(sb, sb, i4);
        sb.append('-');
        nal.n(sb, sb, i5);
        sb.append('T');
        nal.n(sb, sb, i7);
        sb.append(':');
        nal.n(sb, sb, i9);
        sb.append(':');
        nal.n(sb, sb, i10);
        int i12 = this.t;
        if (i12 != 0) {
            sb.append('.');
            while (true) {
                iArr = nal.d;
                int i13 = i11 + 1;
                if (i12 % iArr[i13] != 0) {
                    break;
                }
                i11 = i13;
            }
            int i14 = i11 - (i11 % 3);
            String strValueOf = String.valueOf((i12 / iArr[i14]) + iArr[9 - i14]);
            strValueOf.getClass();
            sb.append(strValueOf.substring(1));
        }
        sb.append('Z');
        return sb.toString();
    }
}
