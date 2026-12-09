package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class udk extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ vdk w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public udk(vdk vdkVar, la3 la3Var) {
        super(la3Var);
        this.w = vdkVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.e(this);
    }
}
