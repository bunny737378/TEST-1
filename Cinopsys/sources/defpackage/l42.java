package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class l42 implements CharSequence {
    public final /* synthetic */ byte q = 1;
    public int t;
    public int u;
    public CharSequence v;
    public Object w;

    public l42(n42 n42Var, int i, int i2) {
        this.w = n42Var;
        this.t = i;
        this.u = i2;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0114  */
    public final void a(int i, int i2, CharSequence charSequence, int i3, int i4) {
        if (i > i2) {
            m17.a("start=" + i + " > end=" + i2);
        }
        if (i3 > i4) {
            m17.a("textStart=" + i3 + " > textEnd=" + i4);
        }
        if (i < 0) {
            m17.a("start must be non-negative, but was " + i);
        }
        if (i3 < 0) {
            m17.a("textStart must be non-negative, but was " + i3);
        }
        ou5 ou5Var = (ou5) this.w;
        int i5 = i4 - i3;
        if (ou5Var == null) {
            int iMax = Math.max(255, i5 + 128);
            char[] cArr = new char[iMax];
            int iMin = Math.min(i, 64);
            int iMin2 = Math.min(this.v.length() - i2, 64);
            int i6 = i - iMin;
            c6e.A0(this.v, cArr, 0, i6, i);
            int i7 = iMax - iMin2;
            int i8 = iMin2 + i2;
            c6e.A0(this.v, cArr, i7, i2, i8);
            c6e.A0(charSequence, cArr, iMin, i3, i4);
            ou5 ou5Var2 = new ou5((byte) 1);
            ou5Var2.b = iMax;
            ou5Var2.c = cArr;
            ou5Var2.d = iMin + i5;
            ou5Var2.e = i7;
            this.w = ou5Var2;
            this.t = i6;
            this.u = i8;
            return;
        }
        int i9 = this.t;
        int i10 = i - i9;
        int i11 = i2 - i9;
        if (i10 < 0 || i11 > ou5Var.b - ou5Var.a()) {
            this.v = toString();
            this.w = null;
            this.t = -1;
            this.u = -1;
            a(i, i2, charSequence, i3, i4);
            return;
        }
        int i12 = i5 - (i11 - i10);
        if (i12 > ou5Var.a()) {
            int iA = i12 - ou5Var.a();
            int i13 = ou5Var.b << 1;
            while (i13 - ou5Var.b < iA) {
                i13 <<= 1;
            }
            char[] cArr2 = new char[i13];
            ze0.A0(ou5Var.c, cArr2, 0, 0, ou5Var.d);
            int i14 = ou5Var.b;
            int i15 = ou5Var.e;
            int i16 = i14 - i15;
            int i17 = i13 - i16;
            ze0.A0(ou5Var.c, cArr2, i17, i15, i16 + i15);
            ou5Var.c = cArr2;
            ou5Var.b = i13;
            ou5Var.e = i17;
        }
        int i18 = ou5Var.d;
        if (i10 >= i18) {
            int iA2 = ou5Var.a() + i10;
            int iA3 = ou5Var.a() + i11;
            int i19 = ou5Var.e;
            char[] cArr3 = ou5Var.c;
            ze0.A0(cArr3, cArr3, ou5Var.d, i19, iA2);
            i10 = ou5Var.d + (iA2 - i19);
            ou5Var.d = i10;
            ou5Var.e = iA3;
        } else if (i11 <= i18) {
            int i20 = i18 - i11;
            char[] cArr4 = ou5Var.c;
            ze0.A0(cArr4, cArr4, ou5Var.e - i20, i11, i18);
            ou5Var.d = i10;
            ou5Var.e -= i20;
        } else if (i11 >= i18) {
            ou5Var.e = ou5Var.a() + i11;
            ou5Var.d = i10;
        } else {
            int iA4 = ou5Var.a() + i10;
            int iA5 = ou5Var.a() + i11;
            int i110 = ou5Var.e;
            char[] cArr5 = ou5Var.c;
            ze0.A0(cArr5, cArr5, ou5Var.d, i110, iA4);
            i10 = ou5Var.d + (iA4 - i110);
            ou5Var.d = i10;
            ou5Var.e = iA5;
        }
        c6e.A0(charSequence, ou5Var.c, i10, i3, i4);
        ou5Var.d += i5;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        switch (this.q) {
            case 0:
                int i2 = this.t + i;
                if (i < 0) {
                    ds.g(bjb.C(i, "index is negative: "));
                    return (char) 0;
                }
                if (i2 < this.u) {
                    return ((n42) this.w).c(i2);
                }
                StringBuilder sbT = lra.t(i, "index (", ") should be less than length (");
                sbT.append(length());
                sbT.append(')');
                throw new IllegalArgumentException(sbT.toString().toString());
            default:
                ou5 ou5Var = (ou5) this.w;
                if (ou5Var == null) {
                    return this.v.charAt(i);
                }
                if (i < this.t) {
                    return this.v.charAt(i);
                }
                int iA = ou5Var.b - ou5Var.a();
                int i3 = this.t;
                if (i >= iA + i3) {
                    return this.v.charAt(i - ((iA - this.u) + i3));
                }
                int i4 = i - i3;
                int i5 = ou5Var.d;
                char[] cArr = ou5Var.c;
                return i4 < i5 ? cArr[i4] : cArr[(i4 - i5) + ou5Var.e];
        }
    }

    public final boolean equals(Object obj) {
        switch (this.q) {
            case 0:
                if (!(obj instanceof CharSequence)) {
                    return false;
                }
                CharSequence charSequence = (CharSequence) obj;
                if (charSequence.length() != length()) {
                    return false;
                }
                n42 n42Var = (n42) this.w;
                int i = this.t;
                int length = length();
                for (int i2 = 0; i2 < length; i2++) {
                    if (n42Var.c(i + i2) != charSequence.charAt(i2)) {
                        return false;
                    }
                }
                return true;
            default:
                return super.equals(obj);
        }
    }

    public final int hashCode() {
        switch (this.q) {
            case 0:
                String str = (String) this.v;
                if (str != null) {
                    return str.hashCode();
                }
                n42 n42Var = (n42) this.w;
                int i = this.u;
                int iC = 0;
                for (int i2 = this.t; i2 < i; i2++) {
                    iC = (iC * 31) + n42Var.c(i2);
                }
                return iC;
            default:
                return super.hashCode();
        }
    }

    @Override // java.lang.CharSequence
    public final int length() {
        switch (this.q) {
            case 0:
                return this.u - this.t;
            default:
                ou5 ou5Var = (ou5) this.w;
                CharSequence charSequence = this.v;
                if (ou5Var == null) {
                    return charSequence.length();
                }
                return (ou5Var.b - ou5Var.a()) + (charSequence.length() - (this.u - this.t));
        }
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        switch (this.q) {
            case 0:
                if (i < 0) {
                    ds.g(bjb.C(i, "start is negative: "));
                    return null;
                }
                if (i > i2) {
                    z4.l(i, i2, ") should be less or equal to end (", "start (");
                    return null;
                }
                int i3 = this.u;
                int i4 = this.t;
                if (i2 <= i3 - i4) {
                    return i == i2 ? "" : new l42((n42) this.w, i + i4, i4 + i2);
                }
                qp3.e(length(), 41, "end should be less than length (");
                return null;
            default:
                return toString().subSequence(i, i2);
        }
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        switch (this.q) {
            case 0:
                String str = (String) this.v;
                if (str != null) {
                    return str;
                }
                String string = ((n42) this.w).b(this.t, this.u).toString();
                this.v = string;
                return string;
            default:
                ou5 ou5Var = (ou5) this.w;
                if (ou5Var == null) {
                    return this.v.toString();
                }
                StringBuilder sb = new StringBuilder((this.v.length() + ((ou5Var.b - ou5Var.a()) + this.t)) - this.u);
                sb.append(this.v, 0, this.t);
                sb.append(ou5Var.c, 0, ou5Var.d);
                char[] cArr = ou5Var.c;
                int i = ou5Var.e;
                sb.append(cArr, i, ou5Var.b - i);
                CharSequence charSequence = this.v;
                sb.append(charSequence, this.u, charSequence.length());
                return sb.toString();
        }
    }

    public /* synthetic */ l42() {
    }
}
