package defpackage;

import java.io.EOFException;

/* JADX INFO: loaded from: classes3.dex */
public final class up1 extends b2 {
    public int A;
    public final u42 B;
    public final sna y;
    public final char[] z;

    public up1(sna snaVar, char[] cArr, oa7 oa7Var) throws EOFException {
        super(oa7Var);
        this.y = snaVar;
        this.z = cArr;
        this.A = 128;
        this.B = new u42(cArr);
        F(0);
    }

    @Override // defpackage.b2
    public final int A(int i) throws EOFException {
        u42 u42Var = this.B;
        if (i < u42Var.t) {
            return i;
        }
        this.t = i;
        q();
        return (this.t != 0 || u42Var.length() == 0) ? -1 : 0;
    }

    @Override // defpackage.b2
    public final int B() throws EOFException {
        int iA;
        char c;
        int i = this.t;
        while (true) {
            iA = A(i);
            if (iA == -1 || !((c = this.B.q[iA]) == ' ' || c == '\n' || c == '\r' || c == '\t')) {
                break;
            }
            i = iA + 1;
        }
        this.t = iA;
        return iA;
    }

    @Override // defpackage.b2
    public final String C(int i, int i2) {
        u42 u42Var = this.B;
        return edg.r0(u42Var.q, i, Math.min(i2, u42Var.t));
    }

    public final void F(int i) throws EOFException {
        int i2;
        int iC;
        int i3;
        u42 u42Var = this.B;
        char[] cArr = u42Var.q;
        if (i != 0) {
            int i4 = this.t;
            ze0.A0(cArr, cArr, 0, i4, i4 + i);
        }
        int i5 = u42Var.t;
        for (int i6 = i; i6 != i5; i6 += i2) {
            int i7 = i5 - i6;
            sna snaVar = this.y;
            qyc qycVar = snaVar.a;
            ap1 ap1Var = snaVar.b;
            char c = snaVar.c;
            if (c != 0) {
                cArr[i6] = c;
                snaVar.c = (char) 0;
                i2 = 1;
            } else {
                i2 = 0;
            }
            while (i2 < i7) {
                int i8 = i7 - i2;
                if (qycVar.t()) {
                    break;
                }
                dp1 dp1Var = qycVar.t;
                byte[] bArr = b.a;
                if (ap1Var.q != null) {
                    ds.r("already attached to a buffer");
                    return;
                }
                ap1Var.q = dp1Var;
                ap1Var.t = false;
                long j = ap1Var.v;
                dp1 dp1Var2 = ap1Var.q;
                dp1Var2.getClass();
                if (j != dp1Var2.t) {
                    long j2 = ap1Var.v;
                    iC = ap1Var.c(j2 == -1 ? 0L : j2 + ((long) (ap1Var.y - ap1Var.x)));
                } else {
                    ds.r("no more bytes");
                    iC = 0;
                }
                byte[] bArr2 = ap1Var.w;
                bArr2.getClass();
                int i9 = ap1Var.x;
                int iMin = Math.min(iC, i8);
                int i10 = 0;
                while (i10 < iMin) {
                    byte b = bArr2[i9 + i10];
                    if (b < 0) {
                        break;
                    }
                    cArr[i6 + i2 + i10] = (char) b;
                    i10++;
                }
                ap1Var.close();
                if (i10 != 0) {
                    qycVar.B(i10);
                    i2 += i10;
                } else {
                    int iY = qycVar.y();
                    if (iY <= 65535) {
                        i3 = i2 + 1;
                        cArr[i2 + i6] = (char) iY;
                    } else {
                        i3 = i2 + 1;
                        cArr[i6 + i2] = (char) ((iY >>> 10) + 55232);
                        char c2 = (char) ((iY & 1023) + 56320);
                        if (i3 < i7) {
                            i2 += 2;
                            cArr[i3 + i6] = c2;
                        } else {
                            snaVar.c = c2;
                        }
                    }
                    i2 = i3;
                }
            }
            if (i2 == 0) {
                i2 = -1;
            }
            if (i2 == -1) {
                u42Var.t = Math.min(u42Var.q.length, i6);
                this.A = -1;
                break;
            }
        }
        this.t = 0;
    }

    public final void G() {
        ib7 ib7Var = ib7.u;
        ib7Var.getClass();
        char[] cArr = this.z;
        cArr.getClass();
        if (cArr.length == 16384) {
            ib7Var.e(cArr);
            return;
        }
        throw new IllegalArgumentException(("Inconsistent internal invariant: unexpected array size " + cArr.length).toString());
    }

    @Override // defpackage.b2
    public final void c(int i, int i2) {
        ((StringBuilder) this.x).append(this.B.q, i, i2 - i);
    }

    @Override // defpackage.b2
    public final boolean d() throws EOFException {
        q();
        int i = this.t;
        while (true) {
            int iA = A(i);
            if (iA == -1) {
                this.t = iA;
                return false;
            }
            char c = this.B.q[iA];
            if (c != ' ' && c != '\n' && c != '\r' && c != '\t') {
                this.t = iA;
                return b2.w(c);
            }
            i = iA + 1;
        }
    }

    @Override // defpackage.b2
    public final String g() throws EOFException {
        l('\"');
        int i = this.t;
        u42 u42Var = this.B;
        int i2 = u42Var.t;
        char[] cArr = u42Var.q;
        int i3 = i;
        while (true) {
            if (i3 >= i2) {
                i3 = -1;
                break;
            }
            if (cArr[i3] == '\"') {
                break;
            }
            i3++;
        }
        if (i3 == -1) {
            int iA = A(i);
            int i4 = this.t;
            if (iA != -1) {
                return o(i4, iA, u42Var);
            }
            int i5 = i4 > 0 ? i4 - 1 : i4;
            b2.t(this, lra.p("Expected quotation mark '\"', but had '", (i4 == u42Var.t || i5 < 0) ? "EOF" : String.valueOf(u42Var.q[i5]), "' instead"), i5, null, 4);
            throw null;
        }
        for (int i6 = i; i6 < i3; i6++) {
            if (cArr[i6] == '\\') {
                return o(this.t, i6, u42Var);
            }
        }
        this.t = i3 + 1;
        return edg.r0(cArr, i, Math.min(i3, u42Var.t));
    }

    @Override // defpackage.b2
    public final byte h() throws EOFException {
        q();
        int i = this.t;
        while (true) {
            int iA = A(i);
            if (iA == -1) {
                this.t = iA;
                return (byte) 10;
            }
            int i2 = iA + 1;
            byte bC = ick.C(this.B.q[iA]);
            if (bC != 3) {
                this.t = i2;
                return bC;
            }
            i = i2;
        }
    }

    @Override // defpackage.b2
    public final void l(char c) throws EOFException {
        q();
        int i = this.t;
        while (true) {
            int iA = A(i);
            if (iA == -1) {
                this.t = iA;
                E(c);
                throw null;
            }
            int i2 = iA + 1;
            char c2 = this.B.q[iA];
            if (c2 != ' ' && c2 != '\n' && c2 != '\r' && c2 != '\t') {
                this.t = i2;
                if (c2 == c) {
                    return;
                }
                E(c);
                throw null;
            }
            i = i2;
        }
    }

    @Override // defpackage.b2
    public final void q() throws EOFException {
        int i = this.B.t - this.t;
        if (i > this.A) {
            return;
        }
        F(i);
    }

    @Override // defpackage.b2
    public final CharSequence v() {
        return this.B;
    }
}
