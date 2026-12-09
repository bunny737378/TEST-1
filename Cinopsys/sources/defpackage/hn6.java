package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class hn6 extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ jn6 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hn6(jn6 jn6Var, la3 la3Var) {
        super(la3Var);
        this.w = jn6Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.c(null, this);
    }
}
