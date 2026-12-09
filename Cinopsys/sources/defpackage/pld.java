package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pld implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ xld t;

    public /* synthetic */ pld(xld xldVar, byte b) {
        this.q = b;
        this.t = xldVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        Object value;
        rld rldVar;
        Object value2;
        rld rldVar2;
        byte b = this.q;
        woi woiVar = woi.a;
        xld xldVar = this.t;
        switch (b) {
            case 0:
                dmd dmdVar = (dmd) obj;
                if (dmdVar != null) {
                    n5g n5gVar = xldVar.f;
                    do {
                        value = n5gVar.getValue();
                        rldVar = (rld) value;
                    } while (!n5gVar.i(value, rld.a(rldVar, null, omd.a(rldVar.c, null, null, dmdVar, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048571), null, null, false, false, null, 507)));
                }
                break;
            case 1:
                String str = (String) obj;
                str.getClass();
                Integer numG0 = edg.G0(10, str);
                if (numG0 != null) {
                    xldVar.i(new ss(xldVar, numG0.intValue()));
                }
                break;
            default:
                nkd nkdVar = (nkd) obj;
                if (nkdVar != null) {
                    n5g n5gVar2 = xldVar.f;
                    do {
                        value2 = n5gVar2.getValue();
                        rldVar2 = (rld) value2;
                    } while (!n5gVar2.i(value2, rld.a(rldVar2, null, omd.a(rldVar2.c, null, nkdVar, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048573), null, null, false, false, null, 507)));
                }
                break;
        }
        return woiVar;
    }
}
