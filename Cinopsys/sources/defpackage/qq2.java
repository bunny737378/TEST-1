package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qq2 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ pq2 t;
    public final /* synthetic */ yth u;
    public final /* synthetic */ e4a v;

    public /* synthetic */ qq2(pq2 pq2Var, yth ythVar, e4a e4aVar, byte b) {
        this.q = b;
        this.t = pq2Var;
        this.u = ythVar;
        this.v = e4aVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        e4a e4aVar = this.v;
        yth ythVar = this.u;
        pq2 pq2Var = this.t;
        switch (b) {
            case 0:
                e4aVar.setValue(Boolean.FALSE);
                pq2Var.a.j(ythVar);
                break;
            default:
                e4aVar.setValue(Boolean.FALSE);
                pq2Var.b.j(ythVar);
                break;
        }
        return woiVar;
    }
}
