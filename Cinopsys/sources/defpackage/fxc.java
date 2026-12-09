package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fxc extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ lxc w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fxc(lxc lxcVar, la3 la3Var) {
        super(la3Var);
        this.w = lxcVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.w(null, null, null, null, null, this);
    }
}
