package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sxi {
    public final boolean a;
    public final rxi b;
    public final byte c;
    public final ao3[] d;
    public int e;
    public final float[] f;
    public final float[] g;
    public final float[] h;

    public sxi(boolean z, rxi rxiVar) {
        this.a = z;
        this.b = rxiVar;
        if (z && rxiVar.equals(rxi.q)) {
            ds.r("Lsq2 not (yet) supported for differential axes");
            throw null;
        }
        int iOrdinal = rxiVar.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            qp3.c();
            throw null;
        }
        this.c = (byte) 2;
        this.d = new ao3[20];
        this.f = new float[20];
        this.g = new float[20];
        this.h = new float[3];
    }

    public final void a(float f, long j) {
        int i = (this.e + 1) % 20;
        this.e = i;
        ao3[] ao3VarArr = this.d;
        ao3 ao3Var = ao3VarArr[i];
        if (ao3Var != null) {
            ao3Var.a = j;
            ao3Var.b = f;
        } else {
            ao3 ao3Var2 = new ao3();
            ao3Var2.a = j;
            ao3Var2.b = f;
            ao3VarArr[i] = ao3Var2;
        }
    }

    public final float b(float f) {
        rxi rxiVar;
        float[] fArr;
        float[] fArr2;
        float f2;
        boolean z;
        int i;
        float f3;
        float fSignum;
        float f4 = 0.0f;
        if (f <= 0.0f) {
            j17.c("maximumVelocity should be a positive value. You specified=" + f);
        }
        int i2 = this.e;
        ao3[] ao3VarArr = this.d;
        ao3 ao3Var = ao3VarArr[i2];
        if (ao3Var == null) {
            f3 = 0.0f;
            f2 = 0.0f;
        } else {
            int i3 = 0;
            ao3 ao3Var2 = ao3Var;
            while (true) {
                ao3 ao3Var3 = ao3VarArr[i2];
                boolean z2 = this.a;
                rxiVar = this.b;
                fArr = this.f;
                fArr2 = this.g;
                if (ao3Var3 != null) {
                    long j = ao3Var.a;
                    f2 = f4;
                    int i4 = i2;
                    long j2 = ao3Var3.a;
                    float f5 = j - j2;
                    z = z2;
                    i = 1;
                    float fAbs = Math.abs(j2 - ao3Var2.a);
                    ao3Var2 = (rxiVar == rxi.q || z) ? ao3Var3 : ao3Var;
                    if (f5 <= 100.0f && fAbs <= 40.0f) {
                        fArr[i3] = ao3Var3.b;
                        fArr2[i3] = -f5;
                        i2 = (i4 == 0 ? 20 : i4) - 1;
                        i3++;
                        if (i3 >= 20) {
                            break;
                        }
                        f4 = f2;
                    } else {
                        break;
                    }
                } else {
                    f2 = f4;
                    z = z2;
                    i = 1;
                    break;
                }
            }
            if (i3 >= this.c) {
                int iOrdinal = rxiVar.ordinal();
                if (iOrdinal == 0) {
                    try {
                        float[] fArr3 = this.h;
                        xuh.z(fArr2, fArr, i3, fArr3);
                        fSignum = fArr3[1];
                    } catch (IllegalArgumentException unused) {
                        fSignum = f2;
                    }
                } else {
                    if (iOrdinal != i) {
                        qp3.c();
                        return f2;
                    }
                    int i5 = i3 - i;
                    float f6 = fArr2[i5];
                    int i6 = i5;
                    float fAbs2 = f2;
                    while (i6 > 0) {
                        int i7 = i6 - 1;
                        float f7 = fArr2[i7];
                        if (f6 != f7) {
                            float f8 = (z ? -fArr[i7] : fArr[i6] - fArr[i7]) / (f6 - f7);
                            fAbs2 += Math.abs(f8) * (f8 - (Math.signum(fAbs2) * ((float) Math.sqrt(Math.abs(fAbs2) * 2.0f))));
                            if (i6 == i5) {
                                fAbs2 *= 0.5f;
                            }
                        }
                        i6--;
                        f6 = f7;
                    }
                    fSignum = Math.signum(fAbs2) * ((float) Math.sqrt(Math.abs(fAbs2) * 2.0f));
                }
                f3 = fSignum * 1000.0f;
            } else {
                f3 = f2;
            }
        }
        if (f3 == f2 || Float.isNaN(f3)) {
            return f2;
        }
        if (f3 <= f2) {
            float f9 = -f;
            if (f3 < f9) {
                return f9;
            }
        } else if (f3 > f) {
            f3 = f;
        }
        return f3;
    }

    public /* synthetic */ sxi() {
        this(false, rxi.q);
    }

    public sxi(int i) {
        this(true, rxi.t);
    }
}
