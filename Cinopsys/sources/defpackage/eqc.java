package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class eqc {
    public static final dqc q = new dqc();
    public static final x2 t;

    static {
        Integer num = g97.a;
        t = (num == null || num.intValue() >= 34) ? new lkb() : new n35();
    }

    public int a(int i) {
        return t.a(i);
    }

    public int b() {
        return t.b();
    }

    public int c(int i) {
        return d(i);
    }

    public int d(int i) {
        int iB;
        int i2;
        fcb.w(i);
        if (i > 0 || i == Integer.MIN_VALUE) {
            if (((-i) & i) == i) {
                return a(fcb.B(i));
            }
            do {
                iB = b() >>> 1;
                i2 = iB % i;
            } while ((i - 1) + (iB - i2) < 0);
            return i2;
        }
        while (true) {
            int iB2 = b();
            if (iB2 >= 0 && iB2 < i) {
                return iB2;
            }
        }
    }

    public long e() {
        return (((long) b()) << 32) + ((long) b());
    }

    public long f(long j, long j2) {
        long jE;
        long j3;
        long jB;
        int iB;
        fcb.x(j, j2);
        long j4 = j2 - j;
        if (j4 > 0) {
            if (((-j4) & j4) == j4) {
                int i = (int) j4;
                int i2 = (int) (j4 >>> 32);
                if (i != 0) {
                    iB = a(fcb.B(i));
                } else if (i2 == 1) {
                    iB = b();
                } else {
                    jB = (((long) b()) & 4294967295L) + (((long) a(fcb.B(i2))) << 32);
                }
                jB = ((long) iB) & 4294967295L;
            } else {
                do {
                    jE = e() >>> 1;
                    j3 = jE % j4;
                } while ((j4 - 1) + (jE - j3) < 0);
                jB = j3;
            }
            return j + jB;
        }
        while (true) {
            long jE2 = e();
            if (j <= jE2 && jE2 < j2) {
                return jE2;
            }
        }
    }

    public long g() {
        return f(0L, 1000L);
    }
}
