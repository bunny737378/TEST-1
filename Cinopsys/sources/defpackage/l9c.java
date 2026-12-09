package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l9c implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ s4c t;
    public final /* synthetic */ sr9 u;

    public /* synthetic */ l9c(s4c s4cVar, sr9 sr9Var, int i, byte b) {
        this.q = b;
        this.t = s4cVar;
        this.u = sr9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        sr9 sr9Var = this.u;
        s4c s4cVar = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                p7b.j(s4cVar, sr9Var, uu5Var, nal.K(1));
                break;
            case 1:
                p7b.i(s4cVar, sr9Var, uu5Var, nal.K(1));
                break;
            case 2:
                p7b.y(s4cVar, sr9Var, uu5Var, nal.K(1));
                break;
            case 3:
                p7b.z(s4cVar, sr9Var, uu5Var, nal.K(1));
                break;
            default:
                p7b.A(s4cVar, sr9Var, uu5Var, nal.K(1));
                break;
        }
        return woiVar;
    }
}
