package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class nvh extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ gwh w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nvh(gwh gwhVar, la3 la3Var) {
        super(la3Var);
        this.w = gwhVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.D(null, 0, null, false, this);
    }
}
