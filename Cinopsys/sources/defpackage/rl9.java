package defpackage;

import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class rl9 {
    public static final long a;
    public static final long b;
    public static final Set c;

    static {
        xw2 xw2Var = uk4.t;
        yk4 yk4Var = yk4.HOURS;
        a = uk4.d(bki.d0(24, yk4Var));
        b = uk4.d(bki.d0(1, yk4Var));
        c = ze0.f1(new String[]{"ended", "canceled", "cancelled"});
    }

    public static long a(long j, long j2, long j3) {
        return (j - j2) + j3;
    }

    public static long b(long j, long j2, String str) {
        str.getClass();
        long jMin = Math.min(a, j2 / 2);
        if (jMin <= 0) {
            return j;
        }
        long jHashCode = ((long) str.hashCode()) % jMin;
        return j - (jHashCode + (jMin & (((jHashCode ^ jMin) & ((-jHashCode) | jHashCode)) >> 63)));
    }

    public static long c(long j, long j2, long j3, String str) {
        if (str != null && !xcg.X0(str)) {
            gu3 gu3Var = gu3.a;
            ea8 ea8VarO = gu3.O();
            eu3.Companion.getClass();
            if (str.compareTo(tl8.z(ea8VarO, 90, eu3.a).toString()) <= 0) {
                j2 = j3;
            }
        }
        return (j - j2) + b;
    }

    public static long d(long j, long j2, long j3, String str) {
        String lowerCase;
        Set set = c;
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        } else {
            lowerCase = null;
        }
        if (ql2.E0(set, lowerCase)) {
            j2 = j3;
        }
        return (j - j2) + b;
    }
}
