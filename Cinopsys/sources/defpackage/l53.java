package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class l53 {
    public final en2 a;
    public final en2 b;
    public final en2 c;
    public final float[] d;

    /* JADX WARN: Code duplicated, block: B:20:0x0041  */
    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    /* JADX WARN: Illegal instructions before constructor call */
    public l53(en2 en2Var, en2 en2Var2, int i) {
        d7k d7kVar;
        float[] fArrA;
        en2 en2VarR = bv3.u(en2Var.b, 12884901888L) ? jn4.r(en2Var) : en2Var;
        en2 en2VarR2 = bv3.u(en2Var2.b, 12884901888L) ? jn4.r(en2Var2) : en2Var2;
        float[] fArrA2 = dtk.A;
        float[] fArr = null;
        if (i == 3) {
            boolean zU = bv3.u(en2Var.b, 12884901888L);
            boolean zU2 = bv3.u(en2Var2.b, 12884901888L);
            if (zU) {
                if (!zU2) {
                    d7kVar = ((ned) en2Var).d;
                    if (zU) {
                        fArrA = d7kVar.a();
                    } else {
                        fArrA = fArrA2;
                    }
                    fArrA2 = zU2 ? d7kVar.a() : fArrA2;
                    fArr = new float[]{fArrA[0] / fArrA2[0], fArrA[1] / fArrA2[1], fArrA[2] / fArrA2[2]};
                }
            } else if (zU2) {
                en2Var = en2Var2;
                d7kVar = ((ned) en2Var).d;
                if (zU) {
                    fArrA = d7kVar.a();
                } else {
                    fArrA = fArrA2;
                }
                if (zU2) {
                }
                fArr = new float[]{fArrA[0] / fArrA2[0], fArrA[1] / fArrA2[1], fArrA[2] / fArrA2[2]};
            }
        }
        this(en2Var2, en2VarR, en2VarR2, fArr);
    }

    public long a(long j) {
        float fH = wl2.h(j);
        float fG = wl2.g(j);
        float fE = wl2.e(j);
        float fD = wl2.d(j);
        en2 en2Var = this.b;
        long jD = en2Var.d(fH, fG, fE);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jD >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jD & 4294967295L));
        float fE2 = en2Var.e(fH, fG, fE);
        float[] fArr = this.d;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            fE2 *= fArr[2];
        }
        float f = fIntBitsToFloat;
        float f2 = fIntBitsToFloat2;
        return this.c.f(f, f2, fE2, fD, this.a);
    }

    public l53(en2 en2Var, en2 en2Var2, en2 en2Var3, float[] fArr) {
        this.a = en2Var;
        this.b = en2Var2;
        this.c = en2Var3;
        this.d = fArr;
    }
}
