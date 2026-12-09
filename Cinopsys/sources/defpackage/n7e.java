package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class n7e {
    public final egi a;
    public final u4h b;
    public final boolean c;
    public final boolean d;
    public final float e;
    public final n2h f;
    public final r0h g;
    public final q7e h;
    public long i;
    public g9j j;
    public final String k;

    public n7e(egi egiVar, u4h u4hVar, boolean z, boolean z2, float f, n2h n2hVar) {
        this.a = egiVar;
        this.b = u4hVar;
        this.c = z;
        this.d = z2;
        this.e = f;
        this.f = n2hVar;
        syf syfVarR = xw2.r();
        gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
        syf syfVarU = xw2.u(syfVarR);
        try {
            r0h r0hVarF = egiVar.f();
            this.g = r0hVarF;
            this.h = egiVar.e();
            xw2.x(syfVarR, syfVarU, gt5VarE);
            this.i = r0hVarF.v;
            this.k = r0hVarF.u.toString();
        } catch (Throwable th) {
            xw2.x(syfVarR, syfVarU, gt5VarE);
            throw th;
        }
    }

    public final void a() {
        if (this.k.length() > 0) {
            r0h r0hVar = this.g;
            boolean zD = h5h.d(r0hVar.v);
            egi egiVar = this.a;
            if (zD) {
                egi.l(egiVar, "", ual.c((int) (r0hVar.v >> 32), (int) (this.i & 4294967295L)), !this.c, this.d, 4);
            } else {
                egiVar.c(this.d);
            }
            this.i = this.a.f().v;
            this.j = g9j.q;
        }
    }

    public final boolean b() {
        u4h u4hVar = this.b;
        if (u4hVar == null) {
            return true;
        }
        long j = this.i;
        int i = h5h.c;
        return u4hVar.k((int) (j & 4294967295L)) == xad.q;
    }

    public final int c(u4h u4hVar, int i) {
        long j = this.i;
        int i2 = h5h.c;
        int i3 = (int) (j & 4294967295L);
        n2h n2hVar = this.f;
        if (Float.isNaN(n2hVar.a)) {
            n2hVar.a = u4hVar.c(i3).a;
        }
        q1a q1aVar = u4hVar.b;
        int iD = q1aVar.d(i3) + i;
        if (iD < 0) {
            return Integer.MIN_VALUE;
        }
        if (iD >= q1aVar.f) {
            return Integer.MAX_VALUE;
        }
        float fB = q1aVar.b(iD) - 1.0f;
        float f = n2hVar.a;
        if ((b() && f >= u4hVar.i(iD)) || (!b() && f <= u4hVar.h(iD))) {
            return q1aVar.c(iD, true);
        }
        return q1aVar.g((((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(fB)) & 4294967295L));
    }

    public final int d(int i) {
        long j = this.g.v;
        int i2 = h5h.c;
        int i3 = (int) (j & 4294967295L);
        u4h u4hVar = this.b;
        if (u4hVar != null) {
            q1a q1aVar = u4hVar.b;
            float f = this.e;
            if (!Float.isNaN(f)) {
                b1d b1dVarL = u4hVar.c(i3).l(0.0f, f * i);
                float f2 = b1dVarL.d;
                float f3 = b1dVarL.b;
                float fB = q1aVar.b(q1aVar.e(f3));
                if (Math.abs(f3 - fB) > Math.abs(f2 - fB)) {
                    return q1aVar.g(b1dVarL.g());
                }
                return q1aVar.g((((long) Float.floatToRawIntBits(b1dVarL.a)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L));
            }
        }
        return i3;
    }

    public final void e() {
        u4h u4hVar = this.b;
        int iC = u4hVar != null ? c(u4hVar, 1) : Integer.MAX_VALUE;
        if (iC == Integer.MAX_VALUE) {
            this.f.a = Float.NaN;
        }
        String str = this.k;
        if (str.length() > 0) {
            long j = this.i;
            int i = h5h.c;
            int i2 = (int) (j & 4294967295L);
            int length = str.length();
            if (iC > length) {
                iC = length;
            }
            long jM = z6e.M(iC, i2, this.a);
            int i3 = (int) (jM >> 32);
            g9j g9jVarG = jz1.G(jM);
            if (i3 != i2 || !h5h.d(this.i)) {
                this.i = ual.c(i3, i3);
            }
            if (g9jVarG != null) {
                this.j = g9jVarG;
            }
        }
    }

    public final void f() {
        if (this.k.length() > 0) {
            long j = this.i;
            int i = h5h.c;
            int i2 = (int) (j & 4294967295L);
            long jM = z6e.M(d(1), i2, this.a);
            int i3 = (int) (jM >> 32);
            g9j g9jVarG = jz1.G(jM);
            if (i3 != i2 || !h5h.d(this.i)) {
                this.i = ual.c(i3, i3);
            }
            if (g9jVarG != null) {
                this.j = g9jVarG;
            }
        }
    }

    public final void g() {
        this.f.a = Float.NaN;
        String str = this.k;
        if (str.length() > 0) {
            long j = this.i;
            int i = h5h.c;
            int i2 = (int) (j & 4294967295L);
            long jM = z6e.M(c6e.c0(i2, str), i2, this.a);
            int i3 = (int) (jM >> 32);
            g9j g9jVarG = jz1.G(jM);
            if (i3 != i2 || !h5h.d(this.i)) {
                this.i = ual.c(i3, i3);
            }
            if (g9jVarG != null) {
                this.j = g9jVarG;
            }
        }
    }

    public final void h() {
        this.f.a = Float.NaN;
        String str = this.k;
        if (str.length() > 0) {
            long j = this.i;
            int i = (int) (4294967295L & j);
            int iN = h7e.N(str, h5h.f(j));
            if (iN == h5h.f(this.i) && iN != str.length()) {
                iN = h7e.N(str, iN + 1);
            }
            long jM = z6e.M(iN, i, this.a);
            int i2 = (int) (jM >> 32);
            g9j g9jVarG = jz1.G(jM);
            if (i2 != i || !h5h.d(this.i)) {
                this.i = ual.c(i2, i2);
            }
            if (g9jVarG != null) {
                this.j = g9jVarG;
            }
        }
    }

    public final void i() {
        int length;
        this.f.a = Float.NaN;
        String str = this.k;
        if (str.length() > 0) {
            long j = this.i;
            int i = h5h.c;
            int i2 = (int) (j & 4294967295L);
            u4h u4hVar = this.b;
            if (u4hVar != null) {
                int i3 = i2;
                while (true) {
                    r0h r0hVar = this.g;
                    if (i3 < r0hVar.u.length()) {
                        int length2 = str.length() - 1;
                        if (i3 <= length2) {
                            length2 = i3;
                        }
                        long jM = u4hVar.m(length2);
                        int i4 = h5h.c;
                        int i5 = (int) (jM & 4294967295L);
                        if (i5 > i3) {
                            length = i5;
                            break;
                        }
                        i3++;
                    } else {
                        length = r0hVar.u.length();
                        break;
                    }
                }
            } else {
                length = str.length();
            }
            long jM2 = z6e.M(length, i2, this.a);
            int i6 = (int) (jM2 >> 32);
            g9j g9jVarG = jz1.G(jM2);
            if (i6 != i2 || !h5h.d(this.i)) {
                this.i = ual.c(i6, i6);
            }
            if (g9jVarG != null) {
                this.j = g9jVarG;
            }
        }
    }

    public final void j() {
        this.f.a = Float.NaN;
        String str = this.k;
        if (str.length() > 0) {
            long j = this.i;
            int i = h5h.c;
            int i2 = (int) (j & 4294967295L);
            long jM = z6e.M(c6e.d0(i2, str), i2, this.a);
            int i3 = (int) (jM >> 32);
            g9j g9jVarG = jz1.G(jM);
            if (i3 != i2 || !h5h.d(this.i)) {
                this.i = ual.c(i3, i3);
            }
            if (g9jVarG != null) {
                this.j = g9jVarG;
            }
        }
    }

    public final void k() {
        this.f.a = Float.NaN;
        String str = this.k;
        if (str.length() > 0) {
            long j = this.i;
            int i = (int) (4294967295L & j);
            int iO = h7e.O(str, h5h.g(j));
            if (iO == h5h.g(this.i) && iO != 0) {
                iO = h7e.O(str, iO - 1);
            }
            long jM = z6e.M(iO, i, this.a);
            int i2 = (int) (jM >> 32);
            g9j g9jVarG = jz1.G(jM);
            if (i2 != i || !h5h.d(this.i)) {
                this.i = ual.c(i2, i2);
            }
            if (g9jVarG != null) {
                this.j = g9jVarG;
            }
        }
    }

    public final void l() {
        this.f.a = Float.NaN;
        String str = this.k;
        if (str.length() > 0) {
            long j = this.i;
            int i = h5h.c;
            int i2 = (int) (j & 4294967295L);
            int i3 = 0;
            u4h u4hVar = this.b;
            if (u4hVar != null) {
                for (int i4 = i2; i4 > 0; i4--) {
                    int length = str.length() - 1;
                    if (i4 <= length) {
                        length = i4;
                    }
                    long jM = u4hVar.m(length);
                    int i5 = h5h.c;
                    int i6 = (int) (jM >> 32);
                    if (i6 < i4) {
                        i3 = i6;
                        break;
                    }
                }
            }
            long jM2 = z6e.M(i3, i2, this.a);
            int i7 = (int) (jM2 >> 32);
            g9j g9jVarG = jz1.G(jM2);
            if (i7 != i2 || !h5h.d(this.i)) {
                this.i = ual.c(i7, i7);
            }
            if (g9jVarG != null) {
                this.j = g9jVarG;
            }
        }
    }

    public final void m() {
        this.f.a = Float.NaN;
        String str = this.k;
        if (str.length() > 0) {
            long j = this.i;
            int i = h5h.c;
            int i2 = (int) (j & 4294967295L);
            long jM = z6e.M(str.length(), i2, this.a);
            int i3 = (int) (jM >> 32);
            g9j g9jVarG = jz1.G(jM);
            if (i3 != i2 || !h5h.d(this.i)) {
                this.i = ual.c(i3, i3);
            }
            if (g9jVarG != null) {
                this.j = g9jVarG;
            }
        }
    }

    public final void n() {
        this.f.a = Float.NaN;
        if (this.k.length() > 0) {
            long j = this.i;
            int i = h5h.c;
            int i2 = (int) (j & 4294967295L);
            long jM = z6e.M(0, i2, this.a);
            int i3 = (int) (jM >> 32);
            g9j g9jVarG = jz1.G(jM);
            if (i3 != i2 || !h5h.d(this.i)) {
                this.i = ual.c(i3, i3);
            }
            if (g9jVarG != null) {
                this.j = g9jVarG;
            }
        }
    }

    public final void o() {
        int length;
        this.f.a = Float.NaN;
        String str = this.k;
        if (str.length() > 0) {
            long j = this.i;
            int i = h5h.c;
            int i2 = (int) (4294967295L & j);
            u4h u4hVar = this.b;
            if (u4hVar != null) {
                q1a q1aVar = u4hVar.b;
                length = q1aVar.c(q1aVar.d(h5h.f(j)), true);
            } else {
                length = str.length();
            }
            long jM = z6e.M(length, i2, this.a);
            int i3 = (int) (jM >> 32);
            g9j g9jVarG = jz1.G(jM);
            if (i3 != i2 || !h5h.d(this.i)) {
                this.i = ual.c(i3, i3);
            }
            if (g9jVarG != null) {
                this.j = g9jVarG;
            }
        }
    }

    public final void p() {
        int iJ;
        this.f.a = Float.NaN;
        if (this.k.length() > 0) {
            long j = this.i;
            int i = h5h.c;
            int i2 = (int) (4294967295L & j);
            u4h u4hVar = this.b;
            if (u4hVar != null) {
                iJ = u4hVar.j(u4hVar.b.d(h5h.g(j)));
            } else {
                iJ = 0;
            }
            long jM = z6e.M(iJ, i2, this.a);
            int i3 = (int) (jM >> 32);
            g9j g9jVarG = jz1.G(jM);
            if (i3 != i2 || !h5h.d(this.i)) {
                this.i = ual.c(i3, i3);
            }
            if (g9jVarG != null) {
                this.j = g9jVarG;
            }
        }
    }

    public final void q() {
        u4h u4hVar = this.b;
        int iC = u4hVar != null ? c(u4hVar, -1) : Integer.MIN_VALUE;
        if (iC == Integer.MIN_VALUE) {
            this.f.a = Float.NaN;
        }
        if (this.k.length() > 0) {
            long j = this.i;
            int i = h5h.c;
            int i2 = (int) (j & 4294967295L);
            if (iC < 0) {
                iC = 0;
            }
            long jM = z6e.M(iC, i2, this.a);
            int i3 = (int) (jM >> 32);
            g9j g9jVarG = jz1.G(jM);
            if (i3 != i2 || !h5h.d(this.i)) {
                this.i = ual.c(i3, i3);
            }
            if (g9jVarG != null) {
                this.j = g9jVarG;
            }
        }
    }

    public final void r() {
        if (this.k.length() > 0) {
            long j = this.i;
            int i = h5h.c;
            int i2 = (int) (j & 4294967295L);
            long jM = z6e.M(d(-1), i2, this.a);
            int i3 = (int) (jM >> 32);
            g9j g9jVarG = jz1.G(jM);
            if (i3 != i2 || !h5h.d(this.i)) {
                this.i = ual.c(i3, i3);
            }
            if (g9jVarG != null) {
                this.j = g9jVarG;
            }
        }
    }

    public final void s() {
        if (this.k.length() > 0) {
            long j = this.g.v;
            int i = h5h.c;
            this.i = ual.c((int) (j >> 32), (int) (this.i & 4294967295L));
        }
    }
}
