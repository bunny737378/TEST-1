package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class kh3 extends h3b {
    public final boolean A;
    public tah C;
    public boolean D;
    public dm2 F;
    public h3b G;
    public final long H;
    public final h3b x;
    public final u73 y;
    public final long z;
    public final c4b B = new c4b(0);
    public float E = 1.0f;

    /* JADX WARN: Code duplicated, block: B:19:0x0043  */
    /* JADX WARN: Code duplicated, block: B:22:0x007e  */
    public kh3(h3b h3bVar, h3b h3bVar2, u73 u73Var, long j, boolean z, boolean z2) {
        this.x = h3bVar2;
        this.y = u73Var;
        this.z = j;
        this.A = z;
        this.G = h3bVar;
        long jH = h3bVar != null ? h3bVar.h() : 0L;
        long jH2 = h3bVar2 != null ? h3bVar2.h() : 0L;
        boolean z3 = jH != 9205357640488583168L;
        boolean z4 = jH2 != 9205357640488583168L;
        if (z2) {
            if (z4) {
                jH = jH2;
            } else if (!z3) {
                if (z3) {
                    jH = 9205357640488583168L;
                } else {
                    jH = 9205357640488583168L;
                }
            }
        } else if (z3 || !z4) {
            jH = 9205357640488583168L;
        } else {
            jH = (((long) Float.floatToRawIntBits(Math.max(Float.intBitsToFloat((int) (jH & 4294967295L)), Float.intBitsToFloat((int) (jH2 & 4294967295L))))) & 4294967295L) | (((long) Float.floatToRawIntBits(Math.max(Float.intBitsToFloat((int) (jH >> 32)), Float.intBitsToFloat((int) (jH2 >> 32))))) << 32);
        }
        this.H = jH;
    }

    @Override // defpackage.h3b
    public final boolean b(float f) {
        this.E = f;
        return true;
    }

    @Override // defpackage.h3b
    public final boolean c(dm2 dm2Var) {
        this.F = dm2Var;
        return true;
    }

    @Override // defpackage.h3b
    public final long h() {
        return this.H;
    }

    @Override // defpackage.h3b
    public final void i(ei7 ei7Var) {
        boolean z = this.D;
        h3b h3bVar = this.x;
        if (z) {
            j(ei7Var, h3bVar, this.E);
            return;
        }
        tah tahVar = this.C;
        if (tahVar == null) {
            tahVar = new tah(yr9.a());
            this.C = tahVar;
        }
        float fD = uk4.d(tah.a(tahVar.q)) / uk4.d(this.z);
        float fT = zsk.t(fD, 0.0f, 1.0f);
        float f = this.E;
        float f2 = fT * f;
        if (this.A) {
            f -= f2;
        }
        this.D = fD >= 1.0f;
        j(ei7Var, this.G, f);
        j(ei7Var, h3bVar, f2);
        if (this.D) {
            this.G = null;
        } else {
            c4b c4bVar = this.B;
            c4bVar.i(c4bVar.h() + 1);
        }
    }

    public final void j(ei7 ei7Var, h3b h3bVar, float f) {
        oy1 oy1Var = ei7Var.q;
        if (h3bVar == null || f <= 0.0f) {
            return;
        }
        long jI = oy1Var.i();
        long jH = h3bVar.h();
        long jX = (jH == 9205357640488583168L || ysf.c(jH) || jI == 9205357640488583168L || ysf.c(jI)) ? jI : rn3.X(jH, this.y.b(jH, jI));
        if (jI == 9205357640488583168L || ysf.c(jI)) {
            h3bVar.g(ei7Var, jX, f, this.F);
            return;
        }
        long j = jX;
        float fIntBitsToFloat = (Float.intBitsToFloat((int) (jI >> 32)) - Float.intBitsToFloat((int) (j >> 32))) / 2.0f;
        float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (jI & 4294967295L)) - Float.intBitsToFloat((int) (4294967295L & j))) / 2.0f;
        ((p26) oy1Var.t.t).r(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat, fIntBitsToFloat2);
        try {
            h3bVar.g(ei7Var, j, f, this.F);
        } finally {
            float f2 = -fIntBitsToFloat;
            float f3 = -fIntBitsToFloat2;
            ((p26) oy1Var.t.t).r(f2, f3, f2, f3);
        }
    }
}
