package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class kxi implements gxi {
    public j30 A;
    public j30 B;
    public float[] C;
    public float[] D;
    public p26 E;
    public final z2a q;
    public final a3a t;
    public final short u;
    public final qp3 v;
    public int[] w = fxi.a;
    public float[] x;
    public j30 y;
    public j30 z;

    /* JADX WARN: Multi-variable type inference failed */
    public kxi(z2a z2aVar, a3a a3aVar, int i, qp3 qp3Var) {
        this.q = z2aVar;
        this.t = a3aVar;
        this.u = i;
        this.v = qp3Var;
        float[] fArr = fxi.b;
        this.x = fArr;
        this.C = fArr;
        this.D = fArr;
        this.E = fxi.c;
    }

    public final int a(int i) {
        int i2;
        z2a z2aVar = this.q;
        int i3 = z2aVar.b;
        int i4 = 0;
        if (i3 < 0) {
            ds.l(bjb.i(i3, i3, "fromIndex (0) and toIndex (", ") must be in range 0.."));
            return 0;
        }
        int i5 = i3 - 1;
        while (true) {
            if (i4 <= i5) {
                i2 = (i4 + i5) >>> 1;
                int i6 = z2aVar.a[i2];
                if (i6 >= i) {
                    if (i6 <= i) {
                        break;
                    }
                    i5 = i2 - 1;
                } else {
                    i4 = i2 + 1;
                }
            } else {
                i2 = -(i4 + 1);
                break;
            }
        }
        return i2 < -1 ? -(i2 + 2) : i2;
    }

    public final float c(int i, int i2, boolean z) {
        ml4 ml4Var;
        float f;
        z2a z2aVar = this.q;
        if (i >= z2aVar.b - 1) {
            f = i2;
        } else {
            int iC = z2aVar.c(i);
            int iC2 = z2aVar.c(i + 1);
            if (i2 != iC) {
                int i3 = iC2 - iC;
                jxi jxiVar = (jxi) this.t.b(iC);
                if (jxiVar == null || (ml4Var = jxiVar.b) == null) {
                    ml4Var = this.v;
                }
                float f2 = i3;
                float fB = ml4Var.b((i2 - iC) / f2);
                return z ? fB : ((f2 * fB) + iC) / 1000.0f;
            }
            f = iC;
        }
        return f / 1000.0f;
    }

    public final void e(j30 j30Var, j30 j30Var2, j30 j30Var3) {
        float[] fArr;
        boolean z = this.E != fxi.c;
        j30 j30Var4 = this.y;
        a3a a3aVar = this.t;
        z2a z2aVar = this.q;
        if (j30Var4 == null) {
            this.y = j30Var.c();
            this.z = j30Var3.c();
            int i = z2aVar.b;
            float[] fArr2 = new float[i];
            for (int i2 = 0; i2 < i; i2++) {
                fArr2[i2] = z2aVar.c(i2) / 1000.0f;
            }
            this.x = fArr2;
            int i3 = z2aVar.b;
            int[] iArr = new int[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                iArr[i4] = 0;
            }
            this.w = iArr;
        }
        if (z) {
            if (this.E != fxi.c && e77.i(this.A, j30Var) && e77.i(this.B, j30Var2)) {
                return;
            }
            this.A = j30Var;
            this.B = j30Var2;
            int iB = j30Var.b() + (j30Var.b() % 2);
            this.C = new float[iB];
            this.D = new float[iB];
            int i5 = z2aVar.b;
            float[][] fArr3 = new float[i5][];
            for (int i6 = 0; i6 < i5; i6++) {
                int iC = z2aVar.c(i6);
                jxi jxiVar = (jxi) a3aVar.b(iC);
                if (iC == 0 && jxiVar == null) {
                    fArr = new float[iB];
                    for (int i7 = 0; i7 < iB; i7++) {
                        fArr[i7] = j30Var.a(i7);
                    }
                } else if (iC == this.u && jxiVar == null) {
                    fArr = new float[iB];
                    for (int i8 = 0; i8 < iB; i8++) {
                        fArr[i8] = j30Var2.a(i8);
                    }
                } else {
                    jxiVar.getClass();
                    j30 j30Var5 = jxiVar.a;
                    float[] fArr4 = new float[iB];
                    for (int i9 = 0; i9 < iB; i9++) {
                        fArr4[i9] = j30Var5.a(i9);
                    }
                    fArr = fArr4;
                }
                fArr3[i6] = fArr;
            }
            this.E = new p26(this.w, this.x, fArr3);
        }
    }

    @Override // defpackage.dxi
    public final j30 h(long j, j30 j30Var, j30 j30Var2, j30 j30Var3) {
        long j2 = j / 1000000;
        int[] iArr = fxi.a;
        long j3 = this.u;
        if (j2 < 0) {
            j2 = 0;
        }
        long j4 = j2 > j3 ? j3 : j2;
        if (j4 < 0) {
            return j30Var3;
        }
        e(j30Var, j30Var2, j30Var3);
        j30 j30Var4 = this.z;
        j30Var4.getClass();
        int i = 0;
        if (this.E != fxi.c) {
            int i2 = (int) j4;
            float fC = c(a(i2), i2, false);
            float[] fArr = this.D;
            xd0[][] xd0VarArr = (xd0[][]) this.E.t;
            float f = xd0VarArr[0][0].a;
            float f2 = xd0VarArr[xd0VarArr.length - 1][0].b;
            if (fC < f) {
                fC = f;
            }
            if (fC <= f2) {
                f2 = fC;
            }
            int length = fArr.length;
            boolean z = false;
            for (xd0[] xd0VarArr2 : xd0VarArr) {
                int i3 = 0;
                int i4 = 0;
                while (i3 < length - 1) {
                    xd0 xd0Var = xd0VarArr2[i4];
                    if (f2 <= xd0Var.b) {
                        if (xd0Var.p) {
                            fArr[i3] = xd0Var.q;
                            fArr[i3 + 1] = xd0Var.r;
                        } else {
                            xd0Var.c(f2);
                            fArr[i3] = xd0Var.a();
                            fArr[i3 + 1] = xd0Var.b();
                        }
                        z = true;
                    }
                    i3 += 2;
                    i4++;
                }
                if (z) {
                    break;
                }
            }
            int length2 = fArr.length;
            while (i < length2) {
                j30Var4.e(i, fArr[i]);
                i++;
            }
        } else {
            j30 j30VarK = k((j4 - 1) * 1000000, j30Var, j30Var2, j30Var3);
            j30 j30VarK2 = k(j4 * 1000000, j30Var, j30Var2, j30Var3);
            int iB = j30VarK.b();
            while (i < iB) {
                j30Var4.e(i, (j30VarK.a(i) - j30VarK2.a(i)) * 1000.0f);
                i++;
            }
        }
        return j30Var4;
    }

    @Override // defpackage.gxi
    public final int i() {
        return 0;
    }

    @Override // defpackage.gxi
    public final int j() {
        return this.u;
    }

    @Override // defpackage.dxi
    public final j30 k(long j, j30 j30Var, j30 j30Var2, j30 j30Var3) {
        j30 j30Var4;
        j30 j30Var5;
        j30 j30Var6 = j30Var;
        long j2 = j / 1000000;
        int[] iArr = fxi.a;
        short s = this.u;
        long j3 = s;
        if (j2 < 0) {
            j2 = 0;
        }
        if (j2 <= j3) {
            j3 = j2;
        }
        int i = (int) j3;
        a3a a3aVar = this.t;
        jxi jxiVar = (jxi) a3aVar.b(i);
        if (jxiVar != null) {
            return jxiVar.a;
        }
        if (i >= s) {
            return j30Var2;
        }
        if (i <= 0) {
            return j30Var6;
        }
        e(j30Var6, j30Var2, j30Var3);
        j30 j30Var7 = this.y;
        j30Var7.getClass();
        int i2 = 0;
        if (this.E != fxi.c) {
            float fC = c(a(i), i, false);
            float[] fArr = this.C;
            xd0[][] xd0VarArr = (xd0[][]) this.E.t;
            int length = xd0VarArr.length - 1;
            float f = xd0VarArr[0][0].a;
            float f2 = xd0VarArr[length][0].b;
            int length2 = fArr.length;
            if (fC >= f && fC <= f2) {
                int length3 = xd0VarArr.length;
                int i3 = 0;
                boolean z = false;
                while (i3 < length3) {
                    int i4 = i2;
                    int i5 = i4;
                    while (i4 < length2 - 1) {
                        xd0 xd0Var = xd0VarArr[i3][i5];
                        if (fC <= xd0Var.b) {
                            if (xd0Var.p) {
                                float f3 = xd0Var.a;
                                float f4 = xd0Var.k;
                                float f5 = xd0Var.c;
                                fArr[i4] = lra.c(xd0Var.e, f5, (fC - f3) * f4, f5);
                                float f6 = xd0Var.d;
                                fArr[i4 + 1] = lra.c(xd0Var.f, f6, (fC - f3) * f4, f6);
                            } else {
                                xd0Var.c(fC);
                                fArr[i4] = (xd0Var.n * xd0Var.h) + xd0Var.q;
                                fArr[i4 + 1] = (xd0Var.o * xd0Var.i) + xd0Var.r;
                            }
                            z = true;
                        }
                        i4 += 2;
                        i5++;
                    }
                    if (z) {
                        break;
                    }
                    i3++;
                    i2 = 0;
                }
            } else {
                if (fC > f2) {
                    f = f2;
                } else {
                    length = 0;
                }
                float f7 = fC - f;
                int i6 = 0;
                int i7 = 0;
                while (i6 < length2 - 1) {
                    xd0 xd0Var2 = xd0VarArr[length][i7];
                    boolean z2 = xd0Var2.p;
                    float f8 = xd0Var2.r;
                    float f9 = xd0Var2.q;
                    if (z2) {
                        float f10 = xd0Var2.a;
                        float f11 = xd0Var2.k;
                        float f12 = xd0Var2.c;
                        fArr[i6] = (f9 * f7) + lra.c(xd0Var2.e, f12, (f - f10) * f11, f12);
                        float f13 = (f - f10) * f11;
                        float f14 = xd0Var2.d;
                        fArr[i6 + 1] = (f8 * f7) + lra.c(xd0Var2.f, f14, f13, f14);
                    } else {
                        xd0Var2.c(f);
                        fArr[i6] = (xd0Var2.a() * f7) + (xd0Var2.n * xd0Var2.h) + f9;
                        fArr[i6 + 1] = (xd0Var2.b() * f7) + (xd0Var2.o * xd0Var2.i) + f8;
                    }
                    i6 += 2;
                    i7++;
                    xd0VarArr = xd0VarArr;
                }
            }
            int length4 = fArr.length;
            for (int i8 = 0; i8 < length4; i8++) {
                j30Var7.e(i8, fArr[i8]);
            }
        } else {
            int iA = a(i);
            float fC2 = c(iA, i, true);
            z2a z2aVar = this.q;
            jxi jxiVar2 = (jxi) a3aVar.b(z2aVar.c(iA));
            if (jxiVar2 != null && (j30Var5 = jxiVar2.a) != null) {
                j30Var6 = j30Var5;
            }
            jxi jxiVar3 = (jxi) a3aVar.b(z2aVar.c(iA + 1));
            if (jxiVar3 == null || (j30Var4 = jxiVar3.a) == null) {
                j30Var4 = j30Var2;
            }
            int iB = j30Var7.b();
            for (int i9 = 0; i9 < iB; i9++) {
                j30Var7.e(i9, (j30Var4.a(i9) * fC2) + ((1.0f - fC2) * j30Var6.a(i9)));
            }
        }
        return j30Var7;
    }
}
