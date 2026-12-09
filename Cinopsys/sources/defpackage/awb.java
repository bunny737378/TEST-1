package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class awb extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ jwb w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public awb(jwb jwbVar, la3 la3Var) {
        super(la3Var);
        this.w = jwbVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.g(null, null, this);
    }
}
