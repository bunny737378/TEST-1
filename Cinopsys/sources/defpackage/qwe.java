package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qwe implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ bze t;

    public /* synthetic */ qwe(bze bzeVar, byte b) {
        this.q = b;
        this.t = bzeVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        Object value;
        byte b = this.q;
        woi woiVar = woi.a;
        bze bzeVar = this.t;
        switch (b) {
            case 0:
                bzeVar.V(new awe(((Double) obj).doubleValue()));
                break;
            case 1:
                String str = (String) obj;
                str.getClass();
                bzeVar.V(new kwe(str));
                break;
            default:
                tx4 tx4Var = (tx4) obj;
                n5g n5gVar = bzeVar.W;
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, tx4Var, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -2049, 67108863)));
                break;
        }
        return woiVar;
    }
}
