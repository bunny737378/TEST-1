package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nm5 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ e1g t;
    public final /* synthetic */ e4a u;
    public final /* synthetic */ e4a v;

    public /* synthetic */ nm5(e1g e1gVar, e4a e4aVar, e4a e4aVar2, byte b) {
        this.q = b;
        this.t = e1gVar;
        this.u = e4aVar;
        this.v = e4aVar2;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        e4a e4aVar = this.v;
        e4a e4aVar2 = this.u;
        e1g e1gVar = this.t;
        switch (b) {
            case 0:
                if (e1gVar != null) {
                    ((e04) e1gVar).a();
                }
                e4aVar2.setValue("");
                e4aVar.setValue(Boolean.FALSE);
                break;
            default:
                if (e1gVar != null) {
                    ((e04) e1gVar).a();
                }
                e4aVar2.setValue("");
                e4aVar.setValue(Boolean.FALSE);
                break;
        }
        return woiVar;
    }
}
