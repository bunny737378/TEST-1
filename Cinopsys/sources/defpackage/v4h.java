package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class v4h {
    public final u4h a;
    public dh7 b = null;
    public dh7 c;

    public v4h(u4h u4hVar, dh7 dh7Var) {
        this.a = u4hVar;
        this.c = dh7Var;
    }

    public final long a(long j) {
        b1d b1dVarW;
        dh7 dh7Var = this.b;
        b1d b1dVar = b1d.e;
        if (dh7Var != null) {
            if (dh7Var.w()) {
                dh7 dh7Var2 = this.c;
                b1dVarW = dh7Var2 != null ? dh7Var2.W(dh7Var, true) : null;
            } else {
                b1dVarW = b1dVar;
            }
            if (b1dVarW != null) {
                b1dVar = b1dVarW;
            }
        }
        int i = (int) (j >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat(i);
        float fIntBitsToFloat2 = b1dVar.a;
        if (fIntBitsToFloat >= fIntBitsToFloat2) {
            float fIntBitsToFloat3 = Float.intBitsToFloat(i);
            fIntBitsToFloat2 = b1dVar.c;
            if (fIntBitsToFloat3 <= fIntBitsToFloat2) {
                fIntBitsToFloat2 = Float.intBitsToFloat(i);
            }
        }
        int i2 = (int) (j & 4294967295L);
        float fIntBitsToFloat4 = Float.intBitsToFloat(i2);
        float fIntBitsToFloat5 = b1dVar.b;
        if (fIntBitsToFloat4 >= fIntBitsToFloat5) {
            float fIntBitsToFloat6 = Float.intBitsToFloat(i2);
            fIntBitsToFloat5 = b1dVar.d;
            if (fIntBitsToFloat6 <= fIntBitsToFloat5) {
                fIntBitsToFloat5 = Float.intBitsToFloat(i2);
            }
        }
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat5)) & 4294967295L);
    }

    public final int b(long j, boolean z) {
        if (z) {
            j = a(j);
        }
        return this.a.b.g(d(j));
    }

    public final boolean c(long j) {
        long jD = d(a(j));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (4294967295L & jD));
        u4h u4hVar = this.a;
        int iE = u4hVar.b.e(fIntBitsToFloat);
        int i = (int) (jD >> 32);
        return Float.intBitsToFloat(i) >= u4hVar.h(iE) && Float.intBitsToFloat(i) <= u4hVar.i(iE);
    }

    public final long d(long j) {
        dh7 dh7Var;
        dh7 dh7Var2 = this.b;
        if (dh7Var2 != null) {
            if (!dh7Var2.w()) {
                dh7Var2 = null;
            }
            if (dh7Var2 != null && (dh7Var = this.c) != null) {
                dh7 dh7Var3 = dh7Var.w() ? dh7Var : null;
                if (dh7Var3 != null) {
                    return dh7Var2.S(dh7Var3, j);
                }
            }
        }
        return j;
    }

    public final long e(long j) {
        dh7 dh7Var;
        dh7 dh7Var2 = this.b;
        if (dh7Var2 != null) {
            if (!dh7Var2.w()) {
                dh7Var2 = null;
            }
            if (dh7Var2 != null && (dh7Var = this.c) != null) {
                dh7 dh7Var3 = dh7Var.w() ? dh7Var : null;
                if (dh7Var3 != null) {
                    return dh7Var3.S(dh7Var2, j);
                }
            }
        }
        return j;
    }
}
