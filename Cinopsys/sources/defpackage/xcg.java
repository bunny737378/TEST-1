package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class xcg extends edg {
    public static String A1(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        str.getClass();
        int length = str.length() - 1;
        if (length < 0) {
            charSequenceSubSequence = "";
            break;
        }
        while (true) {
            int i = length - 1;
            if (!ze0.t0(cArr, str.charAt(length))) {
                charSequenceSubSequence = str.subSequence(0, length + 1);
                break;
            }
            if (i < 0) {
                charSequenceSubSequence = "";
                break;
            }
            length = i;
        }
        return charSequenceSubSequence.toString();
    }

    public static CharSequence B1(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!jn4.P(str.charAt(i))) {
                return str.subSequence(i, str.length());
            }
        }
        return "";
    }

    public static boolean K0(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        if (charSequence2 instanceof String) {
            if (U0(charSequence, (String) charSequence2, 0, z, 2) >= 0) {
                return true;
            }
        } else if (S0(charSequence, charSequence2, 0, charSequence.length(), z, false) >= 0) {
            return true;
        }
        return false;
    }

    public static boolean L0(CharSequence charSequence, char c) {
        charSequence.getClass();
        return T0(charSequence, c, 0, 2) >= 0;
    }

    public static String M0(int i, String str) {
        str.getClass();
        if (i < 0) {
            ds.g(tb2.k(i, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(i);
    }

    public static String N0(String str) {
        str.getClass();
        int length = str.length() - 1;
        if (length < 0) {
            length = 0;
        }
        return x1(length, str);
    }

    public static boolean O0(CharSequence charSequence, String str) {
        return charSequence instanceof String ? edg.w0((String) charSequence, str, false) : e1(charSequence, charSequence.length() - str.length(), str, 0, str.length(), false);
    }

    public static boolean P0(String str, char c) {
        return str.length() > 0 && jn4.F(str.charAt(str.length() - 1), c, false);
    }

    public static int Q0(CharSequence charSequence) {
        charSequence.getClass();
        return charSequence.length() - 1;
    }

    public static final int R0(CharSequence charSequence, String str, int i, boolean z) {
        charSequence.getClass();
        str.getClass();
        return (z || !(charSequence instanceof String)) ? S0(charSequence, str, i, charSequence.length(), z, false) : ((String) charSequence).indexOf(str, i);
    }

    public static final int S0(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        s47 s47VarE;
        if (z2) {
            int iQ0 = Q0(charSequence);
            if (i > iQ0) {
                i = iQ0;
            }
            if (i2 < 0) {
                i2 = 0;
            }
            s47VarE = zsk.E(i, i2);
        } else {
            if (i < 0) {
                i = 0;
            }
            int length = charSequence.length();
            if (i2 > length) {
                i2 = length;
            }
            s47VarE = new u47(i, i2, 1);
        }
        int i3 = s47VarE.u;
        int i4 = s47VarE.t;
        int i5 = s47VarE.q;
        if (!(charSequence instanceof String) || !(charSequence2 instanceof String)) {
            boolean z3 = z;
            if ((i3 <= 0 || i5 > i4) && (i3 >= 0 || i4 > i5)) {
                return -1;
            }
            while (true) {
                CharSequence charSequence3 = charSequence;
                CharSequence charSequence4 = charSequence2;
                boolean z4 = z3;
                z3 = z4;
                if (e1(charSequence4, 0, charSequence3, i5, charSequence2.length(), z4)) {
                    return i5;
                }
                if (i5 == i4) {
                    return -1;
                }
                i5 += i3;
                charSequence2 = charSequence4;
                charSequence = charSequence3;
            }
        } else {
            if ((i3 <= 0 || i5 > i4) && (i3 >= 0 || i4 > i5)) {
                return -1;
            }
            int i6 = i5;
            while (true) {
                String str = (String) charSequence2;
                boolean z5 = z;
                if (edg.z0(0, i6, str.length(), str, (String) charSequence, z5)) {
                    return i6;
                }
                if (i6 == i4) {
                    return -1;
                }
                i6 += i3;
                z = z5;
            }
        }
    }

    public static int T0(CharSequence charSequence, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        charSequence.getClass();
        return !(charSequence instanceof String) ? V0(charSequence, new char[]{c}, i, false) : ((String) charSequence).indexOf(c, i);
    }

    public static /* synthetic */ int U0(CharSequence charSequence, String str, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return R0(charSequence, str, i, z);
    }

    public static final int V0(CharSequence charSequence, char[] cArr, int i, boolean z) {
        charSequence.getClass();
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(ze0.c1(cArr), i);
        }
        if (i < 0) {
            i = 0;
        }
        int length = charSequence.length() - 1;
        if (i > length) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(i);
            for (char c : cArr) {
                if (jn4.F(c, cCharAt, z)) {
                    return i;
                }
            }
            if (i == length) {
                return -1;
            }
            i++;
        }
    }

    public static /* synthetic */ int W0(CharSequence charSequence, char[] cArr, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return V0(charSequence, cArr, i, false);
    }

    public static boolean X0(CharSequence charSequence) {
        charSequence.getClass();
        for (int i = 0; i < charSequence.length(); i++) {
            if (!jn4.P(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static char Y0(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            return charSequence.charAt(charSequence.length() - 1);
        }
        vbd.m("Char sequence is empty.");
        return (char) 0;
    }

    public static int Z0(CharSequence charSequence, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = Q0(charSequence);
        }
        charSequence.getClass();
        return !(charSequence instanceof String) ? b1(charSequence, new char[]{c}, i) : ((String) charSequence).lastIndexOf(c, i);
    }

    public static int a1(CharSequence charSequence, String str, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = Q0(charSequence);
        }
        int i3 = i;
        charSequence.getClass();
        str.getClass();
        return !(charSequence instanceof String) ? S0(charSequence, str, i3, 0, false, true) : ((String) charSequence).lastIndexOf(str, i3);
    }

    public static final int b1(CharSequence charSequence, char[] cArr, int i) {
        charSequence.getClass();
        if (cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(ze0.c1(cArr), i);
        }
        int length = charSequence.length() - 1;
        if (i > length) {
            i = length;
        }
        while (-1 < i) {
            char cCharAt = charSequence.charAt(i);
            for (char c : cArr) {
                if (jn4.F(c, cCharAt, false)) {
                    return i;
                }
            }
            i--;
        }
        return -1;
    }

    public static List c1(CharSequence charSequence) {
        charSequence.getClass();
        jv7 jv7Var = new jv7(charSequence);
        if (!jv7Var.hasNext()) {
            return mp4.q;
        }
        Object next = jv7Var.next();
        if (!jv7Var.hasNext()) {
            return bn1.N(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (jv7Var.hasNext()) {
            arrayList.add(jv7Var.next());
        }
        return arrayList;
    }

    public static String d1(int i, String str) {
        CharSequence charSequenceSubSequence;
        str.getClass();
        if (i < 0) {
            ds.i(tb2.k(i, "Desired length ", " is less than zero."));
            return null;
        }
        if (i <= str.length()) {
            charSequenceSubSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(i);
            int length = i - str.length();
            int i2 = 1;
            if (1 <= length) {
                while (true) {
                    sb.append('0');
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
            sb.append((CharSequence) str);
            charSequenceSubSequence = sb;
        }
        return charSequenceSubSequence.toString();
    }

    public static final boolean e1(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!jn4.F(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    public static String f1(String str, String str2) {
        str.getClass();
        str2.getClass();
        return o1(str, str2, false) ? str.substring(str2.length()) : str;
    }

    public static CharSequence g1(int i, int i2, String str) {
        str.getClass();
        if (i2 < i) {
            ds.l(cg5.j(i2, i, "End index (", ") is less than start index (", ")."));
            return null;
        }
        if (i2 == i) {
            return str.subSequence(0, str.length());
        }
        StringBuilder sb = new StringBuilder(str.length() - (i2 - i));
        sb.append((CharSequence) str, 0, i);
        sb.append((CharSequence) str, i2, str.length());
        return sb;
    }

    public static String h1(String str, String str2) {
        return O0(str, str2) ? str.substring(0, str.length() - str2.length()) : str;
    }

    public static StringBuilder i1(CharSequence charSequence, int i, int i2, CharSequence charSequence2) {
        charSequence.getClass();
        charSequence2.getClass();
        if (i2 < i) {
            ds.l(cg5.j(i2, i, "End index (", ") is less than start index (", ")."));
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence, 0, i);
        sb.append(charSequence2);
        sb.append(charSequence, i2, charSequence.length());
        return sb;
    }

    public static final void j1(int i) {
        if (i >= 0) {
            return;
        }
        ds.g(bjb.C(i, "Limit must be non-negative, but was "));
    }

    public static final List k1(CharSequence charSequence, String str, int i) {
        j1(i);
        int iR0 = R0(charSequence, str, 0, false);
        if (iR0 == -1 || i == 1) {
            return bn1.N(charSequence.toString());
        }
        boolean z = i > 0;
        int i2 = 10;
        if (z && i <= 10) {
            i2 = i;
        }
        ArrayList arrayList = new ArrayList(i2);
        int length = 0;
        do {
            arrayList.add(charSequence.subSequence(length, iR0).toString());
            length = str.length() + iR0;
            if (z && arrayList.size() == i - 1) {
                break;
            }
            iR0 = R0(charSequence, str, length, false);
        } while (iR0 != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static List l1(CharSequence charSequence, char[] cArr, int i) {
        int i2 = (i & 4) != 0 ? 0 : 3;
        charSequence.getClass();
        byte b = 1;
        if (cArr.length == 1) {
            return k1(charSequence, String.valueOf(cArr[0]), i2);
        }
        j1(i2);
        cf0 cf0Var = new cf0(new r04(charSequence, i2, new f7e(cArr, (byte) 7)), b);
        ArrayList arrayList = new ArrayList(rl2.t0(cf0Var, 10));
        Iterator it = cf0Var.iterator();
        while (true) {
            q04 q04Var = (q04) it;
            if (!q04Var.hasNext()) {
                return arrayList;
            }
            u47 u47Var = (u47) q04Var.next();
            u47Var.getClass();
            arrayList.add(charSequence.subSequence(u47Var.q, u47Var.t + 1).toString());
        }
    }

    public static List m1(CharSequence charSequence, String[] strArr, int i) {
        int i2 = (i & 4) != 0 ? 0 : 2;
        charSequence.getClass();
        byte b = 1;
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() > 0) {
                return k1(charSequence, str, i2);
            }
        }
        j1(i2);
        List listAsList = Arrays.asList(strArr);
        listAsList.getClass();
        cf0 cf0Var = new cf0(new r04(charSequence, i2, new x77(listAsList, (byte) 5)), b);
        ArrayList arrayList = new ArrayList(rl2.t0(cf0Var, 10));
        Iterator it = cf0Var.iterator();
        while (true) {
            q04 q04Var = (q04) it;
            if (!q04Var.hasNext()) {
                return arrayList;
            }
            u47 u47Var = (u47) q04Var.next();
            u47Var.getClass();
            arrayList.add(charSequence.subSequence(u47Var.q, u47Var.t + 1).toString());
        }
    }

    public static boolean n1(CharSequence charSequence, String str, int i, boolean z) {
        charSequence.getClass();
        str.getClass();
        return (z || !(charSequence instanceof String)) ? e1(charSequence, i, str, 0, str.length(), z) : edg.D0(i, (String) charSequence, str, false);
    }

    public static boolean o1(String str, String str2, boolean z) {
        return !z ? edg.E0(str, str2, false) : e1(str, 0, str2, 0, str2.length(), z);
    }

    public static boolean p1(CharSequence charSequence, char c) {
        charSequence.getClass();
        return charSequence.length() > 0 && jn4.F(charSequence.charAt(0), c, false);
    }

    public static String q1(char c, String str, String str2) {
        str.getClass();
        int iT0 = T0(str, c, 0, 6);
        return iT0 == -1 ? str2 : str.substring(iT0 + 1, str.length());
    }

    public static String r1(String str, String str2, String str3) {
        str.getClass();
        str3.getClass();
        int iU0 = U0(str, str2, 0, false, 6);
        return iU0 == -1 ? str3 : str.substring(str2.length() + iU0, str.length());
    }

    public static String s1(char c, String str, String str2) {
        str.getClass();
        str2.getClass();
        int iZ0 = Z0(str, c, 0, 6);
        return iZ0 == -1 ? str2 : str.substring(iZ0 + 1, str.length());
    }

    public static String t1(String str, char c) {
        str.getClass();
        str.getClass();
        int iT0 = T0(str, c, 0, 6);
        return iT0 == -1 ? str : str.substring(0, iT0);
    }

    public static String u1(String str, String str2) {
        str.getClass();
        str.getClass();
        int iU0 = U0(str, str2, 0, false, 6);
        return iU0 == -1 ? str : str.substring(0, iU0);
    }

    public static String v1(String str, char c) {
        str.getClass();
        str.getClass();
        int iZ0 = Z0(str, c, 0, 6);
        return iZ0 == -1 ? str : str.substring(0, iZ0);
    }

    public static CharSequence w1(CharSequence charSequence, int i) {
        charSequence.getClass();
        if (i < 0) {
            ds.g(tb2.k(i, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = charSequence.length();
        if (i > length) {
            i = length;
        }
        return charSequence.subSequence(0, i);
    }

    public static String x1(int i, String str) {
        str.getClass();
        if (i < 0) {
            ds.g(tb2.k(i, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(0, i);
    }

    public static CharSequence y1(CharSequence charSequence) {
        charSequence.getClass();
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zP = jn4.P(charSequence.charAt(!z ? i : length));
            if (z) {
                if (!zP) {
                    break;
                }
                length--;
            } else if (zP) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    public static CharSequence z1(String str) {
        str.getClass();
        int length = str.length() - 1;
        if (length < 0) {
            return "";
        }
        while (true) {
            int i = length - 1;
            if (!jn4.P(str.charAt(length))) {
                return str.subSequence(0, length + 1);
            }
            if (i < 0) {
                return "";
            }
            length = i;
        }
    }
}
