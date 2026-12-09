package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class uk4 implements Comparable {
    public static final xw2 t = new xw2((byte) 7);
    public static final long u = bki.s(4611686018427387903L);
    public static final long v = bki.s(-4611686018427387903L);
    public static final long w = 9223372036854759646L;
    public final long q;

    public /* synthetic */ uk4(long j) {
        this.q = j;
    }

    public static final long a(long j, long j2) {
        long j3 = j2 / 1000000;
        long jE = bki.e(j, j3);
        if (-4611686018426L > jE || jE >= 4611686018427L) {
            return bki.s(jE);
        }
        return bki.t((jE * 1000000) + (j2 - (j3 * 1000000)));
    }

    public static final void b(StringBuilder sb, int i, int i2, int i3, String str, boolean z) {
        sb.append(i);
        if (i2 != 0) {
            sb.append('.');
            String strD1 = xcg.d1(i3, String.valueOf(i2));
            int i4 = -1;
            int length = strD1.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i5 = length - 1;
                    if (strD1.charAt(length) == '0') {
                        if (i5 < 0) {
                            break;
                        } else {
                            length = i5;
                        }
                    } else {
                        i4 = length;
                        break;
                    }
                }
            }
            int i6 = i4 + 1;
            if (z || i6 >= 3) {
                sb.append((CharSequence) strD1, 0, ((i4 + 3) / 3) * 3);
            } else {
                sb.append((CharSequence) strD1, 0, i6);
            }
        }
        sb.append(str);
    }

    public static int c(long j, long j2) {
        long j3 = j ^ j2;
        if (j3 < 0 || (((int) j3) & 1) == 0) {
            return e77.t(j, j2);
        }
        int i = (((int) j) & 1) - (((int) j2) & 1);
        return j < 0 ? -i : i;
    }

    public static final long d(long j) {
        return ((((int) j) & 1) != 1 || g(j)) ? i(j, yk4.MILLISECONDS) : j >> 1;
    }

    public static final long e(long j) {
        long j2 = j >> 1;
        if ((((int) j) & 1) == 0) {
            return j2;
        }
        if (j2 > 9223372036854L) {
            return Long.MAX_VALUE;
        }
        if (j2 < -9223372036854L) {
            return Long.MIN_VALUE;
        }
        return j2 * 1000000;
    }

    public static final int f(long j) {
        if (g(j)) {
            return 0;
        }
        int i = ((int) j) & 1;
        long j2 = j >> 1;
        return (int) (i == 1 ? (j2 % 1000) * 1000000 : j2 % 1000000000);
    }

    public static final boolean g(long j) {
        return j == u || j == v;
    }

    public static final long h(long j, long j2) {
        int i = ((int) j) & 1;
        if (i != (((int) j2) & 1)) {
            return i == 1 ? a(j >> 1, j2 >> 1) : a(j2 >> 1, j >> 1);
        }
        long j3 = j >> 1;
        long j4 = j2 >> 1;
        if (i == 0) {
            long j5 = j3 + j4;
            return (-4611686018426999999L > j5 || j5 >= 4611686018427000000L) ? bki.s(j5 / 1000000) : bki.t(j5);
        }
        long jE = bki.e(j3, j4);
        if (jE == 9223372036854759646L) {
            ds.i("Summing infinite durations of different signs yields an undefined result.");
            return 0L;
        }
        if (jE == 4611686018427387903L || jE == -4611686018427387903L) {
            return bki.s(jE);
        }
        return (-4611686018426L > jE || jE >= 4611686018427L) ? bki.s(zsk.v(jE, -4611686018427387903L, 4611686018427387903L)) : bki.t(jE * 1000000);
    }

    public static final long i(long j, yk4 yk4Var) {
        if (j == u) {
            return Long.MAX_VALUE;
        }
        if (j == v) {
            return Long.MIN_VALUE;
        }
        return yk4Var.q.convert(j >> 1, ((((int) j) & 1) == 0 ? yk4.NANOSECONDS : yk4.MILLISECONDS).q);
    }

    public static String j(long j) {
        if (j == 0) {
            return "0s";
        }
        if (j == u) {
            return "Infinity";
        }
        if (j == v) {
            return "-Infinity";
        }
        int i = 0;
        boolean z = j < 0;
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append('-');
        }
        if (j < 0) {
            j = k(j);
        }
        long jI = i(j, yk4.DAYS);
        int i2 = g(j) ? 0 : (int) (i(j, yk4.HOURS) % 24);
        int i3 = g(j) ? 0 : (int) (i(j, yk4.MINUTES) % 60);
        int i4 = g(j) ? 0 : (int) (i(j, yk4.SECONDS) % 60);
        int iF = f(j);
        boolean z2 = jI != 0;
        boolean z3 = i2 != 0;
        boolean z4 = i3 != 0;
        boolean z5 = (i4 == 0 && iF == 0) ? false : true;
        if (z2) {
            sb.append(jI);
            sb.append('d');
            i = 1;
        }
        if (z3 || (z2 && (z4 || z5))) {
            int i5 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(i2);
            sb.append('h');
            i = i5;
        }
        if (z4 || (z5 && (z3 || z2))) {
            int i6 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(i3);
            sb.append('m');
            i = i6;
        }
        if (z5) {
            int i7 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            if (i4 != 0 || z2 || z3 || z4) {
                b(sb, i4, iF, 9, "s", false);
            } else if (iF >= 1000000) {
                b(sb, iF / 1000000, iF % 1000000, 6, "ms", false);
            } else if (iF >= 1000) {
                b(sb, iF / 1000, iF % 1000, 3, "us", false);
            } else {
                sb.append(iF);
                sb.append("ns");
            }
            i = i7;
        }
        if (z && i > 1) {
            sb.insert(1, '(').append(')');
        }
        return sb.toString();
    }

    public static final long k(long j) {
        long j2 = ((-(j >> 1)) << 1) + ((long) (((int) j) & 1));
        int i = wk4.a;
        return j2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return c(this.q, ((uk4) obj).q);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof uk4) {
            return this.q == ((uk4) obj).q;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.q);
    }

    public final String toString() {
        return j(this.q);
    }
}
