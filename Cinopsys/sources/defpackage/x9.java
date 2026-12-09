package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x9 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ e4a t;
    public final /* synthetic */ e4a u;

    public /* synthetic */ x9(e4a e4aVar, e4a e4aVar2, byte b) {
        this.q = b;
        this.t = e4aVar;
        this.u = e4aVar2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        e4a e4aVar = this.u;
        e4a e4aVar2 = this.t;
        switch (b) {
            case 0:
                rt6 rt6Var = (rt6) obj2;
                if (((b35) obj).b) {
                    e4aVar = e4aVar2;
                }
                e4aVar.setValue(rt6Var);
                break;
            default:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    int size = ((p2e) e4aVar2.getValue()).Q.size();
                    boolean z = ((p2e) e4aVar2.getValue()).J;
                    Object objT = uu5Var.T();
                    if (objT == a13.a) {
                        objT = new atd(e4aVar, (byte) 12);
                        uu5Var.t0(objT);
                    }
                    o2e.j(size, z, (et5) objT, yn1.a.a(pr9.q, xe8.B), uu5Var, 384, 0);
                }
                break;
        }
        return woiVar;
    }
}
