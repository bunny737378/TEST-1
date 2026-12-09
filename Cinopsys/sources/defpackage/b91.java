package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class b91 extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ ca1 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b91(ca1 ca1Var, la3 la3Var) {
        super(la3Var);
        this.w = ca1Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.d(false, this);
    }
}
