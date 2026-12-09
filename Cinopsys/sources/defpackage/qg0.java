package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qg0 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ tme t;
    public final /* synthetic */ e4a u;

    public /* synthetic */ qg0(tme tmeVar, e4a e4aVar, byte b) {
        this.q = b;
        this.t = tmeVar;
        this.u = e4aVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        e4a e4aVar = this.u;
        tme tmeVar = this.t;
        switch (b) {
            case 0:
                o7g.f(tmeVar, e4aVar, null);
                break;
            case 1:
                o7g.f(tmeVar, e4aVar, null);
                break;
            default:
                tmeVar.j((String) e4aVar.getValue());
                break;
        }
        return woiVar;
    }
}
