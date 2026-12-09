package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kri implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ boolean t;

    /* JADX WARN: Code duplicated, block: B:14:0x0038  */
    /* JADX WARN: Code duplicated, block: B:32:0x0066  */
    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        Double d;
        Double dP0;
        Double dP1;
        byte b = this.q;
        woi woiVar = woi.a;
        boolean z = this.t;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                lri.a(nal.K(1), (uu5) obj, z);
                break;
            default:
                vtg vtgVar = (vtg) obj;
                yvj yvjVar = (yvj) obj2;
                vtgVar.getClass();
                String str = vtgVar.h;
                String str2 = vtgVar.g;
                yvjVar.getClass();
                if (vtgVar.c != wh9.v) {
                    Integer num = vtgVar.f;
                    int iIntValue = num != null ? num.intValue() : 0;
                    if (z || str2 == null || (dP0 = ddg.p0(str2)) == null) {
                        d = null;
                    } else {
                        double dDoubleValue = dP0.doubleValue();
                        if (dDoubleValue < 1.0d || dDoubleValue > 10.0d) {
                            d = null;
                        } else {
                            d = dP0;
                        }
                    }
                    yvjVar.e.add(new r6k(iIntValue, 14, d, null, z ? null : str));
                } else {
                    if (z || str2 == null || (dP1 = ddg.p0(str2)) == null) {
                        dP1 = null;
                    } else {
                        double dDoubleValue2 = dP1.doubleValue();
                        if (dDoubleValue2 < 1.0d || dDoubleValue2 > 10.0d) {
                            dP1 = null;
                        }
                    }
                    yvjVar.c = dP1;
                    if (z) {
                        str = null;
                    }
                    yvjVar.d = str;
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ kri(boolean z) {
        this.t = z;
    }
}
