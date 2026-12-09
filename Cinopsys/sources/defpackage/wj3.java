package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wj3 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ e4a t;
    public final /* synthetic */ e4a u;
    public final /* synthetic */ e4a v;
    public final /* synthetic */ e4a w;

    public /* synthetic */ wj3(e4a e4aVar, e4a e4aVar2, e4a e4aVar3, e4a e4aVar4, byte b) {
        this.q = b;
        this.t = e4aVar;
        this.u = e4aVar2;
        this.v = e4aVar3;
        this.w = e4aVar4;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        e4a e4aVar = this.w;
        e4a e4aVar2 = this.v;
        e4a e4aVar3 = this.u;
        e4a e4aVar4 = this.t;
        switch (b) {
            case 0:
                e4aVar4.setValue("");
                e4aVar3.setValue(t48.q);
                e4aVar2.setValue(null);
                e4aVar.setValue(r58.q);
                break;
            case 1:
                e4aVar4.setValue(null);
                h9c.D(e4aVar3, false);
                e4aVar2.setValue(Boolean.FALSE);
                h9c.F(e4aVar, false);
                break;
            default:
                e4aVar4.setValue(Boolean.TRUE);
                Boolean bool = Boolean.FALSE;
                e4aVar3.setValue(bool);
                e4aVar2.setValue(bool);
                roc.n(e4aVar, false);
                break;
        }
        return woiVar;
    }
}
