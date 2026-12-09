package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lf implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ et5 t;
    public final /* synthetic */ int u;

    public /* synthetic */ lf(et5 et5Var, int i, byte b) {
        this.q = b;
        this.t = et5Var;
        this.u = i;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        float fL = 0.0f;
        int i = this.u;
        et5 et5Var = this.t;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                int iIntValue = num.intValue();
                float fFloatValue = ((Number) et5Var.b()).floatValue();
                if (iIntValue != i) {
                    fL = dg.l(fFloatValue) * nl4.g.b(ee6.b(fFloatValue, (dg.p(i).indexOf(num) * 0.07f) + 0.42f + 0.2f, 0.08f, 0.0f, 1.0f));
                }
                return Float.valueOf(fL);
            case 1:
                xcd xcdVar = (xcd) obj;
                xcdVar.getClass();
                float fFloatValue2 = ((Number) et5Var.b()).floatValue();
                int i2 = r01.i(fFloatValue2);
                if (i == i2) {
                    fL = 1.0f - r01.j(fFloatValue2);
                } else if (i == (i2 + 1) % r01.a.size()) {
                    fL = r01.j(fFloatValue2);
                }
                float f = (fL * 0.12f) + 0.88f;
                xcdVar.o(f);
                xcdVar.p(f);
                return woiVar;
            default:
                xcd xcdVar2 = (xcd) obj;
                xcdVar2.getClass();
                float fFloatValue3 = ((Number) et5Var.b()).floatValue();
                float f2 = i;
                float fT = zsk.t((fFloatValue3 - ((110.0f * f2) + 600.0f)) / 450.0f, 0.0f, 1.0f);
                float fT2 = zsk.t((fFloatValue3 - ((f2 * 90.0f) + 3000.0f)) / 1000.0f, 0.0f, 1.0f);
                float fB = nl4.e.b(fT2);
                double dH = lri.h(i, fFloatValue3);
                float fB2 = (1.0f - fB) * xcdVar2.K.b() * lri.f;
                xcdVar2.w((float) (Math.cos(dH) * ((double) fB2)));
                xcdVar2.D((float) (Math.sin(dH) * ((double) (fB2 * ((0.42000002f * fB) + 0.58f)))));
                float fSin = (1.0f - fT2) * ((float) Math.sin(dH));
                float fD = (1.0f - (fB * 0.4f)) * lra.D(fSin, 0.15f, 0.85f, ((nl4.g.b(fT) * 0.6f) + 0.4f) * 2.0f);
                xcdVar2.o(fD);
                xcdVar2.p(fD);
                xcdVar2.c((1.0f - zsk.t((fT2 - 0.85f) / 0.15f, 0.0f, 1.0f)) * (((fSin + 1.0f) * 0.2f) + 0.6f) * fT);
                return woiVar;
        }
    }
}
