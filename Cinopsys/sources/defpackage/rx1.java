package defpackage;

import android.graphics.Color;

/* JADX INFO: loaded from: classes2.dex */
public final class rx1 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public /* synthetic */ rx1(float f, float f2, float f3, float f4, float f5, float f6) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
    }

    public static rx1 a(int i) {
        s0j s0jVar = s0j.k;
        float fO = pyk.o(Color.red(i));
        float fO2 = pyk.o(Color.green(i));
        float fO3 = pyk.o(Color.blue(i));
        float[][] fArr = pyk.f;
        float[] fArr2 = fArr[0];
        float f = (fArr2[2] * fO3) + (fArr2[1] * fO2) + (fArr2[0] * fO);
        float[] fArr3 = fArr[1];
        float f2 = (fArr3[2] * fO3) + (fArr3[1] * fO2) + (fArr3[0] * fO);
        float[] fArr4 = fArr[2];
        float f3 = (fO3 * fArr4[2]) + (fO2 * fArr4[1]) + (fO * fArr4[0]);
        float[][] fArr5 = pyk.c;
        float[] fArr6 = fArr5[0];
        float f4 = (fArr6[2] * f3) + (fArr6[1] * f2) + (fArr6[0] * f);
        float[] fArr7 = fArr5[1];
        float f5 = (fArr7[2] * f3) + (fArr7[1] * f2) + (fArr7[0] * f);
        float[] fArr8 = fArr5[2];
        float f6 = (f3 * fArr8[2]) + (f2 * fArr8[1]) + (f * fArr8[0]);
        float[] fArr9 = s0jVar.g;
        float f7 = s0jVar.i;
        float f8 = s0jVar.d;
        float f9 = s0jVar.a;
        float f10 = fArr9[0] * f4;
        float f11 = fArr9[1] * f5;
        float f12 = fArr9[2] * f6;
        float f13 = s0jVar.h;
        float fPow = (float) Math.pow(((double) (Math.abs(f10) * f13)) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow(((double) (Math.abs(f11) * f13)) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow(((double) (Math.abs(f12) * f13)) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f10) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f11) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f12) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d = fSignum3;
        float f14 = ((float) (((((double) fSignum2) * (-12.0d)) + (((double) fSignum) * 11.0d)) + d)) / 11.0f;
        float f15 = ((float) (((double) (fSignum + fSignum2)) - (d * 2.0d))) / 9.0f;
        float f16 = fSignum2 * 20.0f;
        float f17 = ((21.0f * fSignum3) + ((fSignum * 20.0f) + f16)) / 20.0f;
        float f18 = (((fSignum * 40.0f) + f16) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f15, f14)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f19 = (3.1415927f * fAtan2) / 180.0f;
        float fPow4 = ((float) Math.pow((f18 * s0jVar.b) / f9, f8 * s0jVar.j)) * 100.0f;
        float fPow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, s0jVar.f), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((((double) (((double) fAtan2) < 20.14d ? 360.0f + fAtan2 : fAtan2)) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * s0jVar.e) * s0jVar.c) * ((float) Math.sqrt((f15 * f15) + (f14 * f14)))) / (f17 + 0.305f), 0.9d)) * ((float) Math.sqrt(((double) fPow4) / 100.0d));
        float f20 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((f7 * fPow5 * 0.0228f) + 1.0f)) * 43.85965f;
        double d2 = f19;
        return new rx1(fAtan2, fPow5, fPow4, f20, fLog * ((float) Math.cos(d2)), fLog * ((float) Math.sin(d2)));
    }

    public static rx1 b(float f, float f2, float f3) {
        s0j s0jVar = s0j.k;
        float f4 = s0jVar.d;
        float f5 = (1.7f * f) / ((0.007f * f) + 1.0f);
        float fLog = ((float) Math.log((((double) (s0jVar.i * f2)) * 0.0228d) + 1.0d)) * 43.85965f;
        double d = (3.1415927f * f3) / 180.0f;
        return new rx1(f3, f2, f, f5, fLog * ((float) Math.cos(d)), fLog * ((float) Math.sin(d)));
    }

    public final int c(jr5 jr5Var) {
        float f = this.b;
        float f2 = this.c;
        float fSqrt = (f == 0.0f || f2 == 0.0f) ? 0.0f : f / ((float) Math.sqrt(f2 / 100.0f));
        float f3 = jr5Var.a;
        float f4 = jr5Var.h;
        float fPow = fSqrt / ((float) Math.pow(1.64f - ((float) Math.pow((float) Math.pow(0.28999999165534973d, f3), 0.7300000190734863d)), 1.1111111640930176d));
        float f5 = (this.a * 3.1415927f) / 180.0f;
        float fCos = (((float) Math.cos(2.0f + f5)) + 3.8f) * 0.25f;
        float fPow2 = jr5Var.b * ((float) Math.pow(f2 / 100.0f, (1.0f / jr5Var.e) / jr5Var.j));
        float f6 = fCos * 3846.1538f * jr5Var.f * jr5Var.d;
        float f7 = fPow2 / jr5Var.c;
        double d = f5;
        float fSin = (float) Math.sin(d);
        float fCos2 = (float) Math.cos(d);
        float fB = (((0.305f + f7) * 23.0f) * fPow) / (((fPow * 108.0f) * fSin) + b3.b(fPow, 11.0f, fCos2, f6 * 23.0f));
        float f8 = fCos2 * fB;
        float f9 = fB * fSin;
        float f10 = f7 * 460.0f;
        float f11 = ((288.0f * f9) + ((451.0f * f8) + f10)) / 1403.0f;
        float f12 = ((f10 - (891.0f * f8)) - (261.0f * f9)) / 1403.0f;
        float f13 = ((f10 - (f8 * 220.0f)) - (f9 * 6300.0f)) / 1403.0f;
        float f14 = 100.0f / f4;
        float fSignum = Math.signum(f11) * f14 * ((float) Math.pow(Math.max(0.0f, (Math.abs(f11) * 27.13f) / (400.0f - Math.abs(f11))), 2.3809523582458496d));
        float fSignum2 = Math.signum(f12) * f14 * ((float) Math.pow(Math.max(0.0f, (Math.abs(f12) * 27.13f) / (400.0f - Math.abs(f12))), 2.3809523582458496d));
        float fSignum3 = Math.signum(f13) * f14 * ((float) Math.pow(Math.max(0.0f, (Math.abs(f13) * 27.13f) / (400.0f - Math.abs(f13))), 2.3809523582458496d));
        float[] fArr = jr5Var.g;
        float f15 = fSignum / fArr[0];
        float f16 = fSignum2 / fArr[1];
        float f17 = fSignum3 / fArr[2];
        float[][] fArr2 = f81.g;
        float[] fArr3 = fArr2[0];
        float f18 = (fArr3[2] * f17) + (fArr3[1] * f16) + (fArr3[0] * f15);
        float[] fArr4 = fArr2[1];
        float f19 = (fArr4[2] * f17) + (fArr4[1] * f16) + (fArr4[0] * f15);
        float[] fArr5 = fArr2[2];
        return ln2.b(f18, f19, (f17 * fArr5[2]) + (f16 * fArr5[1]) + (f15 * fArr5[0]));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    public final int d(s0j s0jVar) {
        float fSqrt;
        float f = this.b;
        double d = f;
        float f2 = this.c;
        if (d != 0.0d) {
            double d2 = f2;
            if (d2 != 0.0d) {
                fSqrt = f / ((float) Math.sqrt(d2 / 100.0d));
            } else {
                fSqrt = 0.0f;
            }
        } else {
            fSqrt = 0.0f;
        }
        float f3 = s0jVar.f;
        float f4 = s0jVar.h;
        float fPow = (float) Math.pow(((double) fSqrt) / Math.pow(1.64d - Math.pow(0.29d, f3), 0.73d), 1.1111111111111112d);
        double d3 = (this.a * 3.1415927f) / 180.0f;
        float fCos = ((float) (Math.cos(2.0d + d3) + 3.8d)) * 0.25f;
        float fPow2 = s0jVar.a * ((float) Math.pow(((double) f2) / 100.0d, (1.0d / ((double) s0jVar.d)) / ((double) s0jVar.j)));
        float f5 = fCos * 3846.1538f * s0jVar.e * s0jVar.c;
        float f6 = fPow2 / s0jVar.b;
        float fSin = (float) Math.sin(d3);
        float fCos2 = (float) Math.cos(d3);
        float fB = (((0.305f + f6) * 23.0f) * fPow) / (((fPow * 108.0f) * fSin) + b3.b(fPow, 11.0f, fCos2, f5 * 23.0f));
        float f7 = fCos2 * fB;
        float f8 = fB * fSin;
        float f9 = f6 * 460.0f;
        float f10 = ((288.0f * f8) + ((451.0f * f7) + f9)) / 1403.0f;
        float f11 = ((f9 - (891.0f * f7)) - (261.0f * f8)) / 1403.0f;
        float f12 = ((f9 - (f7 * 220.0f)) - (f8 * 6300.0f)) / 1403.0f;
        float f13 = 100.0f / f4;
        float fSignum = Math.signum(f10) * f13 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f10)) * 27.13d) / (400.0d - ((double) Math.abs(f10)))), 2.380952380952381d));
        float fSignum2 = Math.signum(f11) * f13 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f11)) * 27.13d) / (400.0d - ((double) Math.abs(f11)))), 2.380952380952381d));
        float fSignum3 = Math.signum(f12) * f13 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f12)) * 27.13d) / (400.0d - ((double) Math.abs(f12)))), 2.380952380952381d));
        float[] fArr = s0jVar.g;
        float f14 = fSignum / fArr[0];
        float f15 = fSignum2 / fArr[1];
        float f16 = fSignum3 / fArr[2];
        float[][] fArr2 = pyk.d;
        float[] fArr3 = fArr2[0];
        float f17 = (fArr3[2] * f16) + (fArr3[1] * f15) + (fArr3[0] * f14);
        float[] fArr4 = fArr2[1];
        float f18 = (fArr4[2] * f16) + (fArr4[1] * f15) + (fArr4[0] * f14);
        float[] fArr5 = fArr2[2];
        return ln2.b(f17, f18, (f16 * fArr5[2]) + (f15 * fArr5[1]) + (f14 * fArr5[0]));
    }
}
