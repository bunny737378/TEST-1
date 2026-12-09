package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rxd implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ wzd t;

    public /* synthetic */ rxd(wzd wzdVar, byte b) {
        this.q = b;
        this.t = wzdVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        Object value;
        byte b = this.q;
        woi woiVar = woi.a;
        wzd wzdVar = this.t;
        switch (b) {
            case 0:
                wzdVar.z(new rwd(((Integer) obj).intValue()));
                break;
            default:
                tx4 tx4Var = (tx4) obj;
                n5g n5gVar = wzdVar.z;
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, tyd.a((tyd) value, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, false, false, false, false, null, false, null, tx4Var, null, false, false, false, null, false, null, null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, false, null, null, null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -1, -1025, 536870911)));
                break;
        }
        return woiVar;
    }
}
