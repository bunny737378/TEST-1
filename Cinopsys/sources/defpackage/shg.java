package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public abstract class shg {
    public static final float[] a;
    public static final float b;
    public static final float[] c;
    public static final float d;
    public static final float[] e;
    public static final float[] f;
    public static final float[] g;
    public static final float[] h;
    public static final vm4 i;
    public static final vm4 j;
    public static final float[] k;
    public static final float[] l;
    public static final float m;
    public static final float n;
    public static final float o;
    public static final float p;
    public static final float q;
    public static final float r;
    public static final float[] s;
    public static final float[] t;

    static {
        float[] fArr = new float[192];
        float[] fArr2 = new float[192];
        float fMin = Float.MAX_VALUE;
        float fMax = -3.4028235E38f;
        float fMax2 = -3.4028235E38f;
        float fMin2 = Float.MAX_VALUE;
        for (int i2 = 0; i2 < 192; i2++) {
            double d2 = (((double) i2) * 6.283185307179586d) / 192.0d;
            double dCos = (Math.cos(8.0d * d2) * 0.085d) + 1.0d;
            fArr[i2] = (float) (Math.cos(d2) * dCos);
            fArr2[i2] = (float) (Math.sin(d2) * dCos);
            fMin = Math.min(fMin, fArr[i2]);
            fMax = Math.max(fMax, fArr[i2]);
            fMin2 = Math.min(fMin2, fArr2[i2]);
            fMax2 = Math.max(fMax2, fArr2[i2]);
        }
        float f2 = (fMin + fMax) / 2.0f;
        float f3 = (fMin2 + fMax2) / 2.0f;
        float[] fArr3 = new float[384];
        for (int i3 = 0; i3 < 384; i3++) {
            fArr3[i3] = i3 % 2 == 0 ? fArr[i3 / 2] - f2 : fArr2[i3 / 2] - f3;
        }
        a = fArr3;
        b = fMax - fMin;
        float[] fArr4 = {0.974f, 1.0f, 0.955f, 1.0f, 0.947f, 0.5f, 0.94f, 0.3f, 0.933f, 0.5f, 0.925f, 0.95f, 0.893f, 0.95f, 0.886f, 0.5f, 0.879f, 0.1f};
        c = fArr4;
        d = fArr4[16] - 0.008f;
        e = new float[]{-0.32200003f, 0.014000058f, -0.09799999f, 0.23800004f, 0.32200003f, -0.23799998f};
        f = new float[]{1.0f, 0.7f, 0.32f};
        float fSqrt = (float) Math.sqrt(1.000499963760376d);
        float fSqrt2 = (float) Math.sqrt(1.0040000677108765d);
        float[] fArrCopyOf = Arrays.copyOf(new float[]{(-0.55f) / fSqrt, (-0.62f) / fSqrt, 0.56f / fSqrt}, 6);
        System.arraycopy(new float[]{0.82f / fSqrt2, (-0.2f) / fSqrt2, 0.54f / fSqrt2}, 0, fArrCopyOf, 3, 3);
        g = fArrCopyOf;
        float fHypot = (float) Math.hypot(fArrCopyOf[0], fArrCopyOf[1]);
        float f4 = fArrCopyOf[0];
        float f5 = fArrCopyOf[1];
        h = new float[]{f4 / fHypot, f5 / fHypot};
        i = new vm4((byte) 20);
        j = new vm4((byte) 21);
        k = new float[]{0.3f, 5.0f, 2.0f};
        l = new float[]{0.35f, 1.5f};
        m = f4;
        n = f5;
        o = fArrCopyOf[2];
        p = fArrCopyOf[3];
        q = fArrCopyOf[4];
        r = fArrCopyOf[5];
        s = new float[]{0.94f, 0.95f, 0.98f};
        t = new float[]{1.0f, 0.6f, 0.2f};
    }

    public static int a(float f2, float f3, float f4, boolean z, boolean z2) {
        float[] fArr = z2 ? s : f;
        return c(f2, f3, f4, fArr[0], fArr[1], fArr[2], z ? 1.0f : 0.0f, 0.0f, 0.0f, 1.0f);
    }

    public static float b(int i2, float f2) {
        float f3 = ((f2 * 12.0f) + i2) % 12.0f;
        return 0.6f - (Math.max(-1.0f, Math.min(Math.min(f3 - 3.0f, 9.0f - f3), 1.0f)) * 0.34f);
    }

    public static int c(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11) {
        float fD;
        float fMax = Math.max(0.0f, f4) * 2.0f;
        float f12 = f2 * fMax;
        float f13 = f3 * fMax;
        float f14 = (fMax * f4) - 1.0f;
        float f15 = (-f13) + f10;
        float fD2 = d(-0.35f, 0.85f, f15);
        float f16 = (f15 - 0.1f) * 6.5f;
        float fD3 = d(-0.3f, 0.5f, f14) * ((float) Math.exp(-(f16 * f16)));
        if (f8 > 0.0f) {
            fD = ((d(0.87f, 0.975f, (f14 * r) + (f13 * q) + (f12 * p)) * 1.4f) + (d(0.87f, 0.975f, (o * f14) + (n * f13) + (m * f12)) * 3.2f)) * f8;
        } else {
            fD = 0.0f;
        }
        float fPow = (float) Math.pow(1.0f - Math.max(0.0f, f4), 5.0d);
        return (f((((((0.75f * fD3) + ((0.47f * fD2) + 0.03f)) + fD) + f9) * lra.c(1.0f, f5, fPow, f5)) * f11) << 16) | (-16777216) | (f((((((0.72f * fD3) + ((0.442f * fD2) + 0.028f)) + fD) + f9) * lra.c(1.0f, f6, fPow, f6)) * f11) << 8) | f(((fD3 * 0.66f) + (fD2 * 0.404f) + 0.026f + fD + f9) * lra.c(1.0f, f7, fPow, f7) * f11);
    }

    public static float d(float f2, float f3, float f4) {
        float fT = zsk.t((f4 - f2) / (f3 - f2), 0.0f, 1.0f);
        return cg5.a(fT, 2.0f, 3.0f, fT * fT);
    }

    public static int e(double[] dArr, float f2) {
        return (f(((float) dArr[0]) * f2) << 16) | (-16777216) | (f(((float) dArr[1]) * f2) << 8) | f(((float) dArr[2]) * f2);
    }

    public static int f(float f2) {
        float fMax = Math.max(0.0f, f2);
        return (int) ((((float) Math.pow(Math.min(1.0f, (fMax / (fMax + 1.0f)) * 1.32f), 0.45454543828964233d)) * 255.0f) + 0.5f);
    }
}
