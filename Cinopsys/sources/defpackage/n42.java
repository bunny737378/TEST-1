package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class n42 implements CharSequence, Appendable {
    public final tka q;
    public ArrayList t;
    public char[] u;
    public String v;
    public boolean w;
    public int x;
    public int y;

    public n42() {
        tka tkaVar = s42.a;
        tkaVar.getClass();
        this.q = tkaVar;
    }

    public final char[] a(int i) {
        ArrayList arrayList = this.t;
        if (arrayList != null) {
            char[] cArr = this.u;
            cArr.getClass();
            return (char[]) arrayList.get(i / cArr.length);
        }
        if (i >= 2048) {
            e(i);
            throw null;
        }
        char[] cArr2 = this.u;
        if (cArr2 != null) {
            return cArr2;
        }
        e(i);
        throw null;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i, int i2) {
        if (charSequence == null) {
            return this;
        }
        int i3 = i;
        while (i3 < i2) {
            char[] cArrD = d();
            int length = cArrD.length;
            int i4 = this.x;
            int i5 = length - i4;
            int iMin = Math.min(i2 - i3, i4);
            for (int i6 = 0; i6 < iMin; i6++) {
                cArrD[i5 + i6] = charSequence.charAt(i3 + i6);
            }
            i3 += iMin;
            this.x -= iMin;
        }
        this.v = null;
        this.y = (i2 - i) + this.y;
        return this;
    }

    public final CharSequence b(int i, int i2) {
        if (i == i2) {
            return "";
        }
        StringBuilder sb = new StringBuilder(i2 - i);
        for (int i3 = i - (i % 2048); i3 < i2; i3 += 2048) {
            char[] cArrA = a(i3);
            int iMin = Math.min(i2 - i3, 2048);
            for (int iMax = Math.max(0, i - i3); iMax < iMin; iMax++) {
                sb.append(cArrA[iMax]);
            }
        }
        return sb;
    }

    public final char c(int i) {
        char[] cArrA = a(i);
        char[] cArr = this.u;
        cArr.getClass();
        return cArrA[i % cArr.length];
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        if (i < 0) {
            ds.g(bjb.C(i, "index is negative: "));
            return (char) 0;
        }
        if (i < this.y) {
            return c(i);
        }
        ds.g(cg5.o(lra.t(i, "index ", " is not in range [0, "), this.y, ')'));
        return (char) 0;
    }

    public final char[] d() {
        if (this.x != 0) {
            char[] cArr = this.u;
            cArr.getClass();
            return cArr;
        }
        char[] cArr2 = (char[]) this.q.q();
        char[] cArr3 = this.u;
        this.u = cArr2;
        this.x = cArr2.length;
        this.w = false;
        if (cArr3 != null) {
            ArrayList arrayList = this.t;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.t = arrayList;
                arrayList.add(cArr3);
            }
            arrayList.add(cArr2);
        }
        return cArr2;
    }

    public final void e(int i) {
        if (this.w) {
            throw new IllegalStateException("Buffer is already released");
        }
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append(" is not in range [0; ");
        char[] cArr = this.u;
        cArr.getClass();
        sb.append(cArr.length - this.x);
        sb.append(')');
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (this.y == charSequence.length()) {
                int i = this.y;
                for (int i2 = 0; i2 < i; i2++) {
                    if (c(i2) != charSequence.charAt(i2)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.v;
        if (str != null) {
            return str.hashCode();
        }
        int i = this.y;
        int iC = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iC = (iC * 31) + c(i2);
        }
        return iC;
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.y;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        if (i > i2) {
            z4.l(i, i2, ") should be less or equal to endIndex (", "startIndex (");
            return null;
        }
        if (i < 0) {
            ds.g(bjb.C(i, "startIndex is negative: "));
            return null;
        }
        if (i2 <= this.y) {
            return new l42(this, i, i2);
        }
        ds.g(cg5.o(lra.t(i2, "endIndex (", ") is greater than length ("), this.y, ')'));
        return null;
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        String str = this.v;
        if (str != null) {
            return str;
        }
        String string = b(0, this.y).toString();
        this.v = string;
        return string;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c) {
        char[] cArrD = d();
        char[] cArr = this.u;
        cArr.getClass();
        int length = cArr.length;
        int i = this.x;
        cArrD[length - i] = c;
        this.v = null;
        this.x = i - 1;
        this.y++;
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence == null) {
            return this;
        }
        append(charSequence, 0, charSequence.length());
        return this;
    }
}
