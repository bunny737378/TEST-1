package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zmf extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ s49 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zmf(s49 s49Var, la3 la3Var) {
        super(la3Var);
        this.w = s49Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        Object objA = this.w.a(null, null, this);
        return objA == jc3.q ? objA : new dcd(objA);
    }
}
