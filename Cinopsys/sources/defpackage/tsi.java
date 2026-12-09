package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class tsi {
    public static final z1d a = new z1d("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");
    public static final z1d b = new z1d("%(?![0-9A-Fa-f]{2})");
    public static final z1d c = new z1d("^[a-zA-Z][a-zA-Z0-9+\\-.]*:");

    public static final String a(String str, String str2, boolean z, boolean z2) {
        int iCharAt;
        Object lcVar;
        int i;
        str.getClass();
        StringBuilder sb = new StringBuilder(str.length());
        int i2 = 0;
        boolean z3 = false;
        while (i2 < str.length()) {
            int i3 = (Character.isHighSurrogate(str.charAt(i2)) && (i = i2 + 1) < str.length() && Character.isLowSurrogate(str.charAt(i))) ? 2 : 1;
            if (i3 == 2) {
                iCharAt = (str.charAt(i2 + 1) - 56320) + ((str.charAt(i2) - 55296) << 10) + 65536;
            } else {
                iCharAt = str.charAt(i2);
            }
            ic icVar = ic.a;
            jc jcVar = jc.a;
            kc kcVar = kc.a;
            if (z && d(iCharAt)) {
                lcVar = kcVar;
            } else {
                if (iCharAt == 32 && str2.equals(" !\"#$&'()+,/:;<=>?@[\\]^`{|}~")) {
                    lcVar = new lc("+");
                } else if (iCharAt == 43 && z2) {
                    lcVar = new lc(z ? "+" : "%2B");
                } else {
                    lcVar = (iCharAt < 32 || iCharAt == 127 || iCharAt >= 128 || (iCharAt < 128 && xcg.L0(str2, (char) iCharAt)) || (iCharAt == 37 && !z)) ? icVar : jcVar;
                }
            }
            if (lcVar.equals(jcVar)) {
                sb.append((CharSequence) str, i2, i2 + i3);
            } else if (!lcVar.equals(kcVar)) {
                if (lcVar instanceof lc) {
                    sb.append(((lc) lcVar).a);
                } else {
                    if (!lcVar.equals(icVar)) {
                        qp3.c();
                        return null;
                    }
                    e(str.substring(i2, i2 + i3), sb);
                }
            }
            z3 = z3 || !lcVar.equals(jcVar);
            i2 += i3;
        }
        return z3 ? sb.toString() : str;
    }

    public static /* synthetic */ String b(int i, String str, String str2) {
        return a(str, str2, (i & 2) == 0, (i & 4) == 0);
    }

    public static final String c(String str) {
        str.getClass();
        return "/".concat(xcg.t1(xcg.q1('/', xcg.r1(str, "://", str), ""), '?'));
    }

    public static final boolean d(int i) {
        return i == 9 || i == 10 || i == 12 || i == 13;
    }

    public static final void e(String str, StringBuilder sb) {
        char cCharAt;
        if (str.length() == 1 && 55296 <= (cCharAt = str.charAt(0)) && cCharAt < 57344) {
            str = "?";
        }
        for (byte b2 : edg.v0(str)) {
            sb.append('%');
            sb.append("0123456789ABCDEF".charAt((b2 & 255) >> 4));
            sb.append("0123456789ABCDEF".charAt(b2 & 15));
        }
    }
}
