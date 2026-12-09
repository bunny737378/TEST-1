package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class w71 {
    public static final float[] a;
    public static final float[] b = {-0.2f, -0.02f, 0.29f};
    public static final float[] c = {0.15f, 0.085f, 0.07f};
    public static final int[] d = {700, 500, 700};
    public static final double[] e;
    public static final double f;
    public static final double g;
    public static final cvg h;
    public static final double[] i;
    public static final double[] j;
    public static final double[] k;
    public static final int[] l;

    static {
        int i2;
        ArrayList arrayList = new ArrayList();
        k1d k1dVar = new k1d();
        k1d k1dVar2 = new k1d();
        b(arrayList, k1dVar, k1dVar2, -0.7d, -0.87d);
        c(k1dVar, k1dVar2, arrayList, 0.0d, -0.99d, 0.7d, -0.87d);
        c(k1dVar, k1dVar2, arrayList, 0.86d, -0.84d, 0.86d, -0.68d);
        b(arrayList, k1dVar, k1dVar2, 0.86d, -0.1d);
        a(k1dVar, k1dVar2, arrayList, 0.86d, 0.38d, 0.48d, 0.72d, 0.07d, 0.91d);
        c(k1dVar, k1dVar2, arrayList, 0.0d, 0.94d, -0.07d, 0.91d);
        a(k1dVar, k1dVar2, arrayList, -0.48d, 0.72d, -0.86d, 0.38d, -0.86d, -0.1d);
        b(arrayList, k1dVar, k1dVar2, -0.86d, -0.68d);
        c(k1dVar, k1dVar2, arrayList, -0.86d, -0.84d, -0.7d, -0.87d);
        int i3 = 0;
        double dDoubleValue = ((Number) arrayList.get(0)).doubleValue() - k1dVar.q;
        int i4 = 1;
        double dDoubleValue2 = ((Number) arrayList.get(1)).doubleValue() - k1dVar2.q;
        if (Math.sqrt((dDoubleValue2 * dDoubleValue2) + (dDoubleValue * dDoubleValue)) < 1.0E-6d) {
            for (int i5 = 0; i5 < 2; i5++) {
                arrayList.remove(arrayList.size() - 1);
            }
        }
        double[] dArrU1 = ql2.u1(arrayList);
        e = dArrU1;
        ArrayList arrayList2 = new ArrayList();
        int length = dArrU1.length / 2;
        int i6 = 0;
        while (i6 < length) {
            double[] dArr = e;
            int i7 = i6 << 1;
            double d2 = dArr[i7];
            double d3 = dArr[i7 + i4];
            i6++;
            int i8 = (i6 % length) << i4;
            double d4 = dArr[i8] - d2;
            double d5 = dArr[i8 + i4] - d3;
            int iMax = Math.max(i4, (int) Math.ceil(Math.sqrt((d5 * d5) + (d4 * d4)) / 0.02d));
            int i9 = i3;
            while (i9 < iMax) {
                double d6 = i9;
                double d7 = iMax;
                arrayList2.add(Float.valueOf((float) (((d4 * d6) / d7) + d2)));
                arrayList2.add(Float.valueOf((float) (((d5 * d6) / d7) + d3)));
                i9++;
                i3 = 0;
                i4 = 1;
            }
        }
        a = ql2.v1(arrayList2);
        f = 1.0399999618530273d;
        g = 0.005213032390240738d;
        h = new cvg(new q10((byte) 20));
        double[] dArr2 = new double[6];
        for (int i10 = 0; i10 < 6; i10++) {
            dArr2[i10] = ga1.a[i10];
        }
        i = dArr2;
        double[] dArr3 = new double[3];
        for (int i11 = 0; i11 < 3; i11++) {
            dArr3[i11] = ga1.b[i11];
        }
        j = dArr3;
        double[] dArr4 = new double[257];
        int i12 = 0;
        while (i12 < 257) {
            dArr4[i12] = i12 != 0 ? i12 != 256 ? Math.pow((((double) i12) - 0.5d) / 255.0d, 2.2d) : Double.MAX_VALUE : 0.0d;
            i12++;
        }
        k = dArr4;
        int[] iArr = new int[1025];
        for (int i13 = 0; i13 < 1025; i13++) {
            while (true) {
                int i14 = i2 + 1;
                i2 = ((double) i13) / 1024.0d >= k[i14] ? i14 : 0;
            }
            iArr[i13] = i2;
        }
        l = iArr;
    }

    public static final void a(k1d k1dVar, k1d k1dVar2, ArrayList arrayList, double d2, double d3, double d4, double d5, double d6, double d7) {
        k1d k1dVar3 = k1dVar;
        double d8 = k1dVar3.q;
        k1d k1dVar4 = k1dVar2;
        double d9 = k1dVar4.q;
        int i2 = 1;
        while (i2 < 25) {
            double d10 = ((double) i2) / 24.0d;
            double d11 = 1.0d - d10;
            double d12 = d11 * d11 * d11;
            double d13 = 3.0d * d11;
            double d14 = d11 * d13 * d10;
            double d15 = d13 * d10 * d10;
            double d16 = d10 * d10 * d10;
            double d17 = d16 * d7;
            b(arrayList, k1dVar3, k1dVar4, (d16 * d6) + (d15 * d4) + (d14 * d2) + (d12 * d8), d17 + (d15 * d5) + (d14 * d3) + (d12 * d9));
            i2++;
            k1dVar3 = k1dVar;
            k1dVar4 = k1dVar2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x001e  */
    public static final void b(ArrayList arrayList, k1d k1dVar, k1d k1dVar2, double d2, double d3) {
        if (arrayList.isEmpty()) {
            arrayList.add(Double.valueOf(d2));
            arrayList.add(Double.valueOf(d3));
        } else {
            double d4 = d2 - k1dVar.q;
            double d5 = d3 - k1dVar2.q;
            if (Math.sqrt((d5 * d5) + (d4 * d4)) > 1.0E-6d) {
                arrayList.add(Double.valueOf(d2));
                arrayList.add(Double.valueOf(d3));
            }
        }
        k1dVar.q = d2;
        k1dVar2.q = d3;
    }

    public static final void c(k1d k1dVar, k1d k1dVar2, ArrayList arrayList, double d2, double d3, double d4, double d5) {
        k1d k1dVar3 = k1dVar;
        double d6 = k1dVar3.q;
        k1d k1dVar4 = k1dVar2;
        double d7 = k1dVar4.q;
        int i2 = 1;
        while (i2 < 13) {
            double d8 = ((double) i2) / 12.0d;
            double d9 = 1.0d - d8;
            double d10 = d9 * d9;
            double d11 = 2.0d * d9 * d8;
            double d12 = d8 * d8;
            b(arrayList, k1dVar3, k1dVar4, (d12 * d4) + (d11 * d2) + (d10 * d6), (d12 * d5) + (d11 * d3) + (d10 * d7));
            i2++;
            k1dVar3 = k1dVar;
            k1dVar4 = k1dVar2;
        }
    }

    public static int[] d(w81 w81Var, int i2, boolean z, float f2, boolean z2, float f3) {
        int i3;
        double d2;
        double d3;
        double d4;
        w81Var.getClass();
        int iMax = Math.max(2, i2);
        u71 u71Var = new u71(w81Var, iMax, z, (((double) f2) * 3.141592653589793d) / 180.0d, z2, f3);
        int[] iArr = new int[iMax * iMax];
        double d5 = u71Var.i;
        double d6 = 0.25d / d5;
        int i4 = 0;
        while (i4 < iMax) {
            int i5 = 0;
            while (i5 < iMax) {
                double d7 = ((double) iMax) / 2.0d;
                double d8 = ((((double) i5) + 0.5d) - d7) / d5;
                double d9 = ((((double) i4) + 0.5d) - d7) / d5;
                double dF = f(d8, d9);
                double dS = zsk.s(0.5d - (dF * d5), 0.0d, 1.0d);
                if (dS > 0.0d) {
                    i3 = i4;
                    double d10 = -dF;
                    if (d10 < 0.259999994635582d) {
                        double d11 = d8 - d6;
                        double d12 = d9 - d6;
                        u71Var.d(d11, d12, f(d11, d12));
                        double d13 = u71Var.s;
                        double d14 = u71Var.t;
                        double d15 = u71Var.u;
                        double d16 = d8 + d6;
                        u71Var.d(d16, d12, f(d16, d12));
                        double d17 = d13 + u71Var.s;
                        double d18 = d14 + u71Var.t;
                        double d19 = d15 + u71Var.u;
                        double d20 = d9 + d6;
                        u71Var.d(d11, d20, f(d11, d20));
                        double d21 = d17 + u71Var.s;
                        double d22 = d18 + u71Var.t;
                        double d23 = d19 + u71Var.u;
                        u71Var.d(d16, d20, f(d16, d20));
                        double d24 = (d21 + u71Var.s) / 4.0d;
                        d3 = (d22 + u71Var.t) / 4.0d;
                        d4 = (d23 + u71Var.u) / 4.0d;
                        d2 = d24;
                    } else {
                        u71Var.d(d8, d9, dF);
                        d2 = u71Var.s;
                        d3 = u71Var.t;
                        d4 = u71Var.u;
                    }
                    int iH = h(d2);
                    int iH2 = h(d3);
                    int iH3 = h(d4);
                    if (u71Var.a && d10 * d5 < u71Var.k) {
                        iH = (int) (((double) iH) * 0.45d);
                        iH2 = (int) (((double) iH2) * 0.42d);
                        iH3 = (int) (((double) iH3) * 0.4d);
                    }
                    iArr[(i3 * iMax) + i5] = (((int) ((dS * 255.0d) + 0.5d)) << 24) | (iH << 16) | (iH2 << 8) | iH3;
                } else {
                    i3 = i4;
                }
                i5++;
                i4 = i3;
            }
            i4++;
        }
        return iArr;
    }

    public static boolean e(float f2, float f3, float f4) {
        float f5 = f4 / 2.0f;
        float f6 = 0.97f * f5;
        float f7 = (f2 - f5) / f6;
        float f8 = (f3 - f5) / f6;
        float[] fArr = a;
        int length = (fArr.length / 2) - 1;
        int length2 = fArr.length / 2;
        int i2 = length;
        boolean z = false;
        for (int i3 = 0; i3 < length2; i3++) {
            int i4 = i3 << 1;
            float f9 = fArr[i4];
            float f10 = fArr[i4 + 1];
            int i5 = i2 << 1;
            float f11 = fArr[i5];
            float f12 = fArr[i5 + 1];
            if ((f10 > f8) != (f12 > f8)) {
                if (f7 < (((f8 - f10) * (f11 - f9)) / (f12 - f10)) + f9) {
                    z = !z;
                }
            }
            i2 = i3;
        }
        return z;
    }

    public static double f(double d2, double d3) {
        float[] fArr = (float[]) h.getValue();
        double d4 = f;
        double d5 = -d4;
        double dS = zsk.s(d2, d5, d4);
        double dS2 = zsk.s(d3, d5, d4);
        double d6 = g;
        double d7 = (dS + d4) / d6;
        double d8 = (d4 + dS2) / d6;
        int iMin = Math.min(398, (int) d7);
        int iMin2 = Math.min(398, (int) d8);
        double d9 = d7 - ((double) iMin);
        double d10 = d8 - ((double) iMin2);
        int i2 = (iMin2 * 400) + iMin;
        float f2 = fArr[i2];
        double d11 = (((double) (fArr[i2 + 1] - f2)) * d9) + ((double) f2);
        float f3 = fArr[i2 + 400];
        double d12 = ((((((double) (fArr[i2 + 401] - f3)) * d9) + ((double) f3)) - d11) * d10) + d11;
        double d13 = d2 - dS;
        double d14 = d3 - dS2;
        return Math.sqrt((d14 * d14) + (d13 * d13)) + d12;
    }

    public static double g(double d2, double d3, double d4) {
        double dS = zsk.s((d4 - d2) / (d3 - d2), 0.0d, 1.0d);
        return (3.0d - (2.0d * dS)) * dS * dS;
    }

    public static int h(double d2) {
        double dMax = Math.max(0.0d, d2);
        double dMin = Math.min(1.0d, (dMax / (1.0d + dMax)) * 1.32d);
        int i2 = l[(int) (1024.0d * dMin)];
        while (true) {
            int i3 = i2 + 1;
            if (dMin < k[i3]) {
                return i2;
            }
            i2 = i3;
        }
    }
}
