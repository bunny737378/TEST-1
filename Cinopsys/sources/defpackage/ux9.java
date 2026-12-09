package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ux9 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ l0a t;

    public /* synthetic */ ux9(l0a l0aVar, byte b) {
        this.q = b;
        this.t = l0aVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        Object value;
        byte b = this.q;
        woi woiVar = woi.a;
        l0a l0aVar = this.t;
        switch (b) {
            case 0:
                l0aVar.E(new lx9(((Double) obj).doubleValue()));
                break;
            default:
                tk8 tk8Var = (tk8) obj;
                tk8Var.getClass();
                if (tk8Var.equals(rk8.a)) {
                    n5g n5gVar = l0aVar.K;
                    do {
                        value = n5gVar.getValue();
                    } while (!n5gVar.i(value, nz9.a((nz9) value, true, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -2, -1, 4194303)));
                }
                break;
        }
        return woiVar;
    }
}
