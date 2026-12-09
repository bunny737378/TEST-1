package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lck extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ j7k w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lck(j7k j7kVar, la3 la3Var) {
        super(la3Var);
        this.w = j7kVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.e(null, null, this);
    }
}
