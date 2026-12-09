package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class b75 implements ut5 {
    public final /* synthetic */ w35 q;
    public final /* synthetic */ int t;
    public final /* synthetic */ l8d u;

    public b75(w35 w35Var, int i, l8d l8dVar) {
        this.q = w35Var;
        this.t = i;
        this.u = l8dVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        uu5 uu5Var = (uu5) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
            cs4.k(this.q, this.t + 1, f8d.c(this.u, uu5Var, 1), null, uu5Var, 0);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }
}
