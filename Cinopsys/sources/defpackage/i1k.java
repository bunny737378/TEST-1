package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i1k implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ k2k t;

    public /* synthetic */ i1k(k2k k2kVar, byte b) {
        this.q = b;
        this.t = k2kVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        k2k k2kVar = this.t;
        int iIntValue = ((Integer) obj).intValue();
        int iIntValue2 = ((Integer) obj2).intValue();
        String str = (String) obj3;
        switch (b) {
            case 0:
                k2kVar.l(new ctg(cng.B, (nlg) null, (String) null, iIntValue, iIntValue2, str, 70));
                break;
            default:
                k2kVar.l(new ctg(cng.A, (nlg) null, (String) null, iIntValue, iIntValue2, str, 70));
                break;
        }
        return woiVar;
    }
}
