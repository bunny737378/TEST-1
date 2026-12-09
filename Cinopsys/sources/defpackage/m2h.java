package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class m2h {
    public final b40 a;
    public final long b;
    public final u4h c;
    public final ana d;
    public final g5h e;
    public long f;
    public final b40 g;
    public final c4h h;
    public final v4h i;

    public m2h(c4h c4hVar, ana anaVar, v4h v4hVar, g5h g5hVar) {
        b40 b40Var = c4hVar.a;
        long j = c4hVar.b;
        u4h u4hVar = v4hVar != null ? v4hVar.a : null;
        this.a = b40Var;
        this.b = j;
        this.c = u4hVar;
        this.d = anaVar;
        this.e = g5hVar;
        this.f = j;
        this.g = b40Var;
        this.h = c4hVar;
        this.i = v4hVar;
    }

    public final List a(gt5 gt5Var) {
        if (!h5h.d(this.f)) {
            return bn1.O(new dv2("", 0), new bce(h5h.g(this.f), h5h.g(this.f)));
        }
        gm4 gm4Var = (gm4) gt5Var.j(this);
        if (gm4Var != null) {
            return bn1.N(gm4Var);
        }
        return null;
    }

    public final Integer b() {
        u4h u4hVar = this.c;
        if (u4hVar == null) {
            return null;
        }
        q1a q1aVar = u4hVar.b;
        int iF = h5h.f(this.f);
        ana anaVar = this.d;
        return Integer.valueOf(anaVar.a(q1aVar.c(q1aVar.d(anaVar.g(iF)), true)));
    }

    public final Integer c() {
        u4h u4hVar = this.c;
        if (u4hVar == null) {
            return null;
        }
        int iG = h5h.g(this.f);
        ana anaVar = this.d;
        return Integer.valueOf(anaVar.a(u4hVar.j(u4hVar.b.d(anaVar.g(iG)))));
    }

    public final Integer d() {
        int length;
        u4h u4hVar = this.c;
        if (u4hVar == null) {
            return null;
        }
        int iR = r();
        while (true) {
            b40 b40Var = this.a;
            if (iR < b40Var.t.length()) {
                int length2 = this.g.t.length() - 1;
                if (iR <= length2) {
                    length2 = iR;
                }
                long jM = u4hVar.m(length2);
                int i = h5h.c;
                int i2 = (int) (jM & 4294967295L);
                if (i2 > iR) {
                    length = this.d.a(i2);
                    break;
                }
                iR++;
            } else {
                length = b40Var.t.length();
                break;
            }
        }
        return Integer.valueOf(length);
    }

    public final Integer e() {
        int iA;
        u4h u4hVar = this.c;
        if (u4hVar == null) {
            return null;
        }
        for (int iR = r(); iR > 0; iR--) {
            int length = this.g.t.length() - 1;
            if (iR <= length) {
                length = iR;
            }
            long jM = u4hVar.m(length);
            int i = h5h.c;
            int i2 = (int) (jM >> 32);
            if (i2 < iR) {
                iA = this.d.a(i2);
                return Integer.valueOf(iA);
            }
        }
        iA = 0;
        return Integer.valueOf(iA);
    }

    public final boolean f() {
        u4h u4hVar = this.c;
        return (u4hVar != null ? u4hVar.k(r()) : null) != xad.t;
    }

    public final int g(u4h u4hVar, int i) {
        int iR = r();
        g5h g5hVar = this.e;
        if (g5hVar.a == null) {
            g5hVar.a = Float.valueOf(u4hVar.c(iR).a);
        }
        q1a q1aVar = u4hVar.b;
        int iD = q1aVar.d(iR) + i;
        if (iD < 0) {
            return 0;
        }
        if (iD >= q1aVar.f) {
            return this.g.t.length();
        }
        float fB = q1aVar.b(iD) - 1.0f;
        Float f = g5hVar.a;
        f.getClass();
        float fFloatValue = f.floatValue();
        if ((f() && fFloatValue >= u4hVar.i(iD)) || (!f() && fFloatValue <= u4hVar.h(iD))) {
            return q1aVar.c(iD, true);
        }
        return this.d.a(q1aVar.g((((long) Float.floatToRawIntBits(f.floatValue())) << 32) | (((long) Float.floatToRawIntBits(fB)) & 4294967295L)));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    public final int h(v4h v4hVar, int i) {
        b1d b1dVarW;
        dh7 dh7Var = v4hVar.b;
        u4h u4hVar = v4hVar.a;
        if (dh7Var == null) {
            b1dVarW = b1d.e;
        } else {
            dh7 dh7Var2 = v4hVar.c;
            b1dVarW = dh7Var2 != null ? dh7Var2.W(dh7Var, true) : null;
            if (b1dVarW == null) {
                b1dVarW = b1d.e;
            }
        }
        long j = this.h.b;
        int i2 = h5h.c;
        ana anaVar = this.d;
        b1d b1dVarC = u4hVar.c(anaVar.g((int) (j & 4294967295L)));
        return anaVar.a(u4hVar.b.g((((long) Float.floatToRawIntBits(b1dVarC.a)) << 32) | (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (b1dVarW.f() & 4294967295L)) * i) + b1dVarC.b)) & 4294967295L)));
    }

    public final void i() {
        g5h g5hVar = this.e;
        g5hVar.a = null;
        b40 b40Var = this.g;
        if (b40Var.t.length() > 0) {
            if (f()) {
                k();
                return;
            }
            g5hVar.a = null;
            if (b40Var.t.length() > 0) {
                String str = b40Var.t;
                long j = this.f;
                int i = h5h.c;
                int iC0 = c6e.c0((int) (j & 4294967295L), str);
                if (iC0 != -1) {
                    q(iC0, iC0);
                }
            }
        }
    }

    public final void j() {
        this.e.a = null;
        b40 b40Var = this.g;
        String str = b40Var.t;
        String str2 = b40Var.t;
        if (str.length() > 0) {
            int iN = h7e.N(str2, h5h.f(this.f));
            if (iN == h5h.f(this.f) && iN != str2.length()) {
                iN = h7e.N(str2, iN + 1);
            }
            q(iN, iN);
        }
    }

    public final void k() {
        this.e.a = null;
        b40 b40Var = this.g;
        if (b40Var.t.length() > 0) {
            String str = b40Var.t;
            long j = this.f;
            int i = h5h.c;
            int iD0 = c6e.d0((int) (j & 4294967295L), str);
            if (iD0 != -1) {
                q(iD0, iD0);
            }
        }
    }

    public final void l() {
        this.e.a = null;
        b40 b40Var = this.g;
        String str = b40Var.t;
        String str2 = b40Var.t;
        if (str.length() > 0) {
            int iO = h7e.O(str2, h5h.g(this.f));
            if (iO == h5h.g(this.f) && iO != 0) {
                iO = h7e.O(str2, iO - 1);
            }
            q(iO, iO);
        }
    }

    public final void m() {
        g5h g5hVar = this.e;
        g5hVar.a = null;
        b40 b40Var = this.g;
        if (b40Var.t.length() > 0) {
            if (!f()) {
                k();
                return;
            }
            g5hVar.a = null;
            if (b40Var.t.length() > 0) {
                String str = b40Var.t;
                long j = this.f;
                int i = h5h.c;
                int iC0 = c6e.c0((int) (j & 4294967295L), str);
                if (iC0 != -1) {
                    q(iC0, iC0);
                }
            }
        }
    }

    public final void n() {
        Integer numB;
        this.e.a = null;
        if (this.g.t.length() <= 0 || (numB = b()) == null) {
            return;
        }
        int iIntValue = numB.intValue();
        q(iIntValue, iIntValue);
    }

    public final void o() {
        Integer numC;
        this.e.a = null;
        if (this.g.t.length() <= 0 || (numC = c()) == null) {
            return;
        }
        int iIntValue = numC.intValue();
        q(iIntValue, iIntValue);
    }

    public final void p() {
        if (this.g.t.length() > 0) {
            int i = h5h.c;
            this.f = ual.c((int) (this.b >> 32), (int) (this.f & 4294967295L));
        }
    }

    public final void q(int i, int i2) {
        this.f = ual.c(i, i2);
    }

    public final int r() {
        long j = this.f;
        int i = h5h.c;
        return this.d.g((int) (j & 4294967295L));
    }
}
