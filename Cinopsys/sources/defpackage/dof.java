package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dof implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rof t;

    public /* synthetic */ dof(rof rofVar, byte b) {
        this.q = b;
        this.t = rofVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        rof rofVar = this.t;
        int iIntValue = ((Integer) obj).intValue();
        int iIntValue2 = ((Integer) obj2).intValue();
        String str = (String) obj3;
        switch (b) {
            case 0:
                rofVar.l(new ctg(cng.A, (nlg) null, (String) null, iIntValue, iIntValue2, str, 70));
                break;
            default:
                rofVar.l(new ctg(cng.B, (nlg) null, (String) null, iIntValue, iIntValue2, str, 70));
                break;
        }
        return woiVar;
    }
}
