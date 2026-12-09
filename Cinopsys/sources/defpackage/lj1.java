package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class lj1 {
    public final /* synthetic */ byte a;
    public int b;
    public int c;
    public int d;
    public final Object e;

    public lj1(u[] uVarArr) {
        this.a = (byte) 0;
        this.b = -1;
        this.c = -1;
        this.d = 0;
        this.e = uVarArr;
    }

    public static void x(int i) throws n87 {
        if ((i & 3) != 0) {
            throw n87.e();
        }
    }

    public static void y(int i) throws n87 {
        if ((i & 7) != 0) {
            throw n87.e();
        }
    }

    public final x6e a(int i) {
        return new x6e(i, c6e.j0((u4h) this.e, i));
    }

    public final int b() {
        int iA = this.d;
        if (iA != 0) {
            this.b = iA;
            this.d = 0;
        } else {
            iA = ((ej2) this.e).A();
            this.b = iA;
        }
        if (iA == 0 || iA == this.c) {
            return Integer.MAX_VALUE;
        }
        return iA >>> 3;
    }

    public final void c(Object obj, qod qodVar, g25 g25Var) {
        int i = this.c;
        this.c = ((this.b >>> 3) << 3) | 4;
        try {
            qodVar.f(obj, this, g25Var);
            if (this.b != this.c) {
                throw n87.e();
            }
            this.c = i;
        } catch (Throwable th) {
            this.c = i;
            throw th;
        }
    }

    public final void d(Object obj, qod qodVar, g25 g25Var) throws n87 {
        ej2 ej2Var = (ej2) this.e;
        int iB = ej2Var.B();
        if (ej2Var.a >= 100) {
            throw new n87("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        if (iB < 0) {
            throw n87.d();
        }
        int i = ej2Var.i + ej2Var.g + iB;
        if (i < 0) {
            throw n87.e();
        }
        int i2 = ej2Var.j;
        if (i > i2) {
            throw n87.f();
        }
        ej2Var.j = i;
        ej2Var.D();
        ej2Var.a++;
        qodVar.f(obj, this, g25Var);
        if (ej2Var.h != 0) {
            throw new n87("Protocol message end-group tag did not match expected tag.");
        }
        ej2Var.a--;
        ej2Var.j = i2;
        ej2Var.D();
    }

    public final void e(h67 h67Var) throws n87 {
        int iA;
        int iA2;
        ej2 ej2Var = (ej2) this.e;
        boolean z = h67Var instanceof yk1;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    h67Var.add(Boolean.valueOf(ej2Var.e()));
                    if (ej2Var.d()) {
                        return;
                    } else {
                        iA = ej2Var.A();
                    }
                } while (iA == this.b);
                this.d = iA;
                return;
            }
            if (i2 != 2) {
                throw n87.c();
            }
            int iC = ej2Var.c() + ej2Var.B();
            do {
                h67Var.add(Boolean.valueOf(ej2Var.e()));
            } while (ej2Var.c() < iC);
            v(iC);
            return;
        }
        yk1 yk1Var = (yk1) h67Var;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                yk1Var.d(ej2Var.e());
                if (ej2Var.d()) {
                    return;
                } else {
                    iA2 = ej2Var.A();
                }
            } while (iA2 == this.b);
            this.d = iA2;
            return;
        }
        if (i3 != 2) {
            throw n87.c();
        }
        int iC2 = ej2Var.c() + ej2Var.B();
        do {
            yk1Var.d(ej2Var.e());
        } while (ej2Var.c() < iC2);
        v(iC2);
    }

    public final yt1 f() throws n87 {
        w(2);
        ej2 ej2Var = (ej2) this.e;
        byte[] bArr = ej2Var.d;
        int iR = ej2Var.r();
        int i = ej2Var.e;
        int i2 = ej2Var.g;
        if (iR <= i - i2 && iR > 0) {
            tt1 tt1VarE = yt1.e(bArr, i2, iR);
            ej2Var.g += iR;
            return tt1VarE;
        }
        if (iR == 0) {
            return yt1.t;
        }
        if (iR < 0) {
            throw n87.d();
        }
        byte[] bArrN = ej2Var.n(iR);
        if (bArrN != null) {
            return yt1.e(bArrN, 0, bArrN.length);
        }
        int i3 = ej2Var.g;
        int i4 = ej2Var.e;
        int length = i4 - i3;
        ej2Var.i += i4;
        ej2Var.g = 0;
        ej2Var.e = 0;
        ArrayList arrayListO = ej2Var.o(iR - length);
        byte[] bArr2 = new byte[iR];
        System.arraycopy(bArr, i3, bArr2, 0, length);
        int size = arrayListO.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayListO.get(i5);
            i5++;
            byte[] bArr3 = (byte[]) obj;
            System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
            length += bArr3.length;
        }
        tt1 tt1Var = yt1.t;
        return new tt1(bArr2);
    }

    public final void g(h67 h67Var) throws k87 {
        int iA;
        ej2 ej2Var = (ej2) this.e;
        if ((this.b & 7) != 2) {
            throw n87.c();
        }
        do {
            h67Var.add(f());
            if (ej2Var.d()) {
                return;
            } else {
                iA = ej2Var.A();
            }
        } while (iA == this.b);
        this.d = iA;
    }

    public final void h(h67 h67Var) throws n87 {
        int iA;
        int iA2;
        ej2 ej2Var = (ej2) this.e;
        boolean z = h67Var instanceof je4;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 1) {
                do {
                    h67Var.add(Double.valueOf(ej2Var.f()));
                    if (ej2Var.d()) {
                        return;
                    } else {
                        iA = ej2Var.A();
                    }
                } while (iA == this.b);
                this.d = iA;
                return;
            }
            if (i2 != 2) {
                throw n87.c();
            }
            int iB = ej2Var.B();
            y(iB);
            int iC = ej2Var.c() + iB;
            do {
                h67Var.add(Double.valueOf(ej2Var.f()));
            } while (ej2Var.c() < iC);
            return;
        }
        je4 je4Var = (je4) h67Var;
        int i3 = i & 7;
        if (i3 == 1) {
            do {
                je4Var.d(ej2Var.f());
                if (ej2Var.d()) {
                    return;
                } else {
                    iA2 = ej2Var.A();
                }
            } while (iA2 == this.b);
            this.d = iA2;
            return;
        }
        if (i3 != 2) {
            throw n87.c();
        }
        int iB2 = ej2Var.B();
        y(iB2);
        int iC2 = ej2Var.c() + iB2;
        do {
            je4Var.d(ej2Var.f());
        } while (ej2Var.c() < iC2);
    }

    public final void i(h67 h67Var) throws n87 {
        int iA;
        int iA2;
        ej2 ej2Var = (ej2) this.e;
        boolean z = h67Var instanceof h47;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    h67Var.add(Integer.valueOf(ej2Var.g()));
                    if (ej2Var.d()) {
                        return;
                    } else {
                        iA = ej2Var.A();
                    }
                } while (iA == this.b);
                this.d = iA;
                return;
            }
            if (i2 != 2) {
                throw n87.c();
            }
            int iC = ej2Var.c() + ej2Var.B();
            do {
                h67Var.add(Integer.valueOf(ej2Var.g()));
            } while (ej2Var.c() < iC);
            v(iC);
            return;
        }
        h47 h47Var = (h47) h67Var;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                h47Var.d(ej2Var.g());
                if (ej2Var.d()) {
                    return;
                } else {
                    iA2 = ej2Var.A();
                }
            } while (iA2 == this.b);
            this.d = iA2;
            return;
        }
        if (i3 != 2) {
            throw n87.c();
        }
        int iC2 = ej2Var.c() + ej2Var.B();
        do {
            h47Var.d(ej2Var.g());
        } while (ej2Var.c() < iC2);
        v(iC2);
    }

    public final void j(h67 h67Var) throws n87 {
        int iA;
        int iA2;
        ej2 ej2Var = (ej2) this.e;
        boolean z = h67Var instanceof h47;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 2) {
                int iB = ej2Var.B();
                x(iB);
                int iC = ej2Var.c() + iB;
                do {
                    h67Var.add(Integer.valueOf(ej2Var.h()));
                } while (ej2Var.c() < iC);
                return;
            }
            if (i2 != 5) {
                throw n87.c();
            }
            do {
                h67Var.add(Integer.valueOf(ej2Var.h()));
                if (ej2Var.d()) {
                    return;
                } else {
                    iA = ej2Var.A();
                }
            } while (iA == this.b);
            this.d = iA;
            return;
        }
        h47 h47Var = (h47) h67Var;
        int i3 = i & 7;
        if (i3 == 2) {
            int iB2 = ej2Var.B();
            x(iB2);
            int iC2 = ej2Var.c() + iB2;
            do {
                h47Var.d(ej2Var.h());
            } while (ej2Var.c() < iC2);
            return;
        }
        if (i3 != 5) {
            throw n87.c();
        }
        do {
            h47Var.d(ej2Var.h());
            if (ej2Var.d()) {
                return;
            } else {
                iA2 = ej2Var.A();
            }
        } while (iA2 == this.b);
        this.d = iA2;
    }

    public final void k(h67 h67Var) throws n87 {
        int iA;
        int iA2;
        ej2 ej2Var = (ej2) this.e;
        boolean z = h67Var instanceof sf8;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 1) {
                do {
                    h67Var.add(Long.valueOf(ej2Var.i()));
                    if (ej2Var.d()) {
                        return;
                    } else {
                        iA = ej2Var.A();
                    }
                } while (iA == this.b);
                this.d = iA;
                return;
            }
            if (i2 != 2) {
                throw n87.c();
            }
            int iB = ej2Var.B();
            y(iB);
            int iC = ej2Var.c() + iB;
            do {
                h67Var.add(Long.valueOf(ej2Var.i()));
            } while (ej2Var.c() < iC);
            return;
        }
        sf8 sf8Var = (sf8) h67Var;
        int i3 = i & 7;
        if (i3 == 1) {
            do {
                sf8Var.d(ej2Var.i());
                if (ej2Var.d()) {
                    return;
                } else {
                    iA2 = ej2Var.A();
                }
            } while (iA2 == this.b);
            this.d = iA2;
            return;
        }
        if (i3 != 2) {
            throw n87.c();
        }
        int iB2 = ej2Var.B();
        y(iB2);
        int iC2 = ej2Var.c() + iB2;
        do {
            sf8Var.d(ej2Var.i());
        } while (ej2Var.c() < iC2);
    }

    public final void l(h67 h67Var) throws n87 {
        int iA;
        int iA2;
        ej2 ej2Var = (ej2) this.e;
        boolean z = h67Var instanceof hg5;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 2) {
                int iB = ej2Var.B();
                x(iB);
                int iC = ej2Var.c() + iB;
                do {
                    h67Var.add(Float.valueOf(ej2Var.j()));
                } while (ej2Var.c() < iC);
                return;
            }
            if (i2 != 5) {
                throw n87.c();
            }
            do {
                h67Var.add(Float.valueOf(ej2Var.j()));
                if (ej2Var.d()) {
                    return;
                } else {
                    iA = ej2Var.A();
                }
            } while (iA == this.b);
            this.d = iA;
            return;
        }
        hg5 hg5Var = (hg5) h67Var;
        int i3 = i & 7;
        if (i3 == 2) {
            int iB2 = ej2Var.B();
            x(iB2);
            int iC2 = ej2Var.c() + iB2;
            do {
                hg5Var.d(ej2Var.j());
            } while (ej2Var.c() < iC2);
            return;
        }
        if (i3 != 5) {
            throw n87.c();
        }
        do {
            hg5Var.d(ej2Var.j());
            if (ej2Var.d()) {
                return;
            } else {
                iA2 = ej2Var.A();
            }
        } while (iA2 == this.b);
        this.d = iA2;
    }

    public final void m(h67 h67Var) throws n87 {
        int iA;
        int iA2;
        ej2 ej2Var = (ej2) this.e;
        boolean z = h67Var instanceof h47;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    h67Var.add(Integer.valueOf(ej2Var.k()));
                    if (ej2Var.d()) {
                        return;
                    } else {
                        iA = ej2Var.A();
                    }
                } while (iA == this.b);
                this.d = iA;
                return;
            }
            if (i2 != 2) {
                throw n87.c();
            }
            int iC = ej2Var.c() + ej2Var.B();
            do {
                h67Var.add(Integer.valueOf(ej2Var.k()));
            } while (ej2Var.c() < iC);
            v(iC);
            return;
        }
        h47 h47Var = (h47) h67Var;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                h47Var.d(ej2Var.k());
                if (ej2Var.d()) {
                    return;
                } else {
                    iA2 = ej2Var.A();
                }
            } while (iA2 == this.b);
            this.d = iA2;
            return;
        }
        if (i3 != 2) {
            throw n87.c();
        }
        int iC2 = ej2Var.c() + ej2Var.B();
        do {
            h47Var.d(ej2Var.k());
        } while (ej2Var.c() < iC2);
        v(iC2);
    }

    public final void n(h67 h67Var) throws n87 {
        int iA;
        int iA2;
        ej2 ej2Var = (ej2) this.e;
        boolean z = h67Var instanceof sf8;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    h67Var.add(Long.valueOf(ej2Var.l()));
                    if (ej2Var.d()) {
                        return;
                    } else {
                        iA = ej2Var.A();
                    }
                } while (iA == this.b);
                this.d = iA;
                return;
            }
            if (i2 != 2) {
                throw n87.c();
            }
            int iC = ej2Var.c() + ej2Var.B();
            do {
                h67Var.add(Long.valueOf(ej2Var.l()));
            } while (ej2Var.c() < iC);
            v(iC);
            return;
        }
        sf8 sf8Var = (sf8) h67Var;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                sf8Var.d(ej2Var.l());
                if (ej2Var.d()) {
                    return;
                } else {
                    iA2 = ej2Var.A();
                }
            } while (iA2 == this.b);
            this.d = iA2;
            return;
        }
        if (i3 != 2) {
            throw n87.c();
        }
        int iC2 = ej2Var.c() + ej2Var.B();
        do {
            sf8Var.d(ej2Var.l());
        } while (ej2Var.c() < iC2);
        v(iC2);
    }

    public final void o(h67 h67Var) throws n87 {
        int iA;
        int iA2;
        ej2 ej2Var = (ej2) this.e;
        boolean z = h67Var instanceof h47;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 2) {
                int iB = ej2Var.B();
                x(iB);
                int iC = ej2Var.c() + iB;
                do {
                    h67Var.add(Integer.valueOf(ej2Var.u()));
                } while (ej2Var.c() < iC);
                return;
            }
            if (i2 != 5) {
                throw n87.c();
            }
            do {
                h67Var.add(Integer.valueOf(ej2Var.u()));
                if (ej2Var.d()) {
                    return;
                } else {
                    iA = ej2Var.A();
                }
            } while (iA == this.b);
            this.d = iA;
            return;
        }
        h47 h47Var = (h47) h67Var;
        int i3 = i & 7;
        if (i3 == 2) {
            int iB2 = ej2Var.B();
            x(iB2);
            int iC2 = ej2Var.c() + iB2;
            do {
                h47Var.d(ej2Var.u());
            } while (ej2Var.c() < iC2);
            return;
        }
        if (i3 != 5) {
            throw n87.c();
        }
        do {
            h47Var.d(ej2Var.u());
            if (ej2Var.d()) {
                return;
            } else {
                iA2 = ej2Var.A();
            }
        } while (iA2 == this.b);
        this.d = iA2;
    }

    public final void p(h67 h67Var) throws n87 {
        int iA;
        int iA2;
        ej2 ej2Var = (ej2) this.e;
        boolean z = h67Var instanceof sf8;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 1) {
                do {
                    h67Var.add(Long.valueOf(ej2Var.v()));
                    if (ej2Var.d()) {
                        return;
                    } else {
                        iA = ej2Var.A();
                    }
                } while (iA == this.b);
                this.d = iA;
                return;
            }
            if (i2 != 2) {
                throw n87.c();
            }
            int iB = ej2Var.B();
            y(iB);
            int iC = ej2Var.c() + iB;
            do {
                h67Var.add(Long.valueOf(ej2Var.v()));
            } while (ej2Var.c() < iC);
            return;
        }
        sf8 sf8Var = (sf8) h67Var;
        int i3 = i & 7;
        if (i3 == 1) {
            do {
                sf8Var.d(ej2Var.v());
                if (ej2Var.d()) {
                    return;
                } else {
                    iA2 = ej2Var.A();
                }
            } while (iA2 == this.b);
            this.d = iA2;
            return;
        }
        if (i3 != 2) {
            throw n87.c();
        }
        int iB2 = ej2Var.B();
        y(iB2);
        int iC2 = ej2Var.c() + iB2;
        do {
            sf8Var.d(ej2Var.v());
        } while (ej2Var.c() < iC2);
    }

    public final void q(h67 h67Var) throws n87 {
        int iA;
        int iA2;
        ej2 ej2Var = (ej2) this.e;
        boolean z = h67Var instanceof h47;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    h67Var.add(Integer.valueOf(ej2Var.w()));
                    if (ej2Var.d()) {
                        return;
                    } else {
                        iA = ej2Var.A();
                    }
                } while (iA == this.b);
                this.d = iA;
                return;
            }
            if (i2 != 2) {
                throw n87.c();
            }
            int iC = ej2Var.c() + ej2Var.B();
            do {
                h67Var.add(Integer.valueOf(ej2Var.w()));
            } while (ej2Var.c() < iC);
            v(iC);
            return;
        }
        h47 h47Var = (h47) h67Var;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                h47Var.d(ej2Var.w());
                if (ej2Var.d()) {
                    return;
                } else {
                    iA2 = ej2Var.A();
                }
            } while (iA2 == this.b);
            this.d = iA2;
            return;
        }
        if (i3 != 2) {
            throw n87.c();
        }
        int iC2 = ej2Var.c() + ej2Var.B();
        do {
            h47Var.d(ej2Var.w());
        } while (ej2Var.c() < iC2);
        v(iC2);
    }

    public final void r(h67 h67Var) throws n87 {
        int iA;
        int iA2;
        ej2 ej2Var = (ej2) this.e;
        boolean z = h67Var instanceof sf8;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    h67Var.add(Long.valueOf(ej2Var.x()));
                    if (ej2Var.d()) {
                        return;
                    } else {
                        iA = ej2Var.A();
                    }
                } while (iA == this.b);
                this.d = iA;
                return;
            }
            if (i2 != 2) {
                throw n87.c();
            }
            int iC = ej2Var.c() + ej2Var.B();
            do {
                h67Var.add(Long.valueOf(ej2Var.x()));
            } while (ej2Var.c() < iC);
            v(iC);
            return;
        }
        sf8 sf8Var = (sf8) h67Var;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                sf8Var.d(ej2Var.x());
                if (ej2Var.d()) {
                    return;
                } else {
                    iA2 = ej2Var.A();
                }
            } while (iA2 == this.b);
            this.d = iA2;
            return;
        }
        if (i3 != 2) {
            throw n87.c();
        }
        int iC2 = ej2Var.c() + ej2Var.B();
        do {
            sf8Var.d(ej2Var.x());
        } while (ej2Var.c() < iC2);
        v(iC2);
    }

    public final void s(h67 h67Var, boolean z) throws k87 {
        String strY;
        int iA;
        ej2 ej2Var = (ej2) this.e;
        if ((this.b & 7) != 2) {
            throw n87.c();
        }
        do {
            if (z) {
                w(2);
                strY = ej2Var.z();
            } else {
                w(2);
                strY = ej2Var.y();
            }
            h67Var.add(strY);
            if (ej2Var.d()) {
                return;
            } else {
                iA = ej2Var.A();
            }
        } while (iA == this.b);
        this.d = iA;
    }

    public final void t(h67 h67Var) throws n87 {
        int iA;
        int iA2;
        ej2 ej2Var = (ej2) this.e;
        boolean z = h67Var instanceof h47;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    h67Var.add(Integer.valueOf(ej2Var.B()));
                    if (ej2Var.d()) {
                        return;
                    } else {
                        iA = ej2Var.A();
                    }
                } while (iA == this.b);
                this.d = iA;
                return;
            }
            if (i2 != 2) {
                throw n87.c();
            }
            int iC = ej2Var.c() + ej2Var.B();
            do {
                h67Var.add(Integer.valueOf(ej2Var.B()));
            } while (ej2Var.c() < iC);
            v(iC);
            return;
        }
        h47 h47Var = (h47) h67Var;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                h47Var.d(ej2Var.B());
                if (ej2Var.d()) {
                    return;
                } else {
                    iA2 = ej2Var.A();
                }
            } while (iA2 == this.b);
            this.d = iA2;
            return;
        }
        if (i3 != 2) {
            throw n87.c();
        }
        int iC2 = ej2Var.c() + ej2Var.B();
        do {
            h47Var.d(ej2Var.B());
        } while (ej2Var.c() < iC2);
        v(iC2);
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                int i = this.b;
                u4h u4hVar = (u4h) this.e;
                xad xadVarJ0 = c6e.j0(u4hVar, i);
                int i2 = this.c;
                xad xadVarJ1 = c6e.j0(u4hVar, i2);
                int i3 = this.d;
                StringBuilder sb = new StringBuilder("SelectionInfo(id=1, range=(");
                sb.append(i);
                sb.append("-");
                sb.append(xadVarJ0);
                sb.append(",");
                sb.append(i2);
                sb.append("-");
                sb.append(xadVarJ1);
                sb.append("), prevOffset=");
                return bjb.r(sb, i3, ")");
            default:
                return super.toString();
        }
    }

    public final void u(h67 h67Var) throws n87 {
        int iA;
        int iA2;
        ej2 ej2Var = (ej2) this.e;
        boolean z = h67Var instanceof sf8;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    h67Var.add(Long.valueOf(ej2Var.C()));
                    if (ej2Var.d()) {
                        return;
                    } else {
                        iA = ej2Var.A();
                    }
                } while (iA == this.b);
                this.d = iA;
                return;
            }
            if (i2 != 2) {
                throw n87.c();
            }
            int iC = ej2Var.c() + ej2Var.B();
            do {
                h67Var.add(Long.valueOf(ej2Var.C()));
            } while (ej2Var.c() < iC);
            v(iC);
            return;
        }
        sf8 sf8Var = (sf8) h67Var;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                sf8Var.d(ej2Var.C());
                if (ej2Var.d()) {
                    return;
                } else {
                    iA2 = ej2Var.A();
                }
            } while (iA2 == this.b);
            this.d = iA2;
            return;
        }
        if (i3 != 2) {
            throw n87.c();
        }
        int iC2 = ej2Var.c() + ej2Var.B();
        do {
            sf8Var.d(ej2Var.C());
        } while (ej2Var.c() < iC2);
        v(iC2);
    }

    public final void v(int i) throws n87 {
        if (((ej2) this.e).c() != i) {
            throw n87.f();
        }
    }

    public final void w(int i) throws k87 {
        if ((this.b & 7) != i) {
            throw n87.c();
        }
    }

    public lj1(ej2 ej2Var) {
        this.a = (byte) 1;
        this.d = 0;
        Charset charset = k67.a;
        this.e = ej2Var;
        ej2Var.b = this;
    }

    public lj1(int i, int i2, int i3, u4h u4hVar) {
        this.a = (byte) 2;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = u4hVar;
    }
}
