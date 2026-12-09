package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bca implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gca t;

    public /* synthetic */ bca(gca gcaVar, byte b) {
        this.q = b;
        this.t = gcaVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        gca gcaVar = this.t;
        switch (b) {
            case 0:
                my1 my1Var = gcaVar.j0;
                my1Var.getClass();
                gcaVar.k1(my1Var, gcaVar.i0);
                break;
            default:
                gca gcaVar2 = gcaVar.Q;
                if (gcaVar2 != null) {
                    gcaVar2.y1();
                }
                break;
        }
        return woiVar;
    }
}
