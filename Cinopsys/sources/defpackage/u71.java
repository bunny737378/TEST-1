package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class u71 {
    public final boolean a;
    public final double b;
    public final v71 c;
    public final v71 d;
    public final v71 e;
    public final v71 f;
    public final double g;
    public final double h;
    public final double i;
    public final double j;
    public final double k;
    public final double[] l;
    public final double m;
    public final double n;
    public final double o;
    public final double p;
    public final double[] q;
    public final fm3 r;
    public double s;
    public double t;
    public double u;
    public double v;
    public double w;
    public double x;

    public u71(w81 w81Var, int i, boolean z, double d, boolean z2, double d2) {
        double d3;
        fm3 fm3Var;
        w81Var.getClass();
        this.a = z;
        this.b = d;
        ea1 ea1VarB = ga1.b(w81Var);
        this.c = new v71(ea1VarB.a);
        this.d = new v71(ea1VarB.b);
        this.e = new v71(ea1VarB.c);
        this.f = new v71(ea1VarB.d);
        this.g = ea1VarB.e;
        this.h = ea1VarB.f;
        double d4 = (((double) i) / 2.0d) * 0.9700000286102295d;
        this.i = d4;
        this.j = ((float) i) >= 120.0f * ((float) d2) ? 0.9f : 0.6f;
        this.k = 0.8999999761581421d * d2;
        ArrayList arrayList = new ArrayList();
        ga1.a(arrayList, 0.0d, 0.06d, 1.6d, 0.0d);
        ga1.a(arrayList, 0.06d, 0.24d, 0.5d, 0.0d);
        ga1.a(arrayList, 0.24d, 0.62d, 0.42d, 1.0d);
        int iMin = Math.min(7, (int) Math.floor((((double) ((float) d4)) * 0.06719999849796296d) / 4.0d));
        double dMax = 0.28d / ((double) Math.max(iMin, 1));
        byte b = 2;
        if (iMin < 2) {
            ga1.a(arrayList, 0.62d, 0.9d, 0.7d, 0.0d);
        } else {
            int i2 = 0;
            while (i2 < iMin) {
                double d5 = (((double) i2) * dMax) + 0.62d;
                double d6 = (0.6d * dMax) + d5;
                ga1.a(arrayList, d5, d6, 1.0d, 0.0d);
                i2++;
                ga1.a(arrayList, d6, (((double) i2) * dMax) + 0.62d, 0.4d, 2.0d);
            }
        }
        ga1.a(arrayList, 0.9d, 1.0d, 1.4d, 0.0d);
        this.l = ql2.u1(arrayList);
        double dCos = Math.cos(this.b);
        this.m = dCos;
        double dSin = Math.sin(this.b);
        this.n = dSin;
        this.o = Math.max(0.8d / this.i, 0.006d);
        if (z2) {
            float[] fArr = w71.a;
            d3 = -0.3249196962329063d;
        } else {
            float[] fArr2 = w71.a;
            d3 = 0.7265425280053609d;
        }
        this.p = d3;
        this.q = new double[3];
        if (z2 || this.c.a != 3) {
            fm3Var = null;
        } else {
            fm3Var = new fm3(new cc(this, b));
            fm3Var.b = dCos;
            fm3Var.c = dSin;
        }
        this.r = fm3Var;
    }

    public static double b(double d, double d2) {
        double d3 = ((d2 * 12.0d) + d) % 12.0d;
        return 0.6d - (Math.max(-1.0d, Math.min(Math.min(d3 - 3.0d, 9.0d - d3), 1.0d)) * 0.34d);
    }

    public final void a(double d, double d2, double d3) {
        double dMax = Math.max(0.0d, d3) * 2.0d;
        double d4 = dMax * d;
        double d5 = dMax * d2;
        double d6 = (dMax * d3) - 1.0d;
        double d7 = -d5;
        double dG = w71.g(-0.35d, 0.85d, d7);
        double d8 = (d7 - 0.1d) * 6.5d;
        double dExp = Math.exp(-(d8 * d8)) * w71.g(-0.3d, 0.5d, d6);
        double[] dArr = w71.i;
        double dG2 = ((w71.g(0.87d, 0.975d, (dArr[5] * d6) + (dArr[4] * d5) + (dArr[3] * d4)) * 1.4d) + (w71.g(0.87d, 0.975d, (dArr[2] * d6) + (dArr[1] * d5) + (dArr[0] * d4)) * 3.2d)) * this.j;
        double[] dArr2 = w71.j;
        double d9 = (((d6 * dArr2[2]) + ((d5 * dArr2[1]) + (d4 * dArr2[0]))) - 0.04d) / 0.12d;
        double dExp2 = Math.exp(-(d9 * d9)) * 1.1d * w71.g(0.3d, 0.9d, d6);
        this.v = (0.75d * dExp) + (0.47d * dG) + 0.03d + dG2 + dExp2;
        this.w = (0.72d * dExp) + (0.44199999999999995d * dG) + 0.028d + dG2 + dExp2;
        this.x = (dExp * 0.66d) + (dG * 0.40399999999999997d) + 0.026d + dG2 + dExp2;
    }

    public final void c(double d, double d2, double d3, double[] dArr, double d4) {
        a(d, d2, d3);
        double dMax = 1.0d - Math.max(0.0d, d3);
        double d5 = dMax * dMax * dMax * dMax * dMax;
        double d6 = dArr[0];
        this.s = (this.v + d4) * (((1.0d - d6) * d5) + d6);
        double d7 = dArr[1];
        this.t = (this.w + d4) * (((1.0d - d7) * d5) + d7);
        double d8 = dArr[2];
        this.u = (this.x + d4) * (((1.0d - d8) * d5) + d8);
    }

    public final void d(double d, double d2, double d3) {
        char c;
        double d4;
        double d5;
        byte b;
        double d6;
        double dExp;
        double d7;
        double d8;
        v71 v71Var;
        double d9;
        int i;
        double d10 = -d3;
        float[] fArr = w71.a;
        if (d10 < 0.23999999463558197d) {
            double dS = zsk.s(d10 / 0.23999999463558197d, 0.0d, 0.9999d);
            double[] dArr = this.l;
            d4 = 3.141592653589793d;
            int iD = ul8.D(0, dArr.length - 1, 4);
            if (iD < 0) {
                i = 0;
                break;
            }
            i = 0;
            while (true) {
                if (dS >= dArr[i] && dS < dArr[i + 1]) {
                    break;
                }
                if (i == iD) {
                    i = 0;
                    break;
                }
                i += 4;
            }
            double d11 = dArr[i + 2];
            double d12 = dArr[i];
            double dCos = Math.cos(((dS - d12) * 3.141592653589793d) / (dArr[i + 1] - d12)) * d11;
            d5 = 1.0d;
            double d13 = this.o;
            c = 0;
            int i2 = i;
            b = 1;
            double d14 = -(w71.f(d + d13, d2) - w71.f(d - d13, d2));
            d6 = 0.0d;
            double d15 = -(w71.f(d, d2 + d13) - w71.f(d, d2 - d13));
            double dSqrt = Math.sqrt((d15 * d15) + (d14 * d14));
            if (dSqrt == 0.0d) {
                dSqrt = 1.0d;
            }
            double d16 = -dCos;
            d7 = (d14 * d16) / dSqrt;
            d8 = (d16 * d15) / dSqrt;
            double d17 = dArr[i2 + 3];
            dExp = this.h;
            if (d17 == 1.0d) {
                dExp *= 0.85d;
                v71Var = this.e;
            } else {
                v71Var = d17 == 2.0d ? this.f : this.d;
            }
            d9 = 0.0d;
        } else {
            c = 0;
            d4 = 3.141592653589793d;
            d5 = 1.0d;
            b = 1;
            d6 = 0.0d;
            dExp = (1.0d - (Math.exp((-(d10 - 0.23999999463558197d)) / 0.035d) * 0.3d)) * this.g;
            fm3 fm3Var = this.r;
            if (fm3Var != null) {
                fm3Var.a(d, d2 + 0.07d, this.i);
                double[] dArr2 = fm3Var.d;
                this.s = dArr2[0] * dExp;
                this.t = dArr2[1] * dExp;
                this.u = dArr2[2] * dExp;
                return;
            }
            double d18 = this.p;
            d7 = d * d18;
            d8 = d18 * d2;
            v71Var = this.c;
            d9 = 0.16d;
        }
        double dSqrt2 = Math.sqrt((d8 * d8) + (d7 * d7) + d5);
        double d19 = d7 / dSqrt2;
        double d20 = d8 / dSqrt2;
        double d21 = d5 / dSqrt2;
        double d22 = dExp;
        double d23 = this.m;
        double d24 = this.n;
        double d25 = (d21 * d24) + (d19 * d23);
        double dMax = Math.max(0.02d, (d21 * d23) + ((-d19) * d24));
        double dSqrt3 = Math.sqrt((dMax * dMax) + (d20 * d20) + (d25 * d25));
        double[] dArr3 = v71Var.b;
        byte b2 = v71Var.a;
        if (b2 == 2) {
            double dAtan2 = ((((this.b / d4) * 0.5d) + (Math.atan2(d2, d) / 6.283185307179586d)) + 1.25d) % d5;
            if (dAtan2 != d6 && Math.signum(dAtan2) != d5) {
                dAtan2 += d5;
            }
            double dB = b(d6, dAtan2);
            dArr3 = this.q;
            dArr3[c] = dB;
            dArr3[b] = b(8.0d, dAtan2);
            dArr3[2] = b(4.0d, dAtan2);
        }
        double d26 = d25 / dSqrt3;
        double d27 = d20 / dSqrt3;
        double d28 = dMax / dSqrt3;
        double d29 = v71Var.c;
        if (b2 == b) {
            a(d26, d27, d28);
            double dMax2 = d5 - Math.max(0.0d, d28);
            double d30 = (dMax2 * dMax2 * dMax2 * dMax2 * dMax2 * (d5 - d29)) + d29;
            double[] dArr4 = w71.i;
            double dMax3 = (Math.max(0.0d, (d28 * dArr4[2]) + (d27 * dArr4[1]) + (d26 * dArr4[c])) * 0.95d) + 0.32d;
            double d31 = d5 - d30;
            this.s = (this.v * d30) + (dArr3[c] * dMax3 * d31);
            this.t = (this.w * d30) + (dArr3[1] * dMax3 * d31);
            this.u = (d30 * this.x) + (dArr3[2] * dMax3 * d31);
        } else {
            c(d26, d27, d28, dArr3, d9);
        }
        this.s *= d22;
        this.t *= d22;
        this.u *= d22;
    }
}
