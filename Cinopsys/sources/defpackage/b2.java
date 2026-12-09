package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class b2 {
    public final /* synthetic */ byte q;
    public int t;
    public final Object u;
    public final Object v;
    public Object w;
    public Object x;

    public b2(oa7 oa7Var) {
        this.q = (byte) 0;
        this.u = oa7Var;
        this.v = new vb7(oa7Var);
        this.x = new StringBuilder();
    }

    public static /* synthetic */ void t(b2 b2Var, String str, int i, String str2, int i2) {
        if ((i2 & 2) != 0) {
            i = b2Var.t;
        }
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        b2Var.s(i, str, str2);
        throw null;
    }

    public static boolean w(char c) {
        return (c == ',' || c == ':' || c == ']' || c == '}') ? false : true;
    }

    public abstract int A(int i);

    public abstract int B();

    public String C(int i, int i2) {
        return v().subSequence(i, i2).toString();
    }

    public final boolean D() {
        int iB = B();
        CharSequence charSequenceV = v();
        if (iB >= charSequenceV.length() || iB == -1 || charSequenceV.charAt(iB) != ',') {
            return false;
        }
        this.t++;
        return true;
    }

    public final void E(char c) {
        int i = this.t;
        if (i > 0 && c == '\"') {
            try {
                this.t = i - 1;
                String strP = p();
                this.t = i;
                if (e77.i(strP, "null")) {
                    s(this.t - 1, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.t = i;
                throw th;
            }
        }
        String strG0 = ick.G0(ick.C(c));
        int i2 = this.t;
        int i3 = i2 > 0 ? i2 - 1 : i2;
        t(this, bjb.q("Expected ", strG0, ", but had '", (i2 == v().length() || i3 < 0) ? "EOF" : String.valueOf(v().charAt(i3)), "' instead"), i3, null, 4);
        throw null;
    }

    public final void a() {
        this.w = (Map.Entry) this.x;
        Iterator it = (Iterator) this.v;
        this.x = it.hasNext() ? (Map.Entry) it.next() : null;
    }

    public final int b(CharSequence charSequence, int i) {
        int i2 = i + 4;
        if (i2 < charSequence.length()) {
            ((StringBuilder) this.x).append((char) (u(charSequence, i + 3) + (u(charSequence, i) << 12) + (u(charSequence, i + 1) << 8) + (u(charSequence, i + 2) << 4)));
            return i2;
        }
        this.t = i;
        q();
        if (this.t + 4 < charSequence.length()) {
            return b(charSequence, this.t);
        }
        t(this, "Unexpected EOF during unicode escape", 0, null, 6);
        throw null;
    }

    public void c(int i, int i2) {
        ((StringBuilder) this.x).append(v(), i, i2);
    }

    public abstract boolean d();

    public final void f(int i, String str) {
        if (v().length() - i < str.length()) {
            t(this, "Unexpected end of boolean literal", 0, null, 6);
            throw null;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (str.charAt(i2) != (v().charAt(i + i2) | ' ')) {
                t(this, "Expected valid boolean literal prefix, but had '" + p() + '\'', 0, null, 6);
                throw null;
            }
        }
        this.t = str.length() + i;
    }

    public abstract String g();

    public abstract byte h();

    public final boolean hasNext() {
        return ((Map.Entry) this.x) != null;
    }

    public final byte j(byte b) {
        byte bH = h();
        if (bH == b) {
            return bH;
        }
        String strG0 = ick.G0(b);
        int i = this.t;
        int i2 = i > 0 ? i - 1 : i;
        t(this, bjb.q("Expected ", strG0, ", but had '", (i == v().length() || i2 < 0) ? "EOF" : String.valueOf(v().charAt(i2)), "' instead"), i2, null, 4);
        throw null;
    }

    public abstract void l(char c);

    public final long m() {
        boolean z;
        boolean z2;
        boolean z3;
        double dPow;
        int iA = A(B());
        if (iA >= v().length() || iA == -1) {
            t(this, "EOF", 0, null, 6);
            throw null;
        }
        if (v().charAt(iA) == '\"') {
            iA++;
            if (iA == v().length()) {
                t(this, "EOF", 0, null, 6);
                throw null;
            }
            z = true;
        } else {
            z = false;
        }
        int i = iA;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        long j = 0;
        long j2 = 0;
        while (true) {
            if (i == v().length()) {
                z = z;
                z2 = z5;
                z3 = z6;
                break;
            }
            char cCharAt = v().charAt(i);
            z = z;
            if ((cCharAt != 'e' && cCharAt != 'E') || z5) {
                z2 = z5;
                if (cCharAt == '-' && z2) {
                    if (i == iA) {
                        t(this, "Unexpected symbol '-' in numeric literal", i, null, 4);
                        throw null;
                    }
                    i++;
                    z5 = z2;
                    z4 = false;
                } else if (cCharAt != '+' || !z2) {
                    z3 = z6;
                    if (cCharAt != '-') {
                        if (ick.C(cCharAt) != 0) {
                            break;
                        }
                        int i2 = i + 1;
                        int i3 = cCharAt - '0';
                        if (i3 < 0 || i3 >= 10) {
                            t(this, "Unexpected symbol '" + cCharAt + "' in numeric literal", i, null, 4);
                            throw null;
                        }
                        if (z2) {
                            j = (j * 10) + ((long) i3);
                        } else {
                            j2 = (j2 * 10) - ((long) i3);
                            if (j2 > 0) {
                                t(this, "Numeric value overflow", 0, null, 6);
                                throw null;
                            }
                        }
                        i = i2;
                        z5 = z2;
                        z6 = z3;
                    } else {
                        if (i != iA) {
                            t(this, "Unexpected symbol '-' in numeric literal", i, null, 4);
                            throw null;
                        }
                        i++;
                        z5 = z2;
                        z6 = true;
                    }
                } else {
                    if (i == iA) {
                        t(this, "Unexpected symbol '+' in numeric literal", i, null, 4);
                        throw null;
                    }
                    i++;
                    z5 = z2;
                    z4 = true;
                }
            } else {
                if (i == iA) {
                    t(this, "Unexpected symbol '" + cCharAt + "' in numeric literal", i, null, 4);
                    throw null;
                }
                i++;
                z4 = true;
                z5 = true;
            }
        }
        boolean z7 = i != iA;
        if (iA == i || (z3 && iA == i - 1)) {
            t(this, "Expected numeric literal", i, null, 4);
            throw null;
        }
        if (z) {
            if (!z7) {
                t(this, "EOF", 0, null, 6);
                throw null;
            }
            if (v().charAt(i) != '\"') {
                t(this, "Expected closing quotation mark", i, null, 4);
                throw null;
            }
            i++;
        }
        this.t = i;
        if (z2) {
            double d = j2;
            if (!z4) {
                dPow = Math.pow(10.0d, -j);
            } else {
                if (!z4) {
                    qp3.c();
                    return 0L;
                }
                dPow = Math.pow(10.0d, j);
            }
            double d2 = d * dPow;
            if (d2 > 9.223372036854776E18d || d2 < -9.223372036854776E18d) {
                t(this, "Numeric value overflow", 0, null, 6);
                throw null;
            }
            if (Math.floor(d2) != d2) {
                t(this, "Can't convert " + d2 + " to Long", 0, null, 6);
                throw null;
            }
            j2 = (long) d2;
        }
        if (z3) {
            return j2;
        }
        if (j2 != Long.MIN_VALUE) {
            return -j2;
        }
        t(this, "Numeric value overflow", 0, null, 6);
        throw null;
    }

    public final String n() {
        String str = (String) this.w;
        if (str == null) {
            return g();
        }
        str.getClass();
        this.w = null;
        return str;
    }

    public final String o(int i, int i2, CharSequence charSequence) {
        String string;
        StringBuilder sb = (StringBuilder) this.x;
        charSequence.getClass();
        char cCharAt = charSequence.charAt(i2);
        boolean z = false;
        while (cCharAt != '\"') {
            if (cCharAt == '\\') {
                c(i, i2);
                int iA = A(i2 + 1);
                if (iA == -1) {
                    t(this, "Expected escape sequence to continue, got EOF", 0, null, 6);
                    throw null;
                }
                int iB = iA + 1;
                char cCharAt2 = v().charAt(iA);
                if (cCharAt2 == 'u') {
                    iB = b(v(), iB);
                } else {
                    char c = cCharAt2 < 'u' ? y42.a[cCharAt2] : (char) 0;
                    if (c == 0) {
                        t(this, "Invalid escaped char '" + cCharAt2 + '\'', 0, null, 6);
                        throw null;
                    }
                    sb.append(c);
                }
                i = A(iB);
                if (i == -1) {
                    t(this, "Unexpected EOF", i, null, 4);
                    throw null;
                }
            } else {
                i2++;
                if (i2 >= charSequence.length()) {
                    c(i, i2);
                    i = A(i2);
                    if (i == -1) {
                        t(this, "Unexpected EOF", i, null, 4);
                        throw null;
                    }
                } else {
                    continue;
                }
                cCharAt = charSequence.charAt(i2);
            }
            i2 = i;
            z = true;
            cCharAt = charSequence.charAt(i2);
        }
        if (z) {
            c(i, i2);
            string = sb.toString();
            sb.setLength(0);
        } else {
            string = C(i, i2);
        }
        this.t = i2 + 1;
        return string;
    }

    public final String p() {
        String strC;
        StringBuilder sb = (StringBuilder) this.x;
        String str = (String) this.w;
        if (str != null) {
            str.getClass();
            this.w = null;
            return str;
        }
        int iB = B();
        if (iB >= v().length() || iB == -1) {
            t(this, "EOF", iB, null, 4);
            throw null;
        }
        byte bC = ick.C(v().charAt(iB));
        if (bC == 1) {
            return n();
        }
        if (bC != 0) {
            t(this, "Expected beginning of the string, but got " + v().charAt(iB), 0, null, 6);
            throw null;
        }
        boolean z = false;
        while (ick.C(v().charAt(iB)) == 0) {
            iB++;
            if (iB >= v().length()) {
                c(this.t, iB);
                int iA = A(iB);
                if (iA == -1) {
                    this.t = iB;
                    c(0, 0);
                    String string = sb.toString();
                    sb.setLength(0);
                    return string;
                }
                iB = iA;
                z = true;
            }
        }
        int i = this.t;
        if (z) {
            c(i, iB);
            String string2 = sb.toString();
            sb.setLength(0);
            strC = string2;
        } else {
            strC = C(i, iB);
        }
        this.t = iB;
        return strC;
    }

    public final void r() {
        if (h() == 10) {
            return;
        }
        t(this, "Expected EOF after parsing, but had " + v().charAt(this.t - 1) + " instead", 0, null, 6);
        throw null;
    }

    public final void remove() {
        mzf mzfVar = (mzf) this.u;
        if (mzfVar.c().d != this.t) {
            ds.f();
            return;
        }
        Map.Entry entry = (Map.Entry) this.w;
        if (entry == null) {
            w46.q();
            return;
        }
        mzfVar.remove(entry.getKey());
        this.w = null;
        this.t = mzfVar.c().d;
    }

    public final void s(int i, String str, String str2) {
        String strA = ((vb7) this.v).a();
        CharSequence charSequenceV = v();
        charSequenceV.getClass();
        throw new ua7(zsk.G(str, i, strA, str2, ((oa7) this.u).h ? zsk.N(charSequenceV, i).toString() : null));
    }

    public final String toString() {
        switch (this.q) {
            case 0:
                StringBuilder sb = new StringBuilder("JsonReader(source='");
                sb.append((Object) v());
                sb.append("', currentPosition=");
                return cg5.o(sb, this.t, ')');
            default:
                return super.toString();
        }
    }

    public final int u(CharSequence charSequence, int i) {
        char cCharAt = charSequence.charAt(i);
        if ('0' <= cCharAt && cCharAt < ':') {
            return cCharAt - '0';
        }
        if ('a' <= cCharAt && cCharAt < 'g') {
            return cCharAt - 'W';
        }
        if ('A' <= cCharAt && cCharAt < 'G') {
            return cCharAt - '7';
        }
        t(this, "Invalid toHexChar char '" + cCharAt + "' in unicode escape", 0, null, 6);
        throw null;
    }

    public abstract CharSequence v();

    public String x(String str) {
        str.getClass();
        return null;
    }

    public final byte y() {
        CharSequence charSequenceV = v();
        int i = this.t;
        while (true) {
            int iA = A(i);
            if (iA == -1) {
                this.t = iA;
                return (byte) 10;
            }
            char cCharAt = charSequenceV.charAt(iA);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != ' ') {
                this.t = iA;
                return ick.C(cCharAt);
            }
            i = iA + 1;
        }
    }

    public final String z() {
        if (y() != 1) {
            return null;
        }
        String strN = n();
        this.w = strN;
        return strN;
    }

    public b2(mzf mzfVar, Iterator it) {
        this.q = (byte) 1;
        this.u = mzfVar;
        this.v = it;
        this.t = mzfVar.c().d;
        a();
    }

    public void q() {
    }
}
