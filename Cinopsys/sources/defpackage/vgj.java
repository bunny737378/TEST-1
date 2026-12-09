package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vgj extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ wgj w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vgj(wgj wgjVar, la3 la3Var) {
        super(la3Var);
        this.w = wgjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.e(null, null, false, this);
    }
}
