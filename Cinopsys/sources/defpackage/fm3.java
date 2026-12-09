package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fm3 {
    public final gm3 a;
    public double c;
    public double i;
    public double j;
    public double b = 1.0d;
    public final double[] d = new double[3];
    public final double[] e = new double[3];
    public final double[] f = new double[3];
    public final double[] g = new double[3];
    public int h = -1;
    public double k = 1.0d;

    public fm3(gm3 gm3Var) {
        this.a = gm3Var;
    }

    public static double b(double d) {
        if (d > 3.2d || d < -3.2d) {
            return 0.0d;
        }
        return Math.exp(-(d * d));
    }

    public static double c(double d, double d2, double d3) {
        double dS = zsk.s(((d - d2) + 0.012000000104308128d) / 0.024000000208616257d, 0.0d, 1.0d);
        double d4 = (3.0d - (dS * 2.0d)) * dS * dS;
        double dS2 = zsk.s(((d - d3) + 0.012000000104308128d) / 0.024000000208616257d, 0.0d, 1.0d);
        return (1.0d - ((3.0d - (2.0d * dS2)) * (dS2 * dS2))) * d4;
    }

    public final void a(double d, double d2, double d3) {
        double d4 = 1000.0d;
        double d5 = 1000.0d;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 12; i3++) {
            float[] fArr = hm3.a;
            int i4 = i3 * 3;
            double d6 = ((double) fArr[i4 + 2]) - ((((double) fArr[i4 + 1]) * d2) + (((double) fArr[i4]) * d));
            if (d6 < d5) {
                i2 = i;
                d4 = d5;
                i = i3;
                d5 = d6;
            } else if (d6 < d4) {
                i2 = i3;
                d4 = d6;
            }
        }
        double[] dArr = this.d;
        int i5 = i;
        d(i5, d, d2, d3, dArr, true);
        float[] fArr2 = hm3.a;
        int i6 = i5 * 3;
        int i7 = i2 * 3;
        double d7 = fArr2[i6] - fArr2[i7];
        double d8 = fArr2[i6 + 1] - fArr2[i7 + 1];
        double dMax = ((d4 - d5) / Math.max(Math.sqrt((d8 * d8) + (d7 * d7)), 0.001d)) * d3;
        if (dMax < 0.5d) {
            double[] dArr2 = this.e;
            d(i2, d, d2, d3, dArr2, true);
            for (int i8 = 0; i8 < 3; i8++) {
                double d9 = dArr[i8];
                dArr[i8] = ((0.5d - dMax) * (dArr2[i8] - d9)) + d9;
            }
        }
    }

    public final void d(int i, double d, double d2, double d3, double[] dArr, boolean z) {
        float[] fArr = hm3.a;
        int i2 = i * 3;
        double d4 = fArr[i2];
        double d5 = fArr[i2 + 1];
        double d6 = i < 3 ? 0.3f : 0.2f;
        double d7 = (this.c * 0.2199999988079071d) + (d4 * 0.2199999988079071d) + d;
        double d8 = (0.2199999988079071d * d5) + d2;
        double d9 = 0.0d;
        double d10 = (i < 3 || !z) ? 0.0d : d4 * 0.07999999821186066d;
        if (i >= 3 && z) {
            d9 = d5 * 0.07999999821186066d;
        }
        double d11 = d9;
        this.h = -1;
        e(d7 - d10, d8 - d11, d4, d5, d, d2, d6, d3);
        double[] dArr2 = this.f;
        double d12 = dArr2[0];
        e(d7, d8, d4, d5, d, d2, d6, d3);
        double d13 = dArr2[1];
        e(d7 + d10, d8 + d11, d4, d5, d, d2, d6, d3);
        double d14 = dArr2[2];
        double dS = zsk.s(((0.1d * d14) + ((d13 * 0.6d) + (0.3d * d12))) / 0.5d, 0.0d, 1.0d);
        double d15 = 1.0d - ((3.0d - (dS * 2.0d)) * (dS * dS));
        g((d * 0.30000001192092896d) + (d4 * 1.350000023841858d), ((d2 * 0.30000001192092896d) + (d5 * 1.350000023841858d)) - d6);
        this.a.a(this.i, this.j, this.k, dArr);
        double d16 = this.k;
        double d17 = 1.0d - d16;
        double d18 = (0.9300000071525574d * d17 * d17 * d17 * d17 * d17) + 0.07000000029802322d;
        double d19 = 2.0d * d16;
        double d20 = this.i * d19;
        double d21 = d19 * this.j;
        double dC = ((c(d20, -0.66d, -0.54d) * 0.6d * c(d21, -0.85d, 0.05d)) + (c(d20, 0.3d, 0.5d) * c(d21, -0.8d, 0.15d))) * 14.0d;
        double d22 = 1.0d - d18;
        dArr[0] = ((dArr[0] + dC) * d18) + (((0.012d * d15) + (d12 * 0.7599999904632568d)) * d22);
        dArr[1] = ((dArr[1] + dC) * d18) + (((0.03d * d15) + (d13 * 0.9100000262260437d)) * d22);
        dArr[2] = ((dArr[2] + dC) * d18) + (((d15 * 0.085d) + d14) * d22);
    }

    public final void e(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8) {
        int i;
        double d9 = 1000.0d;
        double d10 = 1000.0d;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < 7; i4++) {
            float[] fArr = hm3.b;
            int i5 = i4 * 3;
            double d11 = ((double) fArr[i5 + 2]) - ((((double) fArr[i5 + 1]) * d2) + (((double) fArr[i5]) * d));
            if (d11 < d10) {
                d9 = d10;
                i3 = i2;
                d10 = d11;
                i2 = i4;
            } else if (d11 < d9) {
                i3 = i4;
                d9 = d11;
            }
        }
        float[] fArr2 = hm3.b;
        int i6 = i2 * 3;
        int i7 = i3 * 3;
        double d12 = fArr2[i6] - fArr2[i7];
        double d13 = fArr2[i6 + 1] - fArr2[i7 + 1];
        double dMax = ((d9 - d10) / Math.max(Math.sqrt((d13 * d13) + (d12 * d12)), 0.001d)) * d8;
        double[] dArr = this.f;
        if (dMax >= 0.5d) {
            if (i2 != this.h) {
                i = i2;
                f(i, d3, d4, d5, d6, d7, dArr);
            } else {
                i = i2;
            }
            this.h = i;
            return;
        }
        f(i2, d3, d4, d5, d6, d7, dArr);
        double[] dArr2 = this.g;
        f(i3, d3, d4, d5, d6, d7, dArr2);
        for (int i8 = 0; i8 < 3; i8++) {
            double d14 = dArr[i8];
            dArr[i8] = ((0.5d - dMax) * (dArr2[i8] - d14)) + d14;
        }
        this.h = -1;
    }

    public final void f(int i, double d, double d2, double d3, double d4, double d5, double[] dArr) {
        float[] fArr = hm3.b;
        int i2 = i * 3;
        g((d3 * 0.30000001192092896d) + ((d * 0.699999988079071d) - ((double) (fArr[i2] * 1.1f))), ((d4 * 0.30000001192092896d) + ((0.699999988079071d * d2) - ((double) (fArr[i2 + 1] * 1.1f)))) - d5);
        this.a.a(this.i, this.j, this.k, dArr);
        double d6 = 2.0d * this.k * this.i;
        double dB = 1.0d - (b((0.2d + d6) / 0.15d) * 0.55d);
        double dB2 = (b((d6 + 0.64d) / 0.1d) * 0.55d) + (b((d6 - 0.5d) / 0.17d) * 0.9d);
        for (int i3 = 0; i3 < 3; i3++) {
            dArr[i3] = (dArr[i3] * dB) + dB2;
        }
    }

    public final void g(double d, double d2) {
        double dSqrt = Math.sqrt((d2 * d2) + (d * d) + 1.0d);
        double d3 = this.b;
        double d4 = this.c;
        double d5 = (d4 / dSqrt) + ((d / dSqrt) * d3);
        double dMax = Math.max(0.02d, (d3 / dSqrt) + (((-d) / dSqrt) * d4));
        double d6 = d2 / dSqrt;
        double dSqrt2 = Math.sqrt((dMax * dMax) + (d6 * d6) + (d5 * d5));
        this.i = d5 / dSqrt2;
        this.j = d6 / dSqrt2;
        this.k = dMax / dSqrt2;
    }
}
