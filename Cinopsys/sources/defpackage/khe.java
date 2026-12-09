package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class khe implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ cz2 u;
    public final /* synthetic */ byte v;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ khe(String str, cz2 cz2Var, int i, byte b) {
        this.q = b;
        this.t = str;
        this.u = cz2Var;
        this.v = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        byte b2 = this.v;
        cz2 cz2Var = this.u;
        String str = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        int i = b2 | 1;
        switch (b) {
            case 0:
                c6e.s(str, cz2Var, uu5Var, nal.K(i));
                break;
            default:
                z6e.p(str, cz2Var, uu5Var, nal.K(i));
                break;
        }
        return woiVar;
    }
}
