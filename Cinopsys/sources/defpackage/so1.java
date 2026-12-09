package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class so1 implements gt5 {
    public final /* synthetic */ long q;

    public /* synthetic */ so1(long j) {
        this.q = j;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        fy1 fy1Var;
        Object acdVar;
        long j = this.q;
        to1 to1Var = (to1) obj;
        gt5 gt5Var = to1Var.b;
        if (gt5Var != null && (fy1Var = to1Var.a) != null) {
            try {
                acdVar = gt5Var.j(Long.valueOf(j));
            } catch (Throwable th) {
                acdVar = new acd(th);
            }
            fy1Var.f(acdVar);
        }
        return woi.a;
    }
}
