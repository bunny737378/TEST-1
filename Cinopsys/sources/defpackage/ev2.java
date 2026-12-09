package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ev2 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ z2h t;
    public final /* synthetic */ cz2 u;

    public /* synthetic */ ev2(z2h z2hVar, cz2 cz2Var, int i, byte b) {
        this.q = b;
        this.t = z2hVar;
        this.u = cz2Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        cz2 cz2Var = this.u;
        z2h z2hVar = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                hz1.j(z2hVar, cz2Var, uu5Var, nal.K(57));
                break;
            default:
                cz1.w(z2hVar, cz2Var, uu5Var, nal.K(57));
                break;
        }
        return woiVar;
    }
}
