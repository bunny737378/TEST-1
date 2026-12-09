package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class k53 extends l53 {
    public final ned e;
    public final ned f;
    public final float[] g;

    public k53(ned nedVar, ned nedVar2) {
        float[] fArrT;
        super(nedVar2, nedVar, nedVar2, null);
        this.e = nedVar;
        this.f = nedVar2;
        float[] fArr = gh.c.b;
        d7k d7kVar = nedVar.d;
        float[] fArr2 = nedVar.i;
        d7k d7kVar2 = nedVar2.d;
        float[] fArr3 = nedVar2.j;
        if (jn4.A(d7kVar, d7kVar2)) {
            fArrT = jn4.T(fArr3, fArr2);
        } else {
            float[] fArrA = d7kVar.a();
            float[] fArrA2 = d7kVar2.a();
            d7k d7kVar3 = dtk.x;
            fArrT = jn4.T(jn4.A(d7kVar2, d7kVar3) ? fArr3 : jn4.M(jn4.T(jn4.z(fArr, fArrA2, new float[]{0.964212f, 1.0f, 0.825188f}), nedVar2.i)), jn4.A(d7kVar, d7kVar3) ? fArr2 : jn4.T(jn4.z(fArr, fArrA, new float[]{0.964212f, 1.0f, 0.825188f}), fArr2));
        }
        this.g = fArrT;
    }

    @Override // defpackage.l53
    public final long a(long j) {
        float fH = wl2.h(j);
        float fG = wl2.g(j);
        float fE = wl2.e(j);
        float fD = wl2.d(j);
        ked kedVar = this.e.p;
        float fC = (float) kedVar.c(fH);
        float fC2 = (float) kedVar.c(fG);
        float fC3 = (float) kedVar.c(fE);
        float[] fArr = this.g;
        float f = (fArr[6] * fC3) + (fArr[3] * fC2) + (fArr[0] * fC);
        float f2 = (fArr[7] * fC3) + (fArr[4] * fC2) + (fArr[1] * fC);
        float f3 = (fArr[8] * fC3) + (fArr[5] * fC2) + (fArr[2] * fC);
        ned nedVar = this.f;
        ked kedVar2 = nedVar.m;
        return rn3.e((float) kedVar2.c(f), (float) kedVar2.c(f2), (float) kedVar2.c(f3), fD, nedVar);
    }
}
