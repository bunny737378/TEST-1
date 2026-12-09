package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hhd {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final float f;
    public final float g;
    public final float h;
    public long i;

    public hhd(long j, long j2, long j3, ub3 ub3Var) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        long jC0 = p7b.c0(j, j2);
        long jC1 = p7b.c0(j3, j2);
        float fU = p7b.U(jC0);
        float fU2 = p7b.U(jC1);
        if (fU <= 0.0f || fU2 <= 0.0f) {
            this.d = kg5.a(0.0f, 0.0f);
            this.e = kg5.a(0.0f, 0.0f);
            this.f = 0.0f;
            this.g = 0.0f;
            this.h = 0.0f;
        } else {
            long jL = p7b.L(fU, jC0);
            this.d = jL;
            long jL2 = p7b.L(fU2, jC1);
            this.e = jL2;
            float f = ub3Var.a;
            this.f = f;
            this.g = ub3Var.b;
            float fM = p7b.M(jL, jL2);
            float fSqrt = (float) Math.sqrt(1.0f - (fM * fM));
            this.h = ((double) fSqrt) > 0.001d ? ((fM + 1.0f) * f) / fSqrt : 0.0f;
        }
        this.i = kg5.a(0.0f, 0.0f);
    }

    public static rh3 b(float f, float f2, long j, long j2, long j3, long j4, long j5, float f3) {
        long jC0 = p7b.c0(j2, j);
        float fU = p7b.U(jC0);
        kg5 kg5Var = null;
        if (fU <= 0.0f) {
            ds.i("Can't get the direction of a 0-length vector");
            return null;
        }
        long jL = p7b.L(fU, jC0);
        long jE0 = p7b.e0(j, p7b.r0(1.0f + f2, p7b.r0(f, jL)));
        long jL2 = p7b.L(2.0f, p7b.e0(j3, j4));
        long jA = kg5.a(c2i.t(p7b.a0(j3), p7b.a0(jL2), f2), c2i.t(p7b.b0(j3), p7b.b0(jL2), f2));
        long jE1 = p7b.e0(j5, p7b.r0(f3, c2i.q(p7b.a0(jA) - p7b.a0(j5), p7b.b0(jA) - p7b.b0(j5))));
        long jC1 = p7b.c0(jE1, j5);
        long jA2 = kg5.a(-p7b.b0(jC1), p7b.a0(jC1));
        long jA3 = kg5.a(-p7b.b0(jA2), p7b.a0(jA2));
        float fM = p7b.M(jL, jA3);
        if (Math.abs(fM) >= 1.0E-4f) {
            float fM2 = p7b.M(p7b.c0(jE1, j2), jA3);
            if (Math.abs(fM) >= Math.abs(fM2) * 1.0E-4f) {
                kg5Var = new kg5(p7b.e0(j2, p7b.r0(fM2 / fM, jL)));
            }
        }
        long j6 = kg5Var != null ? kg5Var.a : j3;
        long jL3 = p7b.L(3.0f, p7b.e0(jE0, p7b.r0(2.0f, j6)));
        return new rh3(new float[]{p7b.a0(jE0), p7b.b0(jE0), p7b.a0(jL3), p7b.b0(jL3), p7b.a0(j6), p7b.b0(j6), p7b.a0(jE1), p7b.b0(jE1)});
    }

    public final float a(float f) {
        float fC = c();
        float f2 = this.g;
        if (f > fC) {
            return f2;
        }
        float f3 = this.h;
        if (f > f3) {
            return ((f - f3) * f2) / (c() - f3);
        }
        return 0.0f;
    }

    public final float c() {
        return (1.0f + this.g) * this.h;
    }
}
