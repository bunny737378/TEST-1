package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d94 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ea4 t;
    public final /* synthetic */ e4a u;

    public /* synthetic */ d94(ea4 ea4Var, e4a e4aVar, byte b) {
        this.q = b;
        this.t = ea4Var;
        this.u = e4aVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        e4a e4aVar = this.u;
        ea4 ea4Var = this.t;
        switch (b) {
            case 0:
                ea4Var.p(q84.a);
                e4aVar.setValue(cv1.x);
                break;
            default:
                s4c s4cVar = ((u94) e4aVar.getValue()).B;
                s4c s4cVar2 = s4c.q;
                if (s4cVar == s4cVar2) {
                    s4cVar2 = s4c.t;
                }
                ea4Var.p(new h84(s4cVar2));
                break;
        }
        return woiVar;
    }
}
