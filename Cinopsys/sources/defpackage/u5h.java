package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class u5h {
    public static final pq6 e = new pq6(new r8g(18), new j4h(8), 29);
    public final l47 a;
    public int b;
    public int c;
    public final boolean d;

    public u5h(u5h u5hVar, boolean z) {
        l47 l47Var;
        int i;
        int i2;
        l47 l47Var2;
        if (u5hVar == null || (l47Var2 = u5hVar.a) == null) {
            l47Var = new l47(null);
        } else {
            l47Var2.b();
            l47Var = new l47(l47Var2);
        }
        if (u5hVar != null) {
            i = u5hVar.b;
            i2 = u5hVar.c;
        } else {
            i = 0;
            i2 = 1000;
        }
        this(l47Var, i, i2, z);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d0  */
    public final void a(int i) {
        int iM0;
        if (i == 0) {
            return;
        }
        int i2 = this.c;
        int i3 = i2 + i;
        l47 l47Var = this.a;
        z2a z2aVarO = l47Var.o();
        int i4 = l47Var.c;
        if (i4 != 0 && l47Var.i(i4) >= i2 && l47Var.j(l47Var.c) <= i3) {
            int iK = l47Var.c;
            loop0: while (true) {
                char c = 0;
                while (true) {
                    if (iK == 0) {
                        break loop0;
                    }
                    if (c == 0) {
                        if (l47Var.h(iK) != 0 && l47Var.i(l47Var.h(iK)) >= i2) {
                            iK = l47Var.h(iK);
                            break;
                        }
                        c = 1;
                    } else if (c == 1) {
                        if (l47Var.m(iK) <= i3 && l47Var.g(iK) >= i2) {
                            z2aVarO.a(iK);
                        }
                        if (l47Var.l(iK) != 0 && l47Var.i(l47Var.l(iK)) >= i2 && l47Var.j(l47Var.l(iK)) <= i3) {
                            iK = l47Var.l(iK);
                            break;
                        }
                        c = 2;
                    } else if (c == 2) {
                        if (l47Var.k(iK) != 0) {
                            c = iK == l47Var.h(l47Var.k(iK)) ? (char) 1 : (char) 2;
                        }
                        iK = l47Var.k(iK);
                    }
                }
            }
        }
        int i5 = z2aVarO.b;
        int i6 = i2;
        int i7 = 0;
        for (int i8 = 0; i8 < i5; i8++) {
            int iC = z2aVarO.c(i8);
            long jN = l47Var.n(iC);
            int iM1 = gq4.m0(jN);
            int i9 = this.c;
            if (iM1 == i9) {
                iM0 = i3;
            } else {
                int iM2 = gq4.m0(jN);
                if (i9 > iM2 || iM2 > i3) {
                    iM0 = gq4.m0(jN);
                } else if (gq4.k0(jN)) {
                    iM0 = this.b;
                } else {
                    iM0 = i3;
                }
            }
            int i10 = (int) (jN & 2147483647L);
            int i11 = this.c;
            if (i10 == i11) {
                i10 = i3;
            } else if (i11 <= i10 && i10 <= i3) {
                if (gq4.l0(jN)) {
                    i10 = i3;
                } else {
                    i10 = this.b;
                }
            }
            long jF0 = (iM0 >= i10 || (iM0 == this.b && i10 == i3)) ? gq4.f0(iM0, iM0, false, false) : gq4.f0(iM0, i10, gq4.k0(jN), gq4.l0(jN));
            int iM = l47Var.m(iC);
            l47Var.b.g(iC + 2, jF0);
            l47Var.y(iC);
            int iM3 = gq4.m0(jF0);
            if (iM3 >= ((int) (jF0 & 2147483647L))) {
                l47Var.d(iC);
                l47Var.e(iC);
            } else if (iM3 < i6 || iM3 > i3 || (iM3 != iM && iM < i2)) {
                l47Var.d(iC);
                z2aVarO.g(i7, z2aVarO.c(i8));
                i7++;
            } else {
                i6 = iM3;
            }
        }
        for (int i12 = 0; i12 < i7; i12++) {
            int iC2 = z2aVarO.c(i12);
            l47Var.s(iC2, 0);
            l47Var.u(iC2, l47Var.n(iC2));
            l47Var.t(iC2, 0);
            l47Var.w(iC2, 0);
            l47Var.a(iC2);
        }
        z2aVarO.b = 0;
        l47Var.c();
        this.c += i;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d3  */
    public final void b(int i) {
        int iM0;
        if (i == 0) {
            return;
        }
        int i2 = this.b;
        int i3 = i2 - i;
        l47 l47Var = this.a;
        z2a z2aVarO = l47Var.o();
        int i4 = l47Var.c;
        if (i4 != 0 && l47Var.i(i4) >= i3 && l47Var.j(l47Var.c) <= i2) {
            int iK = l47Var.c;
            loop0: while (true) {
                char c = 0;
                while (true) {
                    if (iK == 0) {
                        break loop0;
                    }
                    if (c == 0) {
                        if (l47Var.h(iK) != 0 && l47Var.i(l47Var.h(iK)) >= i3) {
                            iK = l47Var.h(iK);
                            break;
                        }
                        c = 1;
                    } else if (c == 1) {
                        if (l47Var.m(iK) <= i2 && l47Var.g(iK) >= i3) {
                            z2aVarO.a(iK);
                        }
                        if (l47Var.l(iK) != 0 && l47Var.i(l47Var.l(iK)) >= i3 && l47Var.j(l47Var.l(iK)) <= i2) {
                            iK = l47Var.l(iK);
                            break;
                        }
                        c = 2;
                    } else if (c == 2) {
                        if (l47Var.k(iK) != 0) {
                            c = iK == l47Var.h(l47Var.k(iK)) ? (char) 1 : (char) 2;
                        }
                        iK = l47Var.k(iK);
                    }
                }
            }
        }
        int i5 = z2aVarO.b;
        int i6 = i3;
        int i7 = 0;
        for (int i8 = 0; i8 < i5; i8++) {
            int iC = z2aVarO.c(i8);
            long jN = l47Var.n(iC);
            int iM1 = gq4.m0(jN);
            int i9 = this.b;
            if (iM1 == i9) {
                iM0 = i3;
            } else {
                int iM2 = gq4.m0(jN);
                if (i3 > iM2 || iM2 >= i9) {
                    iM0 = gq4.m0(jN);
                } else if (gq4.k0(jN)) {
                    iM0 = i3;
                } else {
                    iM0 = this.c;
                }
            }
            int i10 = (int) (jN & 2147483647L);
            int i11 = this.b;
            if (i10 == i11) {
                i10 = i3;
            } else if (i3 <= i10 && i10 < i11) {
                if (gq4.l0(jN)) {
                    i10 = this.c;
                } else {
                    i10 = i3;
                }
            }
            long jF0 = (iM0 >= i10 || (iM0 == i3 && i10 == this.c)) ? gq4.f0(iM0, iM0, false, false) : gq4.f0(iM0, i10, gq4.k0(jN), gq4.l0(jN));
            int iM = l47Var.m(iC);
            l47Var.b.g(iC + 2, jF0);
            l47Var.y(iC);
            int iM3 = gq4.m0(jF0);
            if (iM3 >= ((int) (jF0 & 2147483647L))) {
                l47Var.d(iC);
                l47Var.e(iC);
            } else if (iM3 < i6 || iM3 > i2 || (iM3 != iM && iM < i3)) {
                l47Var.d(iC);
                z2aVarO.g(i7, z2aVarO.c(i8));
                i7++;
            } else {
                i6 = iM3;
            }
        }
        for (int i12 = 0; i12 < i7; i12++) {
            int iC2 = z2aVarO.c(i12);
            l47Var.s(iC2, 0);
            l47Var.u(iC2, l47Var.n(iC2));
            l47Var.t(iC2, 0);
            l47Var.w(iC2, 0);
            l47Var.a(iC2);
        }
        z2aVarO.b = 0;
        l47Var.c();
        this.b -= i;
    }

    public final int c() {
        return this.c - this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u5h)) {
            return false;
        }
        u5h u5hVar = (u5h) obj;
        if (this.b == u5hVar.b && this.c == u5hVar.c) {
            return e77.i(this.a, u5hVar.a);
        }
        return false;
    }

    public final int hashCode() {
        return (((this.a.hashCode() * 31) + this.b) * 31) + this.c;
    }

    public /* synthetic */ u5h(u5h u5hVar, int i) {
        this((i & 1) != 0 ? null : u5hVar, true);
    }

    public u5h(l47 l47Var, int i, int i2, boolean z) {
        this.a = l47Var;
        this.b = i;
        this.c = i2;
        this.d = z;
    }
}
