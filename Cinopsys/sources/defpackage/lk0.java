package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lk0 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ e4a t;
    public final /* synthetic */ e4a u;
    public final /* synthetic */ e4a v;

    public /* synthetic */ lk0(e4a e4aVar, e4a e4aVar2, e4a e4aVar3, byte b) {
        this.q = b;
        this.t = e4aVar;
        this.u = e4aVar2;
        this.v = e4aVar3;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ok0.b(this.t, this.u, this.v, 2.0f, ((rma) obj).a);
                break;
            default:
                dh7 dh7Var = (dh7) obj;
                dh7 dh7VarM = dh7Var.m();
                this.t.setValue(new r47(dh7VarM != null ? d26.y(dh7VarM.a()) : 0L));
                b1d b1dVarD = i53.d(dh7Var);
                e4a e4aVar = this.u;
                e4aVar.setValue(b1dVarD);
                this.v.setValue(new rma(((b1d) e4aVar.getValue()).d()));
                break;
        }
        return woiVar;
    }
}
