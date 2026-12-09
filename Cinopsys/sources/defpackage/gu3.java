package defpackage;

import android.text.format.DateFormat;
import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.LocalDateTime;
import j$.time.Month;
import j$.time.ZoneId;
import j$.time.format.DateTimeFormatter;
import j$.time.format.TextStyle;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class gu3 {
    public static volatile boolean c;
    public static k3b f;
    public static final gu3 a = new gu3();
    public static final hu b = hu.a;
    public static final long d = yr9.a();
    public static final cvg e = new cvg(new np2(12));

    public static long A() {
        return q37.a.e().e();
    }

    public static String B() {
        return q37.a.e().toString();
    }

    public static long C() {
        return uk4.e(tah.a(d));
    }

    public static o37 D(String str) {
        Object acdVar;
        if (str == null) {
            return null;
        }
        try {
            acdVar = dt3.a((dt3) bt3.a().c(xcg.y1(str).toString()));
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        return (o37) (acdVar instanceof acd ? null : acdVar);
    }

    public static o37 E(String str) {
        str.getClass();
        try {
            try {
                o37 o37Var = o37.u;
                return rn3.J(str);
            } catch (Throwable unused) {
                String string = xcg.y1(str).toString();
                if (edg.w0(string, "Z", false)) {
                    return rn3.a0(ma8.a(oa8.Companion, xcg.N0(string)), vah.b);
                }
                try {
                    return rn3.t(ca8.b(ea8.Companion, xcg.x1(10, str)), vah.b);
                } catch (Throwable unused2) {
                    return null;
                }
            }
        } catch (Throwable unused3) {
            return rn3.t(ca8.b(ea8.Companion, xcg.x1(10, str)), vah.b);
        }
    }

    public static ea8 F(String str) {
        String strM0;
        Integer numP;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        str.getClass();
        try {
            return ca8.b(ea8.Companion, xcg.x1(10, str));
        } catch (Throwable unused) {
            List listL1 = xcg.l1(xcg.y1(str).toString(), new char[]{'/'}, 6);
            ea8 ea8Var = null;
            if (listL1.size() != 3) {
                listL1 = null;
            }
            if (listL1 != null) {
                Integer numP2 = P((String) listL1.get(0));
                if (numP2 == null || 1 > (iIntValue3 = numP2.intValue()) || iIntValue3 >= 13) {
                    numP2 = null;
                }
                Integer numP3 = P((String) listL1.get(1));
                if (numP3 == null || 1 > (iIntValue2 = numP3.intValue()) || iIntValue2 >= 32) {
                    numP3 = null;
                }
                if (xcg.p1((CharSequence) listL1.get(2), '+')) {
                    strM0 = xcg.M0(1, (String) listL1.get(2));
                    int length = strM0.length();
                    if (5 > length || length >= 20) {
                        strM0 = null;
                    }
                } else {
                    Object obj = listL1.get(2);
                    if (((String) obj).length() != 4) {
                        obj = null;
                    }
                    strM0 = (String) obj;
                }
                if (strM0 == null || (numP = P(strM0)) == null || 1 > (iIntValue = numP.intValue()) || iIntValue >= 1000000000) {
                    numP = null;
                }
                if (numP2 != null && numP3 != null && numP != null) {
                    int iIntValue4 = numP.intValue();
                    int iIntValue5 = numP2.intValue();
                    int iIntValue6 = numP3.intValue();
                    int iLengthOfMonth = new egk(numP.intValue(), numP2.intValue()).lengthOfMonth();
                    if (iIntValue6 > iLengthOfMonth) {
                        iIntValue6 = iLengthOfMonth;
                    }
                    ea8Var = new ea8(iIntValue4, iIntValue5, iIntValue6);
                }
            }
            return ea8Var;
        }
    }

    public static Integer G(String str) {
        ea8 ea8VarF;
        if (str == null || xcg.X0(str) || (ea8VarF = F(xcg.y1(str).toString())) == null) {
            return null;
        }
        return Integer.valueOf(ea8VarF.q.getYear());
    }

    public static String H() {
        return b("MMMd", "MMM d");
    }

    public static String I() {
        int i = 0;
        return rn3.t(tl8.A(N(), new zq3(1, i, i, 6)), J()).toString();
    }

    public static vah J() {
        b.getClass();
        of5 of5Var = vah.b;
        return bf3.o();
    }

    public static Long K(String str) {
        o37 o37VarE;
        if (str == null || (o37VarE = E(str)) == null) {
            return null;
        }
        return Long.valueOf(o37VarE.e());
    }

    public static String L(Long l) {
        if (l == null) {
            return null;
        }
        o37 o37Var = o37.u;
        return rn3.z(l.longValue()).toString();
    }

    public static String M() {
        return N().toString();
    }

    public static ea8 N() {
        return rn3.b0(q37.a.e(), J()).a();
    }

    public static ea8 O() {
        of5 of5Var = vah.b;
        of5Var.getClass();
        return rn3.b0(q37.a.e(), of5Var).a();
    }

    public static Integer P(String str) {
        CharSequence charSequenceSubSequence;
        if (str.length() == 0 || str.length() > 19) {
            return null;
        }
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if ('0' > cCharAt || cCharAt >= ':') {
                return null;
            }
        }
        char[] cArr = {'0'};
        int length = str.length();
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                charSequenceSubSequence = "";
                break;
            }
            if (!ze0.t0(cArr, str.charAt(i2))) {
                charSequenceSubSequence = str.subSequence(i2, str.length());
                break;
            }
            i2++;
        }
        String string = charSequenceSubSequence.toString();
        if (string.length() > 9) {
            return null;
        }
        if (string.length() == 0) {
            return 0;
        }
        return Integer.valueOf(Integer.parseInt(string));
    }

    public static vah Q(String str) {
        Object acdVar;
        if (str == null) {
            return null;
        }
        k3b k3bVar = f;
        if (k3bVar != null) {
            String str2 = (String) k3bVar.q;
            vah vahVar = (vah) k3bVar.t;
            if (e77.i(str2, str)) {
                return vahVar;
            }
        }
        try {
            of5 of5Var = vah.b;
            acdVar = bf3.S(str);
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        vah vahVar2 = (vah) (acdVar instanceof acd ? null : acdVar);
        f = new k3b(str, vahVar2);
        return vahVar2;
    }

    public static ea8 a(String str, String str2) {
        if (str == null || xcg.X0(str)) {
            return null;
        }
        String string = xcg.y1(str).toString();
        if (!xcg.L0(string, 'T')) {
            return F(string);
        }
        vah vahVarQ = Q(str2);
        if (vahVarQ == null) {
            return F(string);
        }
        o37 o37VarE = E(string);
        return o37VarE == null ? F(string) : rn3.b0(o37VarE, vahVarQ).a();
    }

    public static String b(String str, String str2) {
        b.getClass();
        String bestDateTimePattern = DateFormat.getBestDateTimePattern(hu.c(), str);
        return bestDateTimePattern == null ? str2 : bestDateTimePattern;
    }

    public static String c(long j, vah vahVar, String str) {
        vahVar.getClass();
        str.getClass();
        o37 o37Var = o37.u;
        LocalDateTime localDateTime = rn3.b0(rn3.z(j), vahVar).q;
        String strD = d(localDateTime.getYear(), 4);
        Month month = localDateTime.getMonth();
        month.getClass();
        String strD2 = d(ck7.D(ez1.Y(month)), 2);
        String strD3 = d(localDateTime.getDayOfMonth(), 2);
        String strD4 = d(localDateTime.getHour(), 2);
        String strD5 = d(localDateTime.getMinute(), 2);
        String strD6 = d(localDateTime.getSecond(), 2);
        StringBuilder sb = new StringBuilder();
        sb.append(strD);
        sb.append(strD2);
        sb.append(strD3);
        sb.append(str);
        sb.append(strD4);
        return tb2.q(sb, strD5, strD6);
    }

    public static final String d(int i, int i2) {
        return xcg.d1(i2, String.valueOf(i));
    }

    public static int e() {
        return N().q.getYear();
    }

    public static String f(String str, String str2) {
        return u(b(str, str2).concat(c ? " 'at' HH:mm" : " 'at' h:mm a"), str.concat(c ? "Hmm" : "hmm"));
    }

    public static String g(String str, String str2) {
        Object acdVar;
        str.getClass();
        str2.getClass();
        String string = xcg.y1(str).toString();
        if (p(string)) {
            try {
                acdVar = ca8.b(ea8.Companion, string);
            } catch (Throwable th) {
                acdVar = new acd(th);
            }
            if (acdVar instanceof acd) {
                acdVar = null;
            }
            ea8 ea8Var = (ea8) acdVar;
            if (ea8Var != null) {
                LocalDate localDate = ea8Var.q;
                String string2 = rn3.a0(new oa8(localDate.getYear(), ck7.D(ea8Var.c()), localDate.getDayOfMonth(), 12, 0), J()).toString();
                vc7 vc7Var = ef8.b;
                return string2;
            }
        }
        return str;
    }

    public static String h(ea8 ea8Var, String str) {
        ea8Var.getClass();
        b.getClass();
        LocalDate localDateOf = LocalDate.of(ea8Var.q.getYear(), ck7.D(ea8Var.c()), ea8Var.q.getDayOfMonth());
        localDateOf.getClass();
        String str2 = localDateOf.format(DateTimeFormatter.ofPattern(str, hu.b));
        str2.getClass();
        return str2;
    }

    public static String i(int i, boolean z) {
        b.getClass();
        String displayName = Month.of(i).getDisplayName(z ? TextStyle.FULL : TextStyle.SHORT, hu.b);
        displayName.getClass();
        return displayName;
    }

    public static String j(o37 o37Var, String str) {
        o37Var.getClass();
        b.getClass();
        return hu.a(o37Var, str);
    }

    public static String k(long j) {
        k3b k3bVar;
        if (j < 60000) {
            j = 60000;
        }
        long j2 = j / 60000;
        long j3 = j / 3600000;
        long j4 = j / 86400000;
        if (j2 < 60) {
            k3bVar = new k3b(Long.valueOf(j2), p2d.t);
        } else {
            k3bVar = j3 < 24 ? new k3b(Long.valueOf(j3), p2d.u) : new k3b(Long.valueOf(j4), p2d.v);
        }
        long jLongValue = ((Number) k3bVar.q).longValue();
        p2d p2dVar = (p2d) k3bVar.t;
        b.getClass();
        return hu.b(jLongValue, p2dVar, false);
    }

    public static String l(long j) {
        k3b k3bVar;
        if (j < 0) {
            j = 0;
        }
        long j2 = j / 1000;
        long j3 = j / 60000;
        long j4 = j / 3600000;
        long j5 = j / 86400000;
        if (j2 < 60) {
            k3bVar = new k3b(Long.valueOf(j2), p2d.q);
        } else if (j3 < 60) {
            k3bVar = new k3b(Long.valueOf(j3), p2d.t);
        } else if (j4 < 24) {
            k3bVar = new k3b(Long.valueOf(j4), p2d.u);
        } else if (j5 < 7) {
            k3bVar = new k3b(Long.valueOf(j5), p2d.v);
        } else if (j5 < 30) {
            k3bVar = new k3b(Long.valueOf(j5 / 7), p2d.w);
        } else {
            k3bVar = j5 < 365 ? new k3b(Long.valueOf(j5 / 30), p2d.x) : new k3b(Long.valueOf(j5 / 365), p2d.y);
        }
        long jLongValue = ((Number) k3bVar.q).longValue();
        p2d p2dVar = (p2d) k3bVar.t;
        b.getClass();
        return hu.b(jLongValue, p2dVar, true);
    }

    public static String m(String str) {
        str.getClass();
        o37 o37VarE = E(str);
        if (o37VarE != null) {
            return h(rn3.b0(o37VarE, J()).a(), v());
        }
        ea8 ea8VarF = F(str);
        if (ea8VarF != null) {
            return h(ea8VarF, v());
        }
        return null;
    }

    public static String n(String str) {
        str.getClass();
        ea8 ea8VarF = F(str);
        if (ea8VarF == null) {
            return null;
        }
        return h(ea8VarF, v());
    }

    public static String o(long j) {
        hu huVar = b;
        o37 o37Var = o37.u;
        o37 o37VarZ = rn3.z(j);
        huVar.getClass();
        o37VarZ.getClass();
        Instant instantOfEpochMilli = Instant.ofEpochMilli(o37VarZ.e());
        instantOfEpochMilli.getClass();
        String str = instantOfEpochMilli.atZone(ZoneId.systemDefault()).toLocalTime().format(hu.c.withLocale(hu.b));
        str.getClass();
        return str;
    }

    public static boolean p(String str) {
        str.getClass();
        if (str.length() != 10) {
            return false;
        }
        Character chValueOf = 4 < str.length() ? Character.valueOf(str.charAt(4)) : null;
        if (chValueOf == null || chValueOf.charValue() != '-') {
            return false;
        }
        Character chValueOf2 = 7 < str.length() ? Character.valueOf(str.charAt(7)) : null;
        return chValueOf2 != null && chValueOf2.charValue() == '-';
    }

    public static boolean q(String str, String str2) {
        Long lK;
        if (str == null || str2 == null || (lK = K(str)) == null) {
            return false;
        }
        long jLongValue = lK.longValue();
        Long lK2 = K(str2);
        return lK2 != null && jLongValue > lK2.longValue();
    }

    public static boolean r(String str, String str2) {
        Long lK;
        if (str == null || str2 == null || (lK = K(str)) == null) {
            return false;
        }
        long jLongValue = lK.longValue();
        Long lK2 = K(str2);
        return lK2 != null && jLongValue >= lK2.longValue();
    }

    public static boolean s(String str) {
        if (str == null) {
            return false;
        }
        if (str.equals("unknown")) {
            return true;
        }
        return edg.E0(str, "1970-01-01", false);
    }

    public static ea8 t(long j) {
        o37 o37Var = o37.u;
        return rn3.b0(rn3.z(j), J()).a();
    }

    public static String u(String str, String str2) {
        String bestDateTimePattern;
        b.getClass();
        return (e77.i(hu.b.getLanguage(), "en") || (bestDateTimePattern = DateFormat.getBestDateTimePattern(hu.c(), str2)) == null) ? str : bestDateTimePattern;
    }

    public static String v() {
        return b("yMMMd", "MMM d, yyyy");
    }

    public static long w() {
        return uk4.d(tah.a(d));
    }

    public static long x() {
        int i = 0;
        return rn3.t(ia8.c(O(), new zq3(i, i, 1, 3)), vah.b).q;
    }

    public static String y(String str, String str2) {
        Object acdVar;
        if (str == null || xcg.X0(str)) {
            return null;
        }
        String string = xcg.y1(str).toString();
        if (!xcg.L0(string, 'T')) {
            return string;
        }
        if (!edg.w0(string, "Z", false)) {
            vah vahVarQ = Q(str2);
            try {
                acdVar = ((dt3) ((s0) e.getValue()).c(string)).b();
            } catch (Throwable th) {
                acdVar = new acd(th);
            }
            if (dcd.a(acdVar) != null) {
                try {
                    acdVar = ma8.a(oa8.Companion, string);
                } catch (Throwable th2) {
                    acdVar = new acd(th2);
                }
            }
            oa8 oa8Var = (oa8) (acdVar instanceof acd ? null : acdVar);
            if (vahVarQ != null && oa8Var != null) {
                return rn3.a0(oa8Var, vahVarQ).toString();
            }
        }
        o37 o37VarE = E(string);
        return o37VarE != null ? o37VarE.toString() : string;
    }

    public static String z(String str) {
        str.getClass();
        return s(str) ? "unknown" : str;
    }
}
