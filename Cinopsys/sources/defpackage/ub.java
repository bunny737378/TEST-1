package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ub implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ float t;
    public final /* synthetic */ sr9 u;

    public /* synthetic */ ub(float f, sr9 sr9Var, int i, byte b) {
        this.q = b;
        this.t = f;
        this.u = sr9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        sr9 sr9Var = this.u;
        float f = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                ac.c(f, nal.K(49), uu5Var, sr9Var);
                break;
            case 1:
                sj6.c(f, nal.K(1), uu5Var, sr9Var);
                break;
            default:
                s8g.e(f, nal.K(1), uu5Var, sr9Var);
                break;
        }
        return woiVar;
    }
}
