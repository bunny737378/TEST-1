package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class ar6 {
    public String a;
    public String d;
    public ArrayList g;
    public String h;
    public String b = "";
    public String c = "";
    public int e = -1;
    public final ArrayList f = bn1.R("");

    public static ArrayList d(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int iT0 = xcg.T0(str, '&', i, 4);
            if (iT0 == -1) {
                iT0 = str.length();
            }
            int iT1 = xcg.T0(str, '=', i, 4);
            if (iT1 == -1 || iT1 > iT0) {
                arrayList.add(str.substring(i, iT0));
                arrayList.add(null);
            } else {
                arrayList.add(str.substring(i, iT1));
                arrayList.add(str.substring(iT1 + 1, iT0));
            }
            i = iT0 + 1;
        }
        return arrayList;
    }

    public final br6 a() {
        ArrayList arrayList;
        String str = this.a;
        if (str == null) {
            ds.r("scheme == null");
            return null;
        }
        String strU = ual.U(0, 0, 7, this.b);
        String strU2 = ual.U(0, 0, 7, this.c);
        String str2 = this.d;
        if (str2 == null) {
            ds.r("host == null");
            return null;
        }
        int iB = b();
        ArrayList arrayList2 = this.f;
        ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList2, 10));
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList3.add(ual.U(0, 0, 7, (String) obj));
        }
        ArrayList arrayList4 = this.g;
        if (arrayList4 != null) {
            arrayList = new ArrayList(rl2.t0(arrayList4, 10));
            int size2 = arrayList4.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList4.get(i2);
                i2++;
                String str3 = (String) obj2;
                arrayList.add(str3 != null ? ual.U(0, 0, 3, str3) : null);
            }
        } else {
            arrayList = null;
        }
        String str4 = this.h;
        return new br6(str, strU, strU2, str2, iB, arrayList, str4 != null ? ual.U(0, 0, 7, str4) : null, toString());
    }

    public final int b() {
        int i = this.e;
        if (i != -1) {
            return i;
        }
        String str = this.a;
        str.getClass();
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0074 A[EDGE_INSN: B:31:0x0074->B:32:0x0075 BREAK  A[LOOP:0: B:13:0x004e->B:30:0x0071]] */
    public final void c(br6 br6Var, String str) {
        int i;
        int i2;
        int iE;
        int i3;
        int i4;
        char cCharAt;
        str.getClass();
        byte[] bArr = mhk.a;
        int iJ = mhk.j(0, str.length(), str);
        int iK = mhk.k(iJ, str.length(), str);
        byte b = -1;
        if (iK - iJ < 2) {
            i = -1;
            break;
        }
        char cCharAt2 = str.charAt(iJ);
        if ((e77.s(cCharAt2, 97) >= 0 && e77.s(cCharAt2, 122) <= 0) || (e77.s(cCharAt2, 65) >= 0 && e77.s(cCharAt2, 90) <= 0)) {
            i = iJ + 1;
            while (true) {
                if (i < iK) {
                    char cCharAt3 = str.charAt(i);
                    if (('a' > cCharAt3 || cCharAt3 >= '{') && (('A' > cCharAt3 || cCharAt3 >= '[') && !(('0' <= cCharAt3 && cCharAt3 < ':') || cCharAt3 == '+' || cCharAt3 == '-' || cCharAt3 == '.'))) {
                        if (cCharAt3 == ':') {
                            break;
                        } else {
                            break;
                        }
                    }
                    i++;
                }
                i = -1;
                break;
            }
        } else {
            i = -1;
            break;
        }
        int i5 = 1;
        if (i != -1) {
            if (edg.D0(iJ, str, "https:", true)) {
                this.a = "https";
                iJ += 6;
            } else {
                if (!edg.D0(iJ, str, "http:", true)) {
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but was '" + str.substring(0, i) + '\'');
                }
                this.a = "http";
                iJ += 5;
            }
        } else {
            if (br6Var == null) {
                ds.i("Expected URL scheme 'http' or 'https' but no scheme was found for ".concat(str.length() > 6 ? xcg.x1(6, str).concat("...") : str));
                return;
            }
            this.a = br6Var.a;
        }
        int i6 = iJ;
        int i7 = 0;
        while (true) {
            i2 = i5;
            if (i6 >= iK || !((cCharAt = str.charAt(i6)) == '/' || cCharAt == '\\')) {
                break;
            }
            i7++;
            i6++;
            i5 = i2;
        }
        ArrayList arrayList = this.f;
        byte b2 = 35;
        if (i7 >= 2 || br6Var == null || !e77.i(br6Var.a, this.a)) {
            int i8 = iJ + i7;
            int i9 = 0;
            int i10 = 0;
            while (true) {
                iE = mhk.e(i8, iK, str, "@/\\?#");
                byte bCharAt = iE != iK ? str.charAt(iE) : b;
                if (bCharAt == b || bCharAt == b2 || bCharAt == 47 || bCharAt == 92 || bCharAt == 63) {
                    break;
                }
                if (bCharAt == 64) {
                    if (i9 == 0) {
                        int iF = mhk.f(str, ':', i8, iE);
                        String strI = ual.i(i8, iF, 112, str, " \"':;<=>@[]^`{}|/\\?#");
                        if (i10 != 0) {
                            strI = tb2.q(new StringBuilder(this.b), "%40", strI);
                        }
                        this.b = strI;
                        if (iF != iE) {
                            this.c = ual.i(iF + 1, iE, 112, str, " \"':;<=>@[]^`{}|/\\?#");
                            i9 = i2;
                        }
                        i10 = i2;
                    } else {
                        this.c += "%40" + ual.i(i8, iE, 112, str, " \"':;<=>@[]^`{}|/\\?#");
                    }
                    i8 = iE + 1;
                    b2 = 35;
                    b = -1;
                }
            }
            int i11 = i8;
            while (true) {
                if (i11 < iE) {
                    char cCharAt4 = str.charAt(i11);
                    if (cCharAt4 == ':') {
                        break;
                    }
                    if (cCharAt4 == '[') {
                        do {
                            i11++;
                            if (i11 >= iE) {
                                break;
                            }
                        } while (str.charAt(i11) != ']');
                    }
                    i11++;
                } else {
                    i11 = iE;
                    break;
                }
            }
            int i12 = i11 + 1;
            if (i12 < iE) {
                this.d = jhk.b(ual.U(i8, i11, 4, str));
                try {
                    i4 = Integer.parseInt(ual.i(i12, iE, 120, str, ""));
                    if (i2 > i4 || i4 >= 65536) {
                        i4 = -1;
                    }
                } catch (NumberFormatException unused) {
                }
                this.e = i4;
                if (i4 == -1) {
                    throw new IllegalArgumentException(("Invalid URL port: \"" + str.substring(i12, iE) + '\"').toString());
                }
            } else {
                this.d = jhk.b(ual.U(i8, i11, 4, str));
                String str2 = this.a;
                str2.getClass();
                if (str2.equals("http")) {
                    i3 = 80;
                } else {
                    i3 = str2.equals("https") ? 443 : -1;
                }
                this.e = i3;
            }
            if (this.d == null) {
                throw new IllegalArgumentException(("Invalid URL host: \"" + str.substring(i8, i11) + '\"').toString());
            }
            iJ = iE;
        } else {
            this.b = br6Var.e();
            this.c = br6Var.a();
            this.d = br6Var.d;
            this.e = br6Var.e;
            arrayList.clear();
            arrayList.addAll(br6Var.c());
            if (iJ == iK || str.charAt(iJ) == '#') {
                String strD = br6Var.d();
                this.g = strD != null ? d(ual.i(0, 0, 83, strD, " \"'<>#")) : null;
            }
        }
        int iE2 = mhk.e(iJ, iK, str, "?#");
        if (iJ != iE2) {
            char cCharAt5 = str.charAt(iJ);
            if (cCharAt5 == '/' || cCharAt5 == '\\') {
                arrayList.clear();
                arrayList.add("");
                iJ++;
            } else {
                arrayList.set(arrayList.size() - 1, "");
            }
            while (iJ < iE2) {
                int iE3 = mhk.e(iJ, iE2, str, "/\\");
                boolean z = iE3 < iE2;
                String strI2 = ual.i(iJ, iE3, 112, str, " \"<>^`{}|/\\?#");
                if (!strI2.equals(".") && !strI2.equalsIgnoreCase("%2e")) {
                    if (!strI2.equals("..") && !strI2.equalsIgnoreCase("%2e.") && !strI2.equalsIgnoreCase(".%2e") && !strI2.equalsIgnoreCase("%2e%2e")) {
                        if (((CharSequence) lra.m(1, arrayList)).length() == 0) {
                            arrayList.set(arrayList.size() - 1, strI2);
                        } else {
                            arrayList.add(strI2);
                        }
                        if (z) {
                            arrayList.add("");
                        }
                    } else if (((String) arrayList.remove(arrayList.size() - 1)).length() != 0 || arrayList.isEmpty()) {
                        arrayList.add("");
                    } else {
                        arrayList.set(arrayList.size() - 1, "");
                    }
                }
                iJ = z ? iE3 + 1 : iE3;
            }
        }
        if (iE2 < iK && str.charAt(iE2) == '?') {
            int iF2 = mhk.f(str, '#', iE2, iK);
            this.g = d(ual.i(iE2 + 1, iF2, 80, str, " \"'<>#"));
            iE2 = iF2;
        }
        if (iE2 >= iK || str.charAt(iE2) != '#') {
            return;
        }
        this.h = ual.i(iE2 + 1, iK, 48, str, "");
    }

    /* JADX WARN: Code duplicated, block: B:33:0x008a  */
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        String str = this.a;
        if (str != null) {
            sb.append(str);
            sb.append("://");
        } else {
            sb.append("//");
        }
        if (this.b.length() > 0 || this.c.length() > 0) {
            sb.append(this.b);
            if (this.c.length() > 0) {
                sb.append(':');
                sb.append(this.c);
            }
            sb.append('@');
        }
        String str2 = this.d;
        if (str2 != null) {
            if (xcg.L0(str2, ':')) {
                sb.append('[');
                sb.append(this.d);
                sb.append(']');
            } else {
                sb.append(this.d);
            }
        }
        int i = -1;
        if (this.e != -1 || this.a != null) {
            int iB = b();
            String str3 = this.a;
            if (str3 == null) {
                sb.append(':');
                sb.append(iB);
            } else {
                if (str3.equals("http")) {
                    i = 80;
                } else if (str3.equals("https")) {
                    i = 443;
                }
                if (iB != i) {
                    sb.append(':');
                    sb.append(iB);
                }
            }
        }
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            sb.append('/');
            sb.append((String) arrayList.get(i2));
        }
        if (this.g != null) {
            sb.append('?');
            ArrayList arrayList2 = this.g;
            arrayList2.getClass();
            v7h.s0(arrayList2, sb);
        }
        if (this.h != null) {
            sb.append('#');
            sb.append(this.h);
        }
        return sb.toString();
    }
}
