package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class i3d extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ k3d w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3d(k3d k3dVar, la3 la3Var) {
        super(la3Var);
        this.w = k3dVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        this.w.d(this);
        return jc3.q;
    }
}
