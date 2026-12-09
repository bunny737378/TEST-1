package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wci implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ kdi t;

    public /* synthetic */ wci(kdi kdiVar, byte b) {
        this.q = b;
        this.t = kdiVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        kdi kdiVar = this.t;
        int iIntValue = ((Integer) obj).intValue();
        int iIntValue2 = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                kdiVar.l(new ctg(cng.B, klg.t, (String) null, iIntValue, iIntValue2, (String) obj3, 68));
                break;
            case 1:
                kdiVar.l(new ctg(cng.C, (nlg) null, (String) null, iIntValue, iIntValue2, (String) null, 102));
                break;
            default:
                kdiVar.l(new ctg(cng.A, klg.q, (String) null, iIntValue, iIntValue2, (String) obj3, 68));
                break;
        }
        return woiVar;
    }
}
