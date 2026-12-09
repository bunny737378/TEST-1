package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class l47 {
    public static final pq6 g = new pq6(new qj3((byte) 23), new et6(10), 29);
    public final p3a a;
    public final e3a b;
    public int c;
    public int d;
    public int e;
    public z2a f;

    public l47(l47 l47Var) {
        int i;
        int i2;
        p3a p3aVar;
        e3a e3aVar;
        int i3;
        if (l47Var != null) {
            p3a p3aVar2 = new p3a(l47Var.a.b);
            p3aVar2.c(l47Var.a);
            e3a e3aVar2 = new e3a(l47Var.b.b);
            e3aVar2.b(e3aVar2.b, l47Var.b);
            int i4 = l47Var.c;
            int i5 = l47Var.d;
            i = i4;
            i2 = l47Var.e;
            p3aVar = p3aVar2;
            e3aVar = e3aVar2;
            i3 = i5;
        } else {
            i = 0;
            i2 = 0;
            p3aVar = new p3a();
            e3aVar = new e3a();
            i3 = 1;
        }
        this(p3aVar, e3aVar, i, i3, i2);
        p3a p3aVar3 = p3aVar;
        e3a e3aVar3 = e3aVar;
        if (l47Var == null) {
            long jF0 = gq4.f0(Integer.MAX_VALUE, Integer.MIN_VALUE, false, false);
            e3aVar3.a(gq4.f0(0, 0, false, false));
            e3aVar3.a(0L);
            e3aVar3.a(jF0);
            e3aVar3.a(jF0);
            p3aVar3.b(null);
        }
    }

    public final void a(int i) {
        int iH = this.c;
        int i2 = 0;
        while (iH != 0) {
            i2 = iH;
            iH = m(i) <= m(iH) ? h(iH) : l(iH);
        }
        v(i, i2);
        if (i2 == 0) {
            this.c = i;
        } else if (m(i) <= m(i2)) {
            t(i2, i);
        } else {
            w(i2, i);
        }
        y(i2);
        while (i != this.c && f(k(i)) == 0) {
            int iK = k(k(i));
            if (k(i) == h(iK)) {
                int iL = l(iK);
                if (f(iL) == 0) {
                    s(iL, 1);
                    s(k(i), 1);
                    s(iK, 0);
                    i = iK;
                } else {
                    if (i == l(k(i))) {
                        i = k(i);
                        q(i);
                    }
                    s(k(i), 1);
                    s(iK, 0);
                    r(iK);
                }
            } else {
                int iH2 = h(iK);
                if (f(iH2) == 0) {
                    s(iH2, 1);
                    s(k(i), 1);
                    s(iK, 0);
                    i = iK;
                } else {
                    if (i == h(k(i))) {
                        i = k(i);
                        r(i);
                    }
                    s(k(i), 1);
                    s(iK, 0);
                    q(iK);
                }
            }
        }
        s(this.c, 1);
    }

    public final void b() {
        e3a e3aVar;
        if (this.e == 0) {
            return;
        }
        z2a z2aVarO = o();
        z2aVarO.b(p());
        int iP = p();
        int i = 0;
        int i2 = 0;
        while (true) {
            e3aVar = this.b;
            if (i >= iP) {
                break;
            }
            if (gq4.l0(e3aVar.e(i << 2))) {
                i2++;
            }
            z2aVarO.a((i - i2) << 2);
            i++;
        }
        this.c = z2aVarO.c(this.c / 4);
        int i3 = 4;
        int i4 = 4;
        while (true) {
            int i5 = e3aVar.b;
            p3a p3aVar = this.a;
            if (i3 >= i5) {
                e3aVar.f(i4, i5);
                int i6 = p3aVar.b;
                p3aVar.n(i6 - this.e, i6);
                this.e = 0;
                z2aVarO.b = 0;
                return;
            }
            long jE = e3aVar.e(i3);
            if (gq4.l0(jE)) {
                i3 += 4;
            } else {
                long j = 2147483647L & jE;
                if (i4 != i3) {
                    e3aVar.g(i4, (jE & (-2147483648L)) | ((long) z2aVarO.c(((int) j) / 4)));
                    long jE2 = e3aVar.e(i3 + 1);
                    e3aVar.g(i4 + 1, (((long) z2aVarO.c(((int) (jE2 >> 32)) / 4)) << 32) | (((long) z2aVarO.c(((int) (jE2 & 4294967295L)) / 4)) & 4294967295L));
                    e3aVar.g(i4 + 2, e3aVar.e(i3 + 2));
                    e3aVar.g(i4 + 3, e3aVar.e(i3 + 3));
                    p3aVar.p(i4 / 4, p3aVar.h(i3 / 4));
                } else {
                    e3aVar.g(i4, (jE & (-2147483648L)) | ((long) z2aVarO.c(((int) j) / 4)));
                    long jE3 = e3aVar.e(i3 + 1);
                    e3aVar.g(i4 + 1, (((long) z2aVarO.c(((int) (jE3 >> 32)) / 4)) << 32) | (((long) z2aVarO.c(((int) (jE3 & 4294967295L)) / 4)) & 4294967295L));
                }
                i3 += 4;
                i4 += 4;
            }
        }
    }

    public final void c() {
        if (p() <= 64 || this.e < p() / 2) {
            return;
        }
        b();
    }

    public final void d(int i) {
        int iK;
        int iH;
        int iK2;
        int iK3;
        int iF = f(i);
        if (h(i) == 0) {
            iH = l(i);
            iK2 = k(i);
            x(i, l(i));
            y(iK2);
            y(0);
        } else if (l(i) == 0) {
            iH = h(i);
            iK2 = k(i);
            x(i, h(i));
            y(iK2);
            y(0);
        } else {
            int iL = l(i);
            while (h(iL) != 0) {
                iL = h(iL);
            }
            int iF2 = f(iL);
            int iL2 = l(iL);
            if (k(iL) == i) {
                iK = iL;
            } else {
                iK = k(iL);
                x(iL, l(iL));
                w(iL, l(i));
                v(l(iL), iL);
            }
            t(iL, h(i));
            v(h(iL), iL);
            s(iL, f(i));
            u(iL, this.b.e(i + 3));
            x(i, iL);
            y(iK);
            y(iL);
            iF = iF2;
            iH = iL2;
            iK2 = iK;
        }
        if (iF == 1) {
            while (iH != this.c && f(iH) == 1) {
                if (iH == h(iK2)) {
                    int iL3 = l(iK2);
                    if (f(iL3) == 0) {
                        s(iL3, 1);
                        s(iK2, 0);
                        q(iK2);
                        iL3 = l(iK2);
                    }
                    if (f(h(iL3)) == 1 && f(l(iL3)) == 1) {
                        s(iL3, 0);
                        iK3 = k(iK2);
                        iH = iK2;
                        iK2 = iK3;
                    } else {
                        if (f(l(iL3)) == 1) {
                            s(h(iL3), 1);
                            s(iL3, 0);
                            r(iL3);
                            iL3 = l(iK2);
                        }
                        s(iL3, f(iK2));
                        s(iK2, 1);
                        s(l(iL3), 1);
                        q(iK2);
                        iH = this.c;
                    }
                } else {
                    int iH2 = h(iK2);
                    if (f(iH2) == 0) {
                        s(iH2, 1);
                        s(iK2, 0);
                        r(iK2);
                        iH2 = h(iK2);
                    }
                    if (f(l(iH2)) == 1 && f(h(iH2)) == 1) {
                        s(iH2, 0);
                        iK3 = k(iK2);
                        iH = iK2;
                        iK2 = iK3;
                    } else {
                        if (f(h(iH2)) == 1) {
                            s(l(iH2), 1);
                            s(iH2, 0);
                            q(iH2);
                            iH2 = h(iK2);
                        }
                        s(iH2, f(iK2));
                        s(iK2, 1);
                        s(h(iH2), 1);
                        r(iK2);
                        iH = this.c;
                    }
                }
            }
            s(iH, 1);
        }
    }

    public final void e(int i) {
        e3a e3aVar = this.b;
        e3aVar.g(i, e3aVar.e(i) | 2147483648L);
        this.e++;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l47)) {
            return false;
        }
        int i = this.c + 3;
        e3a e3aVar = this.b;
        long jE = e3aVar.e(i);
        l47 l47Var = (l47) obj;
        e3a e3aVar2 = l47Var.b;
        if (jE != e3aVar2.e(l47Var.c + 3) || p() - this.e != l47Var.p() - l47Var.e) {
            return false;
        }
        int i2 = 4;
        int i3 = 4;
        while (i2 < e3aVar.b && i3 < e3aVar2.b) {
            if (gq4.l0(e3aVar.e(i2))) {
                i2 += 4;
            } else {
                if (!gq4.l0(e3aVar2.e(i3))) {
                    if (e3aVar.e(i2 + 2) != e3aVar2.e(i3 + 2)) {
                        return false;
                    }
                    if (!e77.i(this.a.h(i2 / 4), l47Var.a.h(i3 / 4))) {
                        return false;
                    }
                    i2 += 4;
                }
                i3 += 4;
            }
        }
        return true;
    }

    public final int f(int i) {
        return !gq4.k0(this.b.e(i)) ? 1 : 0;
    }

    public final int g(int i) {
        return (int) (n(i) & 2147483647L);
    }

    public final int h(int i) {
        return (int) (this.b.e(i + 1) >> 32);
    }

    public final int hashCode() {
        int i = 4;
        int iHashCode = 0;
        while (true) {
            e3a e3aVar = this.b;
            if (i >= e3aVar.b) {
                return iHashCode;
            }
            if (!gq4.l0(e3aVar.e(i))) {
                int iG = (g(i) + ((m(i) + (iHashCode * 31)) * 31)) * 31;
                Object objH = this.a.h(i / 4);
                iHashCode = iG + (objH != null ? objH.hashCode() : 0);
            }
            i += 4;
        }
    }

    public final int i(int i) {
        return (int) (this.b.e(i + 3) & 2147483647L);
    }

    public final int j(int i) {
        return gq4.m0(this.b.e(i + 3));
    }

    public final int k(int i) {
        return (int) (this.b.e(i) & 2147483647L);
    }

    public final int l(int i) {
        return (int) (this.b.e(i + 1) & 4294967295L);
    }

    public final int m(int i) {
        return gq4.m0(n(i));
    }

    public final long n(int i) {
        return this.b.e(i + 2);
    }

    public final z2a o() {
        z2a z2aVar = this.f;
        if (z2aVar != null) {
            return z2aVar;
        }
        z2a z2aVar2 = new z2a();
        this.f = z2aVar2;
        return z2aVar2;
    }

    public final int p() {
        return this.b.b / 4;
    }

    public final void q(int i) {
        int iL = l(i);
        w(i, h(iL));
        if (h(iL) != 0) {
            v(h(iL), i);
        }
        v(iL, k(i));
        if (k(i) == 0) {
            this.c = iL;
        } else if (h(k(i)) == i) {
            t(k(i), iL);
        } else {
            w(k(i), iL);
        }
        t(iL, i);
        v(i, iL);
        y(i);
        y(k(i));
    }

    public final void r(int i) {
        int iH = h(i);
        t(i, l(iH));
        if (l(iH) != 0) {
            v(l(iH), i);
        }
        v(iH, k(i));
        if (k(i) == 0) {
            this.c = iH;
        } else if (l(k(i)) == i) {
            w(k(i), iH);
        } else {
            t(k(i), iH);
        }
        w(iH, i);
        v(i, iH);
        y(i);
        y(k(i));
    }

    public final void s(int i, int i2) {
        e3a e3aVar = this.b;
        long jE = e3aVar.e(i);
        e3aVar.g(i, i2 == 0 ? jE | Long.MIN_VALUE : jE & Long.MAX_VALUE);
    }

    public final void t(int i, int i2) {
        int i3 = i + 1;
        e3a e3aVar = this.b;
        e3aVar.g(i3, (((long) i2) << 32) | (((long) ((int) (e3aVar.e(i3) & 4294967295L))) & 4294967295L));
    }

    public final void u(int i, long j) {
        this.b.g(i + 3, j);
    }

    public final void v(int i, int i2) {
        e3a e3aVar = this.b;
        e3aVar.g(i, (e3aVar.e(i) & (-2147483648L)) | ((long) i2));
    }

    public final void w(int i, int i2) {
        int i3 = i + 1;
        e3a e3aVar = this.b;
        e3aVar.g(i3, (((long) ((int) (e3aVar.e(i3) >> 32))) << 32) | (((long) i2) & 4294967295L));
    }

    public final void x(int i, int i2) {
        if (i == i2) {
            return;
        }
        if (k(i) == 0) {
            this.c = i2;
        } else if (i == h(k(i))) {
            t(k(i), i2);
        } else {
            w(k(i), i2);
        }
        if (i2 == 0) {
            return;
        }
        v(i2, k(i));
    }

    public final void y(int i) {
        while (i != 0) {
            long jE = this.b.e(i + 3);
            int iMin = Math.min(m(i), Math.min(j(h(i)), j(l(i))));
            int iMax = Math.max(g(i), Math.max(i(h(i)), i(l(i))));
            if (gq4.m0(jE) == iMin && ((int) (jE & 2147483647L)) == iMax) {
                return;
            }
            u(i, gq4.f0(iMin, iMax, false, false));
            i = k(i);
        }
    }

    public l47(p3a p3aVar, e3a e3aVar, int i, int i2, int i3) {
        this.a = p3aVar;
        this.b = e3aVar;
        this.c = i;
        this.d = i2;
        this.e = i3;
    }
}
