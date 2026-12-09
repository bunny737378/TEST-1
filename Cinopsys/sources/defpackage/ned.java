package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ned extends en2 {
    public static final vbd r = new vbd((byte) 1);
    public final d7k d;
    public final float e;
    public final float f;
    public final wfi g;
    public final float[] h;
    public final float[] i;
    public final float[] j;
    public final pe4 k;
    public final jed l;
    public final ked m;
    public final pe4 n;
    public final jed o;
    public final ked p;
    public final boolean q;

    /* JADX WARN: Code duplicated, block: B:42:0x0193  */
    /* JADX WARN: Code duplicated, block: B:59:0x01c5 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [int] */
    public ned(String str, float[] fArr, d7k d7kVar, float[] fArr2, pe4 pe4Var, pe4 pe4Var2, float f, float f2, wfi wfiVar, int i) {
        boolean z;
        float f3;
        float[] fArr3;
        boolean z2;
        ned nedVar;
        double d;
        super(i, 12884901888L, str);
        this.d = d7kVar;
        this.e = f;
        this.f = f2;
        this.g = wfiVar;
        this.k = pe4Var;
        byte b = 0;
        this.l = new jed(this, b);
        this.m = new ked(this, b);
        this.n = pe4Var2;
        byte b2 = 1;
        this.o = new jed(this, b2);
        this.p = new ked(this, b2);
        if (fArr.length != 6 && fArr.length != 9) {
            ds.i("The color space's primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ");
            throw null;
        }
        if (f >= f2) {
            ds.i(lra.o("Invalid range: min=", f, ", max=", f2, "; min must be strictly < max"));
            throw null;
        }
        float[] fArr4 = new float[6];
        if (fArr.length == 9) {
            float f4 = fArr[0];
            float f5 = fArr[1];
            float f6 = f4 + f5 + fArr[2];
            fArr4[0] = f4 / f6;
            fArr4[1] = f5 / f6;
            float f7 = fArr[3];
            float f8 = fArr[4];
            float f9 = f7 + f8 + fArr[5];
            fArr4[2] = f7 / f9;
            fArr4[3] = f8 / f9;
            float f10 = fArr[6];
            float f11 = fArr[7];
            float f12 = f10 + f11 + fArr[8];
            fArr4[4] = f10 / f12;
            fArr4[5] = f11 / f12;
        } else {
            System.arraycopy(fArr, 0, fArr4, 0, 6);
        }
        this.h = fArr4;
        if (fArr2 == null) {
            float f13 = fArr4[0];
            float f14 = fArr4[1];
            float f15 = fArr4[2];
            float f16 = fArr4[3];
            float f17 = fArr4[4];
            float f18 = fArr4[5];
            f3 = 1.0f;
            float f19 = d7kVar.a;
            z = false;
            float f20 = d7kVar.b;
            float f21 = 1.0f - f13;
            float f22 = f21 / f14;
            float f23 = 1.0f - f15;
            float f24 = 1.0f - f17;
            float f25 = (1.0f - f19) / f20;
            float f26 = f13 / f14;
            float f27 = (f15 / f16) - f26;
            float f28 = (f19 / f20) - f26;
            float f29 = (f23 / f16) - f22;
            float f30 = (f17 / f18) - f26;
            float f31 = (((f25 - f22) * f27) - (f28 * f29)) / ((((f24 / f18) - f22) * f27) - (f29 * f30));
            float f32 = (f28 - (f30 * f31)) / f27;
            float f33 = (1.0f - f32) - f31;
            float f34 = f33 / f14;
            float f35 = f32 / f16;
            float f36 = f31 / f18;
            fArr3 = new float[]{f13 * f34, f33, (f21 - f14) * f34, f15 * f35, f32, (f23 - f16) * f35, f17 * f36, f31, (f24 - f18) * f36};
            this.i = fArr3;
        } else {
            z = false;
            f3 = 1.0f;
            if (fArr2.length != 9) {
                ds.i(bjb.C(fArr2.length, "Transform must have 9 entries! Has "));
                throw null;
            }
            this.i = fArr2;
            fArr3 = fArr2;
        }
        this.j = jn4.M(fArr3);
        float fJ = e77.j(fArr4);
        float[] fArr5 = in2.a;
        if (fJ / e77.j(in2.b) > 0.9f) {
            float[] fArr6 = in2.a;
        }
        if (i == 0) {
            z2 = true;
        } else {
            float[] fArr7 = in2.a;
            if (fArr4 != fArr7) {
                ?? r3 = z;
                while (true) {
                    if (r3 < 6) {
                        if (Float.compare(fArr4[r3], fArr7[r3]) == 0 || Math.abs(fArr4[r3] - fArr7[r3]) <= 0.001f) {
                            r3++;
                        }
                    } else if (jn4.A(d7kVar, dtk.z) && f == 0.0f && f2 == f3) {
                        float[] fArr8 = in2.a;
                        nedVar = in2.e;
                        d = 0.0d;
                        while (true) {
                            if (d <= 1.0d) {
                                z2 = true;
                            } else if (Math.abs(pe4Var.c(d) - nedVar.k.c(d)) > 0.001d && Math.abs(pe4Var2.c(d) - nedVar.n.c(d)) <= 0.001d) {
                                d += 0.00392156862745098d;
                            }
                        }
                    }
                }
            } else if (jn4.A(d7kVar, dtk.z)) {
                float[] fArr9 = in2.a;
                nedVar = in2.e;
                d = 0.0d;
                while (true) {
                    if (d <= 1.0d) {
                        z2 = true;
                    } else if (Math.abs(pe4Var.c(d) - nedVar.k.c(d)) > 0.001d) {
                    }
                    d += 0.00392156862745098d;
                }
            }
            z2 = z;
        }
        this.q = z2;
    }

    @Override // defpackage.en2
    public final float a(int i) {
        return this.f;
    }

    @Override // defpackage.en2
    public final float b(int i) {
        return this.e;
    }

    @Override // defpackage.en2
    public final boolean c() {
        return this.q;
    }

    @Override // defpackage.en2
    public final long d(float f, float f2, float f3) {
        double d = f;
        ked kedVar = this.p;
        float fC = (float) kedVar.c(d);
        float fC2 = (float) kedVar.c(f2);
        float fC3 = (float) kedVar.c(f3);
        float[] fArr = this.i;
        if (fArr.length < 9) {
            return 0L;
        }
        return (((long) Float.floatToRawIntBits((fArr[6] * fC3) + ((fArr[3] * fC2) + (fArr[0] * fC)))) << 32) | (((long) Float.floatToRawIntBits((fArr[7] * fC3) + (fArr[4] * fC2) + (fArr[1] * fC))) & 4294967295L);
    }

    @Override // defpackage.en2
    public final float e(float f, float f2, float f3) {
        double d = f;
        ked kedVar = this.p;
        float fC = (float) kedVar.c(d);
        float fC2 = (float) kedVar.c(f2);
        float fC3 = (float) kedVar.c(f3);
        float[] fArr = this.i;
        return (fArr[8] * fC3) + (fArr[5] * fC2) + (fArr[2] * fC);
    }

    @Override // defpackage.en2
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ned.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        ned nedVar = (ned) obj;
        if (Float.compare(nedVar.e, this.e) != 0 || Float.compare(nedVar.f, this.f) != 0 || !e77.i(this.d, nedVar.d) || !Arrays.equals(this.h, nedVar.h)) {
            return false;
        }
        wfi wfiVar = nedVar.g;
        wfi wfiVar2 = this.g;
        if (wfiVar2 != null) {
            return e77.i(wfiVar2, wfiVar);
        }
        if (wfiVar == null) {
            return true;
        }
        if (e77.i(this.k, nedVar.k)) {
            return e77.i(this.n, nedVar.n);
        }
        return false;
    }

    @Override // defpackage.en2
    public final long f(float f, float f2, float f3, float f4, en2 en2Var) {
        float[] fArr = this.j;
        float f5 = (fArr[6] * f3) + (fArr[3] * f2) + (fArr[0] * f);
        float f6 = (fArr[7] * f3) + (fArr[4] * f2) + (fArr[1] * f);
        float f7 = (fArr[8] * f3) + (fArr[5] * f2) + (fArr[2] * f);
        ked kedVar = this.m;
        return rn3.e((float) kedVar.c(f5), (float) kedVar.c(f6), (float) kedVar.c(f7), f4, en2Var);
    }

    @Override // defpackage.en2
    public final int hashCode() {
        int iHashCode = (Arrays.hashCode(this.h) + ((this.d.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        float f = this.e;
        int iFloatToIntBits = (iHashCode + (f == 0.0f ? 0 : Float.floatToIntBits(f))) * 31;
        float f2 = this.f;
        int iFloatToIntBits2 = (iFloatToIntBits + (f2 == 0.0f ? 0 : Float.floatToIntBits(f2))) * 31;
        wfi wfiVar = this.g;
        int iHashCode2 = iFloatToIntBits2 + (wfiVar != null ? wfiVar.hashCode() : 0);
        if (wfiVar != null) {
            return iHashCode2;
        }
        return this.n.hashCode() + ((this.k.hashCode() + (iHashCode2 * 31)) * 31);
    }

    public ned(String str, float[] fArr, d7k d7kVar, final wfi wfiVar, int i) {
        double d;
        pe4 pe4Var;
        pe4 pe4Var2;
        double d2 = wfiVar.a;
        final byte b = 0;
        final byte b2 = 1;
        boolean z = d2 == -3.0d;
        double d3 = wfiVar.g;
        double d4 = wfiVar.f;
        if (z) {
            d = -3.0d;
            final byte b3 = 4;
            pe4Var = new pe4() { // from class: med
                @Override // defpackage.pe4
                public final double c(double d5) {
                    byte b4 = b3;
                    wfi wfiVar2 = wfiVar;
                    switch (b4) {
                        case 0:
                            float[] fArr2 = in2.a;
                            return in2.a(wfiVar2, d5);
                        case 1:
                            float[] fArr3 = in2.a;
                            return in2.c(wfiVar2, d5);
                        case 2:
                            double d6 = wfiVar2.b;
                            return d5 >= wfiVar2.e ? Math.pow((d6 * d5) + wfiVar2.c, wfiVar2.a) : wfiVar2.d * d5;
                        case 3:
                            double d7 = wfiVar2.b;
                            double d8 = wfiVar2.c;
                            double d9 = wfiVar2.d;
                            return d5 >= wfiVar2.e ? Math.pow((d7 * d5) + d8, wfiVar2.a) + wfiVar2.f : (d9 * d5) + wfiVar2.g;
                        case 4:
                            float[] fArr4 = in2.a;
                            return in2.b(wfiVar2, d5);
                        case 5:
                            float[] fArr5 = in2.a;
                            return in2.d(wfiVar2, d5);
                        case 6:
                            double d10 = wfiVar2.b;
                            double d11 = wfiVar2.c;
                            double d12 = wfiVar2.d;
                            return d5 >= wfiVar2.e * d12 ? (Math.pow(d5, 1.0d / wfiVar2.a) - d11) / d10 : d5 / d12;
                        default:
                            double d13 = wfiVar2.b;
                            double d14 = wfiVar2.c;
                            double d15 = wfiVar2.d;
                            return d5 >= wfiVar2.e * d15 ? (Math.pow(d5 - wfiVar2.f, 1.0d / wfiVar2.a) - d14) / d13 : (d5 - wfiVar2.g) / d15;
                    }
                }
            };
        } else {
            d = -3.0d;
            if (d2 == -2.0d) {
                final byte b4 = 5;
                pe4Var = new pe4() { // from class: med
                    @Override // defpackage.pe4
                    public final double c(double d5) {
                        byte b5 = b4;
                        wfi wfiVar2 = wfiVar;
                        switch (b5) {
                            case 0:
                                float[] fArr2 = in2.a;
                                return in2.a(wfiVar2, d5);
                            case 1:
                                float[] fArr3 = in2.a;
                                return in2.c(wfiVar2, d5);
                            case 2:
                                double d6 = wfiVar2.b;
                                return d5 >= wfiVar2.e ? Math.pow((d6 * d5) + wfiVar2.c, wfiVar2.a) : wfiVar2.d * d5;
                            case 3:
                                double d7 = wfiVar2.b;
                                double d8 = wfiVar2.c;
                                double d9 = wfiVar2.d;
                                return d5 >= wfiVar2.e ? Math.pow((d7 * d5) + d8, wfiVar2.a) + wfiVar2.f : (d9 * d5) + wfiVar2.g;
                            case 4:
                                float[] fArr4 = in2.a;
                                return in2.b(wfiVar2, d5);
                            case 5:
                                float[] fArr5 = in2.a;
                                return in2.d(wfiVar2, d5);
                            case 6:
                                double d10 = wfiVar2.b;
                                double d11 = wfiVar2.c;
                                double d12 = wfiVar2.d;
                                return d5 >= wfiVar2.e * d12 ? (Math.pow(d5, 1.0d / wfiVar2.a) - d11) / d10 : d5 / d12;
                            default:
                                double d13 = wfiVar2.b;
                                double d14 = wfiVar2.c;
                                double d15 = wfiVar2.d;
                                return d5 >= wfiVar2.e * d15 ? (Math.pow(d5 - wfiVar2.f, 1.0d / wfiVar2.a) - d14) / d13 : (d5 - wfiVar2.g) / d15;
                        }
                    }
                };
            } else if (d4 == 0.0d && d3 == 0.0d) {
                final byte b5 = 6;
                pe4Var = new pe4() { // from class: med
                    @Override // defpackage.pe4
                    public final double c(double d5) {
                        byte b6 = b5;
                        wfi wfiVar2 = wfiVar;
                        switch (b6) {
                            case 0:
                                float[] fArr2 = in2.a;
                                return in2.a(wfiVar2, d5);
                            case 1:
                                float[] fArr3 = in2.a;
                                return in2.c(wfiVar2, d5);
                            case 2:
                                double d6 = wfiVar2.b;
                                return d5 >= wfiVar2.e ? Math.pow((d6 * d5) + wfiVar2.c, wfiVar2.a) : wfiVar2.d * d5;
                            case 3:
                                double d7 = wfiVar2.b;
                                double d8 = wfiVar2.c;
                                double d9 = wfiVar2.d;
                                return d5 >= wfiVar2.e ? Math.pow((d7 * d5) + d8, wfiVar2.a) + wfiVar2.f : (d9 * d5) + wfiVar2.g;
                            case 4:
                                float[] fArr4 = in2.a;
                                return in2.b(wfiVar2, d5);
                            case 5:
                                float[] fArr5 = in2.a;
                                return in2.d(wfiVar2, d5);
                            case 6:
                                double d10 = wfiVar2.b;
                                double d11 = wfiVar2.c;
                                double d12 = wfiVar2.d;
                                return d5 >= wfiVar2.e * d12 ? (Math.pow(d5, 1.0d / wfiVar2.a) - d11) / d10 : d5 / d12;
                            default:
                                double d13 = wfiVar2.b;
                                double d14 = wfiVar2.c;
                                double d15 = wfiVar2.d;
                                return d5 >= wfiVar2.e * d15 ? (Math.pow(d5 - wfiVar2.f, 1.0d / wfiVar2.a) - d14) / d13 : (d5 - wfiVar2.g) / d15;
                        }
                    }
                };
            } else {
                final byte b6 = 7;
                pe4Var = new pe4() { // from class: med
                    @Override // defpackage.pe4
                    public final double c(double d5) {
                        byte b7 = b6;
                        wfi wfiVar2 = wfiVar;
                        switch (b7) {
                            case 0:
                                float[] fArr2 = in2.a;
                                return in2.a(wfiVar2, d5);
                            case 1:
                                float[] fArr3 = in2.a;
                                return in2.c(wfiVar2, d5);
                            case 2:
                                double d6 = wfiVar2.b;
                                return d5 >= wfiVar2.e ? Math.pow((d6 * d5) + wfiVar2.c, wfiVar2.a) : wfiVar2.d * d5;
                            case 3:
                                double d7 = wfiVar2.b;
                                double d8 = wfiVar2.c;
                                double d9 = wfiVar2.d;
                                return d5 >= wfiVar2.e ? Math.pow((d7 * d5) + d8, wfiVar2.a) + wfiVar2.f : (d9 * d5) + wfiVar2.g;
                            case 4:
                                float[] fArr4 = in2.a;
                                return in2.b(wfiVar2, d5);
                            case 5:
                                float[] fArr5 = in2.a;
                                return in2.d(wfiVar2, d5);
                            case 6:
                                double d10 = wfiVar2.b;
                                double d11 = wfiVar2.c;
                                double d12 = wfiVar2.d;
                                return d5 >= wfiVar2.e * d12 ? (Math.pow(d5, 1.0d / wfiVar2.a) - d11) / d10 : d5 / d12;
                            default:
                                double d13 = wfiVar2.b;
                                double d14 = wfiVar2.c;
                                double d15 = wfiVar2.d;
                                return d5 >= wfiVar2.e * d15 ? (Math.pow(d5 - wfiVar2.f, 1.0d / wfiVar2.a) - d14) / d13 : (d5 - wfiVar2.g) / d15;
                        }
                    }
                };
            }
        }
        if (d2 == d) {
            pe4Var2 = new pe4() { // from class: med
                @Override // defpackage.pe4
                public final double c(double d5) {
                    byte b7 = b;
                    wfi wfiVar2 = wfiVar;
                    switch (b7) {
                        case 0:
                            float[] fArr2 = in2.a;
                            return in2.a(wfiVar2, d5);
                        case 1:
                            float[] fArr3 = in2.a;
                            return in2.c(wfiVar2, d5);
                        case 2:
                            double d6 = wfiVar2.b;
                            return d5 >= wfiVar2.e ? Math.pow((d6 * d5) + wfiVar2.c, wfiVar2.a) : wfiVar2.d * d5;
                        case 3:
                            double d7 = wfiVar2.b;
                            double d8 = wfiVar2.c;
                            double d9 = wfiVar2.d;
                            return d5 >= wfiVar2.e ? Math.pow((d7 * d5) + d8, wfiVar2.a) + wfiVar2.f : (d9 * d5) + wfiVar2.g;
                        case 4:
                            float[] fArr4 = in2.a;
                            return in2.b(wfiVar2, d5);
                        case 5:
                            float[] fArr5 = in2.a;
                            return in2.d(wfiVar2, d5);
                        case 6:
                            double d10 = wfiVar2.b;
                            double d11 = wfiVar2.c;
                            double d12 = wfiVar2.d;
                            return d5 >= wfiVar2.e * d12 ? (Math.pow(d5, 1.0d / wfiVar2.a) - d11) / d10 : d5 / d12;
                        default:
                            double d13 = wfiVar2.b;
                            double d14 = wfiVar2.c;
                            double d15 = wfiVar2.d;
                            return d5 >= wfiVar2.e * d15 ? (Math.pow(d5 - wfiVar2.f, 1.0d / wfiVar2.a) - d14) / d13 : (d5 - wfiVar2.g) / d15;
                    }
                }
            };
        } else if (d2 == -2.0d) {
            pe4Var2 = new pe4() { // from class: med
                @Override // defpackage.pe4
                public final double c(double d5) {
                    byte b7 = b2;
                    wfi wfiVar2 = wfiVar;
                    switch (b7) {
                        case 0:
                            float[] fArr2 = in2.a;
                            return in2.a(wfiVar2, d5);
                        case 1:
                            float[] fArr3 = in2.a;
                            return in2.c(wfiVar2, d5);
                        case 2:
                            double d6 = wfiVar2.b;
                            return d5 >= wfiVar2.e ? Math.pow((d6 * d5) + wfiVar2.c, wfiVar2.a) : wfiVar2.d * d5;
                        case 3:
                            double d7 = wfiVar2.b;
                            double d8 = wfiVar2.c;
                            double d9 = wfiVar2.d;
                            return d5 >= wfiVar2.e ? Math.pow((d7 * d5) + d8, wfiVar2.a) + wfiVar2.f : (d9 * d5) + wfiVar2.g;
                        case 4:
                            float[] fArr4 = in2.a;
                            return in2.b(wfiVar2, d5);
                        case 5:
                            float[] fArr5 = in2.a;
                            return in2.d(wfiVar2, d5);
                        case 6:
                            double d10 = wfiVar2.b;
                            double d11 = wfiVar2.c;
                            double d12 = wfiVar2.d;
                            return d5 >= wfiVar2.e * d12 ? (Math.pow(d5, 1.0d / wfiVar2.a) - d11) / d10 : d5 / d12;
                        default:
                            double d13 = wfiVar2.b;
                            double d14 = wfiVar2.c;
                            double d15 = wfiVar2.d;
                            return d5 >= wfiVar2.e * d15 ? (Math.pow(d5 - wfiVar2.f, 1.0d / wfiVar2.a) - d14) / d13 : (d5 - wfiVar2.g) / d15;
                    }
                }
            };
        } else if (d4 == 0.0d && d3 == 0.0d) {
            final byte b7 = 2;
            pe4Var2 = new pe4() { // from class: med
                @Override // defpackage.pe4
                public final double c(double d5) {
                    byte b8 = b7;
                    wfi wfiVar2 = wfiVar;
                    switch (b8) {
                        case 0:
                            float[] fArr2 = in2.a;
                            return in2.a(wfiVar2, d5);
                        case 1:
                            float[] fArr3 = in2.a;
                            return in2.c(wfiVar2, d5);
                        case 2:
                            double d6 = wfiVar2.b;
                            return d5 >= wfiVar2.e ? Math.pow((d6 * d5) + wfiVar2.c, wfiVar2.a) : wfiVar2.d * d5;
                        case 3:
                            double d7 = wfiVar2.b;
                            double d8 = wfiVar2.c;
                            double d9 = wfiVar2.d;
                            return d5 >= wfiVar2.e ? Math.pow((d7 * d5) + d8, wfiVar2.a) + wfiVar2.f : (d9 * d5) + wfiVar2.g;
                        case 4:
                            float[] fArr4 = in2.a;
                            return in2.b(wfiVar2, d5);
                        case 5:
                            float[] fArr5 = in2.a;
                            return in2.d(wfiVar2, d5);
                        case 6:
                            double d10 = wfiVar2.b;
                            double d11 = wfiVar2.c;
                            double d12 = wfiVar2.d;
                            return d5 >= wfiVar2.e * d12 ? (Math.pow(d5, 1.0d / wfiVar2.a) - d11) / d10 : d5 / d12;
                        default:
                            double d13 = wfiVar2.b;
                            double d14 = wfiVar2.c;
                            double d15 = wfiVar2.d;
                            return d5 >= wfiVar2.e * d15 ? (Math.pow(d5 - wfiVar2.f, 1.0d / wfiVar2.a) - d14) / d13 : (d5 - wfiVar2.g) / d15;
                    }
                }
            };
        } else {
            final byte b8 = 3;
            pe4Var2 = new pe4() { // from class: med
                @Override // defpackage.pe4
                public final double c(double d5) {
                    byte b9 = b8;
                    wfi wfiVar2 = wfiVar;
                    switch (b9) {
                        case 0:
                            float[] fArr2 = in2.a;
                            return in2.a(wfiVar2, d5);
                        case 1:
                            float[] fArr3 = in2.a;
                            return in2.c(wfiVar2, d5);
                        case 2:
                            double d6 = wfiVar2.b;
                            return d5 >= wfiVar2.e ? Math.pow((d6 * d5) + wfiVar2.c, wfiVar2.a) : wfiVar2.d * d5;
                        case 3:
                            double d7 = wfiVar2.b;
                            double d8 = wfiVar2.c;
                            double d9 = wfiVar2.d;
                            return d5 >= wfiVar2.e ? Math.pow((d7 * d5) + d8, wfiVar2.a) + wfiVar2.f : (d9 * d5) + wfiVar2.g;
                        case 4:
                            float[] fArr4 = in2.a;
                            return in2.b(wfiVar2, d5);
                        case 5:
                            float[] fArr5 = in2.a;
                            return in2.d(wfiVar2, d5);
                        case 6:
                            double d10 = wfiVar2.b;
                            double d11 = wfiVar2.c;
                            double d12 = wfiVar2.d;
                            return d5 >= wfiVar2.e * d12 ? (Math.pow(d5, 1.0d / wfiVar2.a) - d11) / d10 : d5 / d12;
                        default:
                            double d13 = wfiVar2.b;
                            double d14 = wfiVar2.c;
                            double d15 = wfiVar2.d;
                            return d5 >= wfiVar2.e * d15 ? (Math.pow(d5 - wfiVar2.f, 1.0d / wfiVar2.a) - d14) / d13 : (d5 - wfiVar2.g) / d15;
                    }
                }
            };
        }
        this(str, fArr, d7kVar, null, pe4Var, pe4Var2, 0.0f, 1.0f, wfiVar, i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ned(String str, float[] fArr, d7k d7kVar, final double d, float f, float f2, int i) {
        pe4 pe4Var;
        pe4 pe4Var2;
        if (d == 1.0d) {
            pe4Var2 = r;
            pe4Var = pe4Var2;
        } else {
            final byte b = 0;
            final byte b2 = 1;
            pe4Var = new pe4() { // from class: led
                @Override // defpackage.pe4
                public final double c(double d2) {
                    switch (b) {
                        case 0:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, 1.0d / d);
                        default:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, d);
                    }
                }
            };
            pe4Var2 = new pe4() { // from class: led
                @Override // defpackage.pe4
                public final double c(double d2) {
                    switch (b2) {
                        case 0:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, 1.0d / d);
                        default:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, d);
                    }
                }
            };
        }
        this(str, fArr, d7kVar, null, pe4Var, pe4Var2, f, f2, new wfi(d, 1.0d, 0.0d, 0.0d, 0.0d), i);
    }
}
