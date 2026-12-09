package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pxb implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ e4a t;
    public final /* synthetic */ a6a u;
    public final /* synthetic */ ut5 v;
    public final /* synthetic */ wt5 w;

    public /* synthetic */ pxb(e4a e4aVar, a6a a6aVar, ut5 ut5Var, wt5 wt5Var, byte b) {
        this.q = b;
        this.t = e4aVar;
        this.u = a6aVar;
        this.v = ut5Var;
        this.w = wt5Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        wt5 wt5Var = this.w;
        ut5 ut5Var = this.v;
        a6a a6aVar = this.u;
        e4a e4aVar = this.t;
        switch (b) {
            case 0:
                ze zeVar = ((pxa) e4aVar.getValue()).S;
                if (zeVar != null) {
                    n7b.X(zeVar, a6aVar, ut5Var, wt5Var);
                }
                break;
            default:
                ze zeVar2 = ((fta) e4aVar.getValue()).I;
                if (zeVar2 != null) {
                    n7b.X(zeVar2, a6aVar, ut5Var, wt5Var);
                }
                break;
        }
        return woiVar;
    }
}
