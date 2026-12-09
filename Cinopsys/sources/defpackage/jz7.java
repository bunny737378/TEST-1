package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jz7 implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ zz t;

    public /* synthetic */ jz7(zz zzVar, byte b) {
        this.q = b;
        this.t = zzVar;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.q;
        woi woiVar = woi.a;
        zz zzVar = this.t;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                uu5 uu5Var = (uu5) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                ((m00) obj).getClass();
                if ((iIntValue & 48) == 0) {
                    iIntValue |= uu5Var.h(zBooleanValue) ? 32 : 16;
                }
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 145) != 144)) {
                    uu5Var.b0();
                } else {
                    jw6 jw6VarS = zBooleanValue ? gq4.S() : cs4.H();
                    sr9 sr9VarP = ttf.p(pr9.q, 20.0f);
                    float fFloatValue = ((Number) zzVar.getValue()).floatValue();
                    rs6.a(jw6VarS, null, q7b.i0(sr9VarP, fFloatValue, fFloatValue), 0L, uu5Var, 48, 8);
                }
                break;
            case 1:
                double dDoubleValue = ((Double) obj2).doubleValue();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((m00) obj).getClass();
                if ((iIntValue2 & 48) == 0) {
                    iIntValue2 |= uu5Var2.c(dDoubleValue) ? 32 : 16;
                }
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                    uu5Var2.b0();
                } else {
                    r4h.b(dDoubleValue > 0.0d ? dDoubleValue % 1.0d == 0.0d ? String.valueOf((int) dDoubleValue) : String.valueOf(dDoubleValue) : "-", null, ((wl2) zzVar.getValue()).a, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5h.a(((pl8) uu5Var2.k(sl8.a)).b.a, 0L, qt.D(72), po5.A, null, 0L, null, 0L, null, null, 0, 16777209), uu5Var2, 0, 0, 131066);
                }
                break;
            default:
                int iIntValue3 = ((Integer) obj2).intValue();
                uu5 uu5Var3 = (uu5) obj3;
                int iIntValue4 = ((Integer) obj4).intValue();
                ((m00) obj).getClass();
                if ((iIntValue4 & 48) == 0) {
                    iIntValue4 |= uu5Var3.e(iIntValue3) ? 32 : 16;
                }
                if (!uu5Var3.Y(iIntValue4 & 1, (iIntValue4 & 145) != 144)) {
                    uu5Var3.b0();
                } else {
                    r4h.b(x7g.d(iIntValue3), null, ((wl2) zzVar.getValue()).a, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var3.k(sl8.a)).b.o, uu5Var3, 0, 0, 131066);
                }
                break;
        }
        return woiVar;
    }
}
